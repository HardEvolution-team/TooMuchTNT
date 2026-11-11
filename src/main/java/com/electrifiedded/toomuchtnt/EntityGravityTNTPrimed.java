package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityGravityTNTPrimed extends Entity {
   public int fuse = TooMuchTNT.GravityTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public EntityGravityTNTPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityGravityTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.GravityTNTfuse;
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
      return true;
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
      this.motionY--;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 100) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 103) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 106) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 109) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 112) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 115) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 118) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 121) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 124) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 127) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 130) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 133) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 136) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 139) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 142) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 145) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 148) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 151) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 154) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 157) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 160) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 163) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 166) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 169) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 172) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 175) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 178) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 181) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 184) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 187) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 190) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 193) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == TooMuchTNT.GravityTNTfuse - 196) {
         float f = TooMuchTNT.GravityTNTsize;
         ExplosionGravityTNT explosion = new ExplosionGravityTNT(
            this.world, (Entity)null, this.posX, this.posY + 2.0, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX + 1.0, this.posY + 0.5, this.posZ, -0.1, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX - 1.0, this.posY + 0.5, this.posZ, 0.1, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 0.5, this.posZ + 1.0, 0.0, 0.0, -0.1, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 0.5, this.posZ - 1.0, 0.0, 0.0, 0.1, new int[0]);
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 0.7, this.posY + 0.5, this.posZ + 0.7, -0.07, 0.0, -0.07, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 0.7, this.posY + 0.5, this.posZ + 0.7, 0.07, 0.0, -0.07, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 0.7, this.posY + 0.5, this.posZ - 0.7, -0.07, 0.0, 0.07, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 0.7, this.posY + 0.5, this.posZ - 0.7, 0.07, 0.0, 0.07, new int[0]
            );
      }
   }

   private void explode() {
      float f = TooMuchTNT.GravityTNTsize;
      ExplosionGravityTNT2 explosion = new ExplosionGravityTNT2(this.world, (Entity)null, this.posX, this.posY, this.posZ, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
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
