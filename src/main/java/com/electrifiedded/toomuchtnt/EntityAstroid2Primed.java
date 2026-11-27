package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityAstroid2Primed extends Entity {
   public int fuse = TooMuchTNT.SandFirework2fuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionAstroid createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionAstroid newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionAstroid explosion = new ExplosionAstroid(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      for (EntityPlayer entityplayer : this.world.playerEntities) {
         if (entityplayer.getDistanceSq(par2, par4, par6) < 4096.0) {
            ((EntityPlayerMP)entityplayer)
               .connection
               .sendPacket(
                  new SPacketExplosion(par2, par4, par6, par8, com.electrifiedded.archaiclib.world.BlastBatch.packetSample(explosion.affectedBlockPositions), (Vec3d)explosion.getPlayerKnockbackMap().get(entityplayer))
               );
         }
      }

      return explosion;
   }

   public EntityAstroid2Primed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityAstroid2Primed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 2.5F * (Math.random() + 1.0);
      this.motionY = Math.abs(Math.random() * 3.0) + 1.5;
      this.motionZ = -((float)Math.cos(f)) * 2.5F * (Math.random() + 1.0);
      this.fuse = TooMuchTNT.SandFirework2fuse;
      this.prevPosX = par2;
      this.prevPosY = par4;
      this.prevPosZ = par6;
      this.tntPlacedBy = par8EntityLivingBase;
   }

   @Override
   protected void entityInit() {
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   @Override
   public boolean canBeCollidedWith() {
      return !this.isDead;
   }

   @Override
   public void onUpdate() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      this.motionY -= 0.05;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (!this.world.isRemote) {
         if (this.onGround) {
            float f = TooMuchTNT.Astroidsize;
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
            this.setDead();
         }

         if (this.collided) {
            float f = TooMuchTNT.Astroidsize;
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
            this.setDead();
         }
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            this.explode();
         }
      } else {
         this.setFire(15);
      }
   }

   private void explode() {
      float f = TooMuchTNT.Astroidsize;
      this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
   }

   @Override
   protected void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
      par1NBTTagCompound.setByte("Fuse", (byte)this.fuse);
   }

   @Override
   protected void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
      this.fuse = par1NBTTagCompound.getByte("Fuse");
   }

   @SideOnly(Side.CLIENT)
   public float getShadowSize() {
      return 0.0F;
   }

   public EntityLivingBase getTntPlacedBy() {
      return this.tntPlacedBy;
   }
}
