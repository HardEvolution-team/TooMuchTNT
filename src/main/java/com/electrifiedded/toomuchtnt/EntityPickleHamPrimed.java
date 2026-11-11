package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityPickleHamPrimed extends Entity {
   public int fuse = TooMuchTNT.EasterEggfuse;
   private EntityLivingBase tntPlacedBy;

   public EntityPickleHamPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityPickleHamPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.EasterEggfuse;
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
         this.explode();
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.0, this.posZ + 0.4, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.0, this.posZ + 0.4, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.0, this.posZ - 0.4, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.0, this.posZ - 0.4, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.5, this.posY + 0.9, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.5, this.posY + 0.9, this.posZ, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.9, this.posZ + 0.5, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.9, this.posZ - 0.5, 4.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.2, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.2, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.2, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.2, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.2, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.0, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.8, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.0, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.8, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 2.0, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.8, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.0, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.2, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.4, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.2, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.0, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.8, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.0, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.2, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 1.4, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.2, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.8, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.8, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.8, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.8, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.8, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.0, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.2, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.0, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.6, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.6, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.6, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.6, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.6, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 1.8, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.0, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.2, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.4, this.posY + 1.8, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.4, this.posY + 1.6, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.4, this.posY + 1.4, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.4, this.posY + 1.2, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 2.4, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
      }
   }

   private void explode() {
      float f = TooMuchTNT.EasterEggsize;
      if (!this.world.isRemote) {
         ExplosionPickleHam explosion = new ExplosionPickleHam(this.world, (Entity)null, this.posX, this.posY, this.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      ExplosionParticleHam explosion = new ExplosionParticleHam(this.world, (Entity)null, this.posX, this.posY, this.posZ, f);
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
