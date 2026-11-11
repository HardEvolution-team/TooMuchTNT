package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityChicxulubPrimed extends Entity {
   public int fuse = TooMuchTNT.MeteorTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public EntityChicxulubPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(8.0F, 8.0F);
      this.fallDistance = this.height / 8.0F;
   }

   public EntityChicxulubPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.0;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.MeteorTNTfuse;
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
      this.motionY -= 0.17;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.0;
      this.motionY *= 0.98F;
      this.motionZ *= 0.0;
      if (this.onGround) {
         this.motionX *= 0.0;
         this.motionZ *= 0.0;
         this.motionY *= -1.5;
         float f = TooMuchTNT.Chicxulubsize;
         ExplosionChicxulub explosion = new ExplosionChicxulub(this.world, (Entity)null, this.posX, this.posY, this.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
         this.setDead();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
      } else {
         double x = 4.0 * (-((float)Math.sin((float)(Math.random() * Math.PI * 2.0))) * Math.random()) + 0.5;
         double y = 4.0 * (-((float)Math.tan((float)(Math.random() * Math.PI * 2.0))) * Math.random()) + 0.5;
         double z = 4.0 * (-((float)Math.cos((float)(Math.random() * Math.PI * 2.0))) * Math.random()) + 0.5;
         this.world
            .spawnParticle(EnumParticleTypes.EXPLOSION_HUGE, this.posX, this.posY + 1.5, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.EXPLOSION_HUGE, this.posX + x, this.posY + y, this.posZ + z, 0.0, 0.0, 0.0, new int[0]);
         this.setFire(15);
      }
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
