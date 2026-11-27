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

public class EntityCustomTNTPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;
   public boolean onImpact = TooMuchTNT.CustomTNTexplodesOnImpactToGround;
   public boolean GhostTNT = TooMuchTNT.CustomTNTfallsThroughBlocks;

   public ExplosionCustomTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionCustomTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionCustomTNT explosion = new ExplosionCustomTNT(this.world, par1Entity, par2, par4, par6, par8);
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

   public EntityCustomTNTPrimed(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.CustomTNTfuseLength;
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      if (this.GhostTNT) {
         this.fallDistance = this.height / 2.0F - 60.0F;
      } else {
         this.fallDistance = this.height / 2.0F;
      }
   }

   public EntityCustomTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * (0.02F * (1.0F * TooMuchTNT.CustomTNTradiusOfMovementOnXaxis));
      this.motionY = 0.2F * TooMuchTNT.CustomTNTjumpHeight;
      this.motionZ = -((float)Math.cos(f)) * (0.02F * (1.0F * TooMuchTNT.CustomTNTradiusOfMovementOnXaxis));
      this.fuse = TooMuchTNT.CustomTNTfuseLength;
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
      this.motionY = this.motionY - 0.04F * TooMuchTNT.CustomTNTfallingSpeed;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (this.onImpact && this.onGround) {
         float f = TooMuchTNT.CustomTNTsize;
         ExplosionCustomTNT explosion = new ExplosionCustomTNT(this.world, (Entity)null, this.posX, this.posY, this.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
         this.setDead();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            this.explode();
         }
      } else {
         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 10) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 10 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 20) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 5.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 20 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 30) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 30 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 40) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 40 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 50) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 50 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 60) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 0.5, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 60 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 70) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 70 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 80) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, -2.0, -2.0, -2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 80 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 90) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 90 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 100) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 5.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 100 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 110) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 110 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 120) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 120 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 130) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 130 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 140) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 0.5, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 140 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 150) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 150 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 160) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, -2.0, -2.0, -2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 160 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 170) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 170 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 180) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 5.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 180 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 190) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 190 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 200) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 200 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 210) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 210 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 220) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 0.5, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 220 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 230) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 230 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 240) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, -2.0, -2.0, -2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 240 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 250) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 250 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 260) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 5.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 260 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 270) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 270 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 280) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 280 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 290) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 290 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 300) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 0.5, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 300 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 310) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 310 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 320) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, -2.0, -2.0, -2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 320 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 360) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 360 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 400) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 5.0, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 400 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 440) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 440 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 480) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 480 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 520) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 520 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 560) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 0.5, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 560 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 600) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 2.0, 2.0, 2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 600 && this.fuse >= TooMuchTNT.CustomTNTfuseLength - 640) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, -2.0, -2.0, -2.0, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.CustomTNTfuseLength - 640) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         }
      }
   }

   private void explode() {
      float f = 1.0F * TooMuchTNT.CustomTNTsize;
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
