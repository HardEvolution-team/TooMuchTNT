package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityDrillingTNTPrimed extends Entity {
   public int fuse = TooMuchTNT.DrillingTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionDrillingTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionDrillingTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionDrillingTNT explosion = new ExplosionDrillingTNT(this.world, par1Entity, par2, par4, par6, par8);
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

   public EntityDrillingTNTPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityDrillingTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.DrillingTNTfuse;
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
      this.motionY -= 0.04F;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            this.explode();
         }
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 2.5, this.posZ, 0.0, -0.2, 0.0, new int[0]);
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 0.4, this.posY + 1.7, this.posZ + 0.4, 0.0, -0.1, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 0.4, this.posY + 1.7, this.posZ - 0.4, 0.0, -0.1, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 0.4, this.posY + 1.7, this.posZ + 0.4, 0.0, -0.1, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 0.4, this.posY + 1.7, this.posZ - 0.4, 0.0, -0.1, 0.0, new int[0]
            );
      }
   }

   private void explode() {
      float f = TooMuchTNT.DrillingTNTsize;
      this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
      float f1 = TooMuchTNT.DrillingTNTsize - 3.0F;
      this.createExplosion(this, this.posX, this.posY - 30.0, this.posZ, f1, true);
      this.createExplosion(this, this.posX, this.posY - 55.0, this.posZ, f1, true);
      float f3 = 4.5F;
      ExplosionOceanTNT explosion3 = new ExplosionOceanTNT(
         this.world, (Entity)null, this.posX, this.posY - 90.0, this.posZ, f3
      );
      explosion3.doExplosionA();
      explosion3.doExplosionB(true);
      float f4 = 2.7F;
      ExplosionOceanTNT explosion4 = new ExplosionOceanTNT(this.world, (Entity)null, this.posX, 7.0, this.posZ, f4);
      explosion4.doExplosionA();
      explosion4.doExplosionB(true);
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
