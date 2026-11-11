package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityPickleHam2Primed extends Entity {
   public int fuse = TooMuchTNT.SandFirework2fuse;
   private EntityLivingBase tntPlacedBy;

   public EntityPickleHam2Primed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityPickleHam2Primed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.75F;
      this.motionY = 1.0000000029802323;
      this.motionZ = -((float)Math.cos(f)) * 0.75F;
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
      this.motionY -= 0.05999999910593033;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.0;
         this.motionZ *= 0.0;
         this.motionY *= -0.5;
         this.setDead();
         this.explode();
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
      }
   }

   private void explode() {
      float f = TooMuchTNT.EasterEggsize;
      if (!this.world.isRemote) {
         ExplosionPickleHam2 explosion = new ExplosionPickleHam2(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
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
