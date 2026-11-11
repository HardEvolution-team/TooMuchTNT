package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityHexahedronPrimed extends Entity {
   public int fuse = TooMuchTNT.Hexahedronfuse;
   private EntityLivingBase tntPlacedBy;

   public EntityHexahedronPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityHexahedronPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.Hexahedronfuse;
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

      if (this.fuse == this.fuse / 2) {
         float f = TooMuchTNT.TNTx20size;
         ExplosionHexahedron2 explosion = new ExplosionHexahedron2(
            this.world, (Entity)null, this.posX + 0.0, this.posY + 2.5, this.posZ + 0.0, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 2.5, this.posZ + 2.0, -0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 2.5, this.posZ + 2.0, 0.0, -0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 2.5, this.posZ + 2.0, 0.0, 0.0, -0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY - 1.5, this.posZ - 2.0, 0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY - 1.5, this.posZ - 2.0, 0.0, 0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY - 1.5, this.posZ - 2.0, 0.0, 0.0, 0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 2.5, this.posZ + 2.0, 0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 2.5, this.posZ + 2.0, 0.0, -0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 2.5, this.posZ + 2.0, 0.0, 0.0, -0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY - 1.5, this.posZ + 2.0, -0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY - 1.5, this.posZ + 2.0, 0.0, 0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY - 1.5, this.posZ + 2.0, 0.0, 0.0, -0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 2.5, this.posZ - 2.0, -0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 2.5, this.posZ - 2.0, 0.0, -0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 2.5, this.posZ - 2.0, 0.0, 0.0, 0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY - 1.5, this.posZ + 2.0, 0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY - 1.5, this.posZ + 2.0, 0.0, 0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY - 1.5, this.posZ + 2.0, 0.0, 0.0, -0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 2.5, this.posZ - 2.0, 0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 2.5, this.posZ - 2.0, 0.0, -0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 2.5, this.posZ - 2.0, 0.0, 0.0, 0.5, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY - 1.5, this.posZ - 2.0, -0.5, 0.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY - 1.5, this.posZ - 2.0, 0.0, 0.5, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY - 1.5, this.posZ - 2.0, 0.0, 0.0, 0.5, new int[0]
            );
      }
   }

   private void explode() {
      float f = TooMuchTNT.HouseTNTsize;
      ExplosionHexahedron explosion1 = new ExplosionHexahedron(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 10.0, this.posZ + 0.0, f
      );
      explosion1.doExplosionA();
      explosion1.doExplosionB(true);
      ExplosionHexahedron explosion2 = new ExplosionHexahedron(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 5.0, this.posZ + 0.0, f
      );
      explosion2.doExplosionA();
      explosion2.doExplosionB(true);
      ExplosionHexahedron explosion3 = new ExplosionHexahedron(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 0.0, this.posZ + 0.0, f
      );
      explosion3.doExplosionA();
      explosion3.doExplosionB(true);
      ExplosionHexahedron explosion4 = new ExplosionHexahedron(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 5.0, this.posZ + 0.0, f
      );
      explosion4.doExplosionA();
      explosion4.doExplosionB(true);
      ExplosionHexahedron explosion5 = new ExplosionHexahedron(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 10.0, this.posZ + 0.0, f
      );
      explosion5.doExplosionA();
      explosion5.doExplosionB(true);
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
      return 1.0F;
   }

   public EntityLivingBase getTntPlacedBy() {
      return this.tntPlacedBy;
   }
}
