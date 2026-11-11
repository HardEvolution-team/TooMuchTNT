package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityChemicalMeltPrimed extends Entity {
   public int fuse = TooMuchTNT.ChemicalMeltfuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionChemicalMelt createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionChemicalMelt newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionChemicalMelt explosion = new ExplosionChemicalMelt(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityChemicalMeltPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityChemicalMeltPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 1.0F * Math.random();
      this.motionY = Math.abs(0.5 * Math.random()) + Math.abs(Math.random() * 0.5);
      this.motionZ = -((float)Math.cos(f)) * 1.0F * Math.random();
      this.fuse = TooMuchTNT.ChemicalMeltfuse;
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
      this.motionY -= 0.10999999910593034;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
         this.explode();
      }

      if (this.collided) {
         this.explode();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.5, this.posZ, 1.0, 5.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.2, this.posY + 0.5, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 0.5, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.5, this.posZ + 0.2, 0.2, 0.5, 0.2, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.5, this.posZ - 0.2, 0.2, 0.5, 0.2, new int[0]);
      }
   }

   private void explode() {
      float f = TooMuchTNT.ChemicalMeltsize;
      if (!this.world.isRemote) {
         this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
      }

      if (this.rand.nextInt(50) == 0) {
         ExplosionParticleChemical explosion = new ExplosionParticleChemical(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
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
