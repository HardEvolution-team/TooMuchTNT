package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityCubicTNTPrimed extends Entity {
   public int fuse = TooMuchTNT.CubicTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public EntityCubicTNTPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityCubicTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.CubicTNTfuse;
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
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 0.5, this.posZ, 0.0, 0.0, 0.0, new int[0]);
      }
   }

   private void explode() {
      float f = TooMuchTNT.CubicTNTsize;
      ExplosionCubicTNT explosion1 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 0.0, this.posZ + 0.0, f
      );
      explosion1.doExplosionA();
      explosion1.doExplosionB(true);
      ExplosionCubicTNT explosion2 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 1.0, this.posZ + 0.0, f
      );
      explosion2.doExplosionA();
      explosion2.doExplosionB(true);
      ExplosionCubicTNT explosion3 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 2.0, this.posZ + 0.0, f
      );
      explosion3.doExplosionA();
      explosion3.doExplosionB(true);
      ExplosionCubicTNT explosion4 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 1.0, this.posZ + 0.0, f
      );
      explosion4.doExplosionA();
      explosion4.doExplosionB(true);
      ExplosionCubicTNT explosion5 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 2.0, this.posZ + 0.0, f
      );
      explosion5.doExplosionA();
      explosion5.doExplosionB(true);
      ExplosionCubicTNT explosion6 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 0.0, this.posZ + 1.0, f
      );
      explosion6.doExplosionA();
      explosion6.doExplosionB(true);
      ExplosionCubicTNT explosion7 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 0.0, this.posZ + 2.0, f
      );
      explosion7.doExplosionA();
      explosion7.doExplosionB(true);
      ExplosionCubicTNT explosion8 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 0.0, this.posZ - 1.0, f
      );
      explosion8.doExplosionA();
      explosion8.doExplosionB(true);
      ExplosionCubicTNT explosion9 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 0.0, this.posZ - 2.0, f
      );
      explosion9.doExplosionA();
      explosion9.doExplosionB(true);
      ExplosionCubicTNT explosion10 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 1.0, this.posZ + 1.0, f
      );
      explosion10.doExplosionA();
      explosion10.doExplosionB(true);
      ExplosionCubicTNT explosion11 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 1.0, this.posZ - 1.0, f
      );
      explosion11.doExplosionA();
      explosion11.doExplosionB(true);
      ExplosionCubicTNT explosion12 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 1.0, this.posZ + 1.0, f
      );
      explosion12.doExplosionA();
      explosion12.doExplosionB(true);
      ExplosionCubicTNT explosion13 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 1.0, this.posZ - 1.0, f
      );
      explosion13.doExplosionA();
      explosion13.doExplosionB(true);
      ExplosionCubicTNT explosion14 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 2.0, this.posZ + 1.0, f
      );
      explosion14.doExplosionA();
      explosion14.doExplosionB(true);
      ExplosionCubicTNT explosion15 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 2.0, this.posZ + 2.0, f
      );
      explosion15.doExplosionA();
      explosion15.doExplosionB(true);
      ExplosionCubicTNT explosion16 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 2.0, this.posZ + 1.0, f
      );
      explosion16.doExplosionA();
      explosion16.doExplosionB(true);
      ExplosionCubicTNT explosion17 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 2.0, this.posZ + 2.0, f
      );
      explosion17.doExplosionA();
      explosion17.doExplosionB(true);
      ExplosionCubicTNT explosion18 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 2.0, this.posZ - 1.0, f
      );
      explosion18.doExplosionA();
      explosion18.doExplosionB(true);
      ExplosionCubicTNT explosion19 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 2.0, this.posZ - 2.0, f
      );
      explosion19.doExplosionA();
      explosion19.doExplosionB(true);
      ExplosionCubicTNT explosion20 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 2.0, this.posZ - 1.0, f
      );
      explosion20.doExplosionA();
      explosion20.doExplosionB(true);
      ExplosionCubicTNT explosion21 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 2.0, this.posZ - 2.0, f
      );
      explosion21.doExplosionA();
      explosion21.doExplosionB(true);
      ExplosionCubicTNT explosion22 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 1.0, this.posZ + 2.0, f
      );
      explosion22.doExplosionA();
      explosion22.doExplosionB(true);
      ExplosionCubicTNT explosion23 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 1.0, this.posZ + 2.0, f
      );
      explosion23.doExplosionA();
      explosion23.doExplosionB(true);
      ExplosionCubicTNT explosion24 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY + 1.0, this.posZ - 2.0, f
      );
      explosion24.doExplosionA();
      explosion24.doExplosionB(true);
      ExplosionCubicTNT explosion25 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 0.0, this.posY - 1.0, this.posZ - 2.0, f
      );
      explosion25.doExplosionA();
      explosion25.doExplosionB(true);
      ExplosionCubicTNT explosion26 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 0.0, this.posZ + 0.0, f
      );
      explosion26.doExplosionA();
      explosion26.doExplosionB(true);
      ExplosionCubicTNT explosion27 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 1.0, this.posZ + 0.0, f
      );
      explosion27.doExplosionA();
      explosion27.doExplosionB(true);
      ExplosionCubicTNT explosion28 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 2.0, this.posZ + 0.0, f
      );
      explosion28.doExplosionA();
      explosion28.doExplosionB(true);
      ExplosionCubicTNT explosion29 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 1.0, this.posZ + 0.0, f
      );
      explosion29.doExplosionA();
      explosion29.doExplosionB(true);
      ExplosionCubicTNT explosion30 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 2.0, this.posZ + 0.0, f
      );
      explosion30.doExplosionA();
      explosion30.doExplosionB(true);
      ExplosionCubicTNT explosion31 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 0.0, this.posZ + 1.0, f
      );
      explosion31.doExplosionA();
      explosion31.doExplosionB(true);
      ExplosionCubicTNT explosion32 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 0.0, this.posZ + 2.0, f
      );
      explosion32.doExplosionA();
      explosion32.doExplosionB(true);
      ExplosionCubicTNT explosion33 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 0.0, this.posZ - 1.0, f
      );
      explosion33.doExplosionA();
      explosion33.doExplosionB(true);
      ExplosionCubicTNT explosion34 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 0.0, this.posZ - 2.0, f
      );
      explosion34.doExplosionA();
      explosion34.doExplosionB(true);
      ExplosionCubicTNT explosion35 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 1.0, this.posZ + 1.0, f
      );
      explosion35.doExplosionA();
      explosion35.doExplosionB(true);
      ExplosionCubicTNT explosion36 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 1.0, this.posZ - 1.0, f
      );
      explosion36.doExplosionA();
      explosion36.doExplosionB(true);
      ExplosionCubicTNT explosion37 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 1.0, this.posZ + 1.0, f
      );
      explosion37.doExplosionA();
      explosion37.doExplosionB(true);
      ExplosionCubicTNT explosion38 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 1.0, this.posZ - 1.0, f
      );
      explosion38.doExplosionA();
      explosion38.doExplosionB(true);
      ExplosionCubicTNT explosion39 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 2.0, this.posZ + 1.0, f
      );
      explosion39.doExplosionA();
      explosion39.doExplosionB(true);
      ExplosionCubicTNT explosion40 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 2.0, this.posZ + 2.0, f
      );
      explosion40.doExplosionA();
      explosion40.doExplosionB(true);
      ExplosionCubicTNT explosion41 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 2.0, this.posZ + 1.0, f
      );
      explosion41.doExplosionA();
      explosion41.doExplosionB(true);
      ExplosionCubicTNT explosion42 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 2.0, this.posZ + 2.0, f
      );
      explosion42.doExplosionA();
      explosion42.doExplosionB(true);
      ExplosionCubicTNT explosion43 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 2.0, this.posZ - 1.0, f
      );
      explosion43.doExplosionA();
      explosion43.doExplosionB(true);
      ExplosionCubicTNT explosion44 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 2.0, this.posZ - 2.0, f
      );
      explosion44.doExplosionA();
      explosion44.doExplosionB(true);
      ExplosionCubicTNT explosion45 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 2.0, this.posZ - 1.0, f
      );
      explosion45.doExplosionA();
      explosion45.doExplosionB(true);
      ExplosionCubicTNT explosion46 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 2.0, this.posZ - 2.0, f
      );
      explosion46.doExplosionA();
      explosion46.doExplosionB(true);
      ExplosionCubicTNT explosion47 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 1.0, this.posZ + 2.0, f
      );
      explosion47.doExplosionA();
      explosion47.doExplosionB(true);
      ExplosionCubicTNT explosion48 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 1.0, this.posZ + 2.0, f
      );
      explosion48.doExplosionA();
      explosion48.doExplosionB(true);
      ExplosionCubicTNT explosion49 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY + 1.0, this.posZ - 2.0, f
      );
      explosion49.doExplosionA();
      explosion49.doExplosionB(true);
      ExplosionCubicTNT explosion50 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 1.0, this.posY - 1.0, this.posZ - 2.0, f
      );
      explosion50.doExplosionA();
      explosion50.doExplosionB(true);
      ExplosionCubicTNT explosion51 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 0.0, this.posZ + 0.0, f
      );
      explosion51.doExplosionA();
      explosion51.doExplosionB(true);
      ExplosionCubicTNT explosion52 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 1.0, this.posZ + 0.0, f
      );
      explosion52.doExplosionA();
      explosion52.doExplosionB(true);
      ExplosionCubicTNT explosion53 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 2.0, this.posZ + 0.0, f
      );
      explosion53.doExplosionA();
      explosion53.doExplosionB(true);
      ExplosionCubicTNT explosion54 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 1.0, this.posZ + 0.0, f
      );
      explosion54.doExplosionA();
      explosion54.doExplosionB(true);
      ExplosionCubicTNT explosion55 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 2.0, this.posZ + 0.0, f
      );
      explosion55.doExplosionA();
      explosion55.doExplosionB(true);
      ExplosionCubicTNT explosion56 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 0.0, this.posZ + 1.0, f
      );
      explosion56.doExplosionA();
      explosion56.doExplosionB(true);
      ExplosionCubicTNT explosion57 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 0.0, this.posZ + 2.0, f
      );
      explosion57.doExplosionA();
      explosion57.doExplosionB(true);
      ExplosionCubicTNT explosion58 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 0.0, this.posZ - 1.0, f
      );
      explosion58.doExplosionA();
      explosion58.doExplosionB(true);
      ExplosionCubicTNT explosion59 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 0.0, this.posZ - 2.0, f
      );
      explosion59.doExplosionA();
      explosion59.doExplosionB(true);
      ExplosionCubicTNT explosion60 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 1.0, this.posZ + 1.0, f
      );
      explosion60.doExplosionA();
      explosion60.doExplosionB(true);
      ExplosionCubicTNT explosion61 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 1.0, this.posZ - 1.0, f
      );
      explosion61.doExplosionA();
      explosion61.doExplosionB(true);
      ExplosionCubicTNT explosion62 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 1.0, this.posZ + 1.0, f
      );
      explosion62.doExplosionA();
      explosion62.doExplosionB(true);
      ExplosionCubicTNT explosion63 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 1.0, this.posZ - 1.0, f
      );
      explosion63.doExplosionA();
      explosion63.doExplosionB(true);
      ExplosionCubicTNT explosion64 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 2.0, this.posZ + 1.0, f
      );
      explosion64.doExplosionA();
      explosion64.doExplosionB(true);
      ExplosionCubicTNT explosion65 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 2.0, this.posZ + 2.0, f
      );
      explosion65.doExplosionA();
      explosion65.doExplosionB(true);
      ExplosionCubicTNT explosion66 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 2.0, this.posZ + 1.0, f
      );
      explosion66.doExplosionA();
      explosion66.doExplosionB(true);
      ExplosionCubicTNT explosion67 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 2.0, this.posZ + 2.0, f
      );
      explosion67.doExplosionA();
      explosion67.doExplosionB(true);
      ExplosionCubicTNT explosion68 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 2.0, this.posZ - 1.0, f
      );
      explosion68.doExplosionA();
      explosion68.doExplosionB(true);
      ExplosionCubicTNT explosion69 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 2.0, this.posZ - 2.0, f
      );
      explosion69.doExplosionA();
      explosion69.doExplosionB(true);
      ExplosionCubicTNT explosion70 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 2.0, this.posZ - 1.0, f
      );
      explosion70.doExplosionA();
      explosion70.doExplosionB(true);
      ExplosionCubicTNT explosion71 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 2.0, this.posZ - 2.0, f
      );
      explosion71.doExplosionA();
      explosion71.doExplosionB(true);
      ExplosionCubicTNT explosion72 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 1.0, this.posZ + 2.0, f
      );
      explosion72.doExplosionA();
      explosion72.doExplosionB(true);
      ExplosionCubicTNT explosion73 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 1.0, this.posZ + 2.0, f
      );
      explosion73.doExplosionA();
      explosion73.doExplosionB(true);
      ExplosionCubicTNT explosion74 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY + 1.0, this.posZ - 2.0, f
      );
      explosion74.doExplosionA();
      explosion74.doExplosionB(true);
      ExplosionCubicTNT explosion75 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX + 2.0, this.posY - 1.0, this.posZ - 2.0, f
      );
      explosion75.doExplosionA();
      explosion75.doExplosionB(true);
      ExplosionCubicTNT explosion76 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 0.0, this.posZ + 0.0, f
      );
      explosion76.doExplosionA();
      explosion76.doExplosionB(true);
      ExplosionCubicTNT explosion77 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 1.0, this.posZ + 0.0, f
      );
      explosion77.doExplosionA();
      explosion77.doExplosionB(true);
      ExplosionCubicTNT explosion78 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 2.0, this.posZ + 0.0, f
      );
      explosion78.doExplosionA();
      explosion78.doExplosionB(true);
      ExplosionCubicTNT explosion79 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 1.0, this.posZ + 0.0, f
      );
      explosion79.doExplosionA();
      explosion79.doExplosionB(true);
      ExplosionCubicTNT explosion80 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 2.0, this.posZ + 0.0, f
      );
      explosion80.doExplosionA();
      explosion80.doExplosionB(true);
      ExplosionCubicTNT explosion81 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 0.0, this.posZ + 1.0, f
      );
      explosion81.doExplosionA();
      explosion81.doExplosionB(true);
      ExplosionCubicTNT explosion82 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 0.0, this.posZ + 2.0, f
      );
      explosion82.doExplosionA();
      explosion82.doExplosionB(true);
      ExplosionCubicTNT explosion83 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 0.0, this.posZ - 1.0, f
      );
      explosion83.doExplosionA();
      explosion83.doExplosionB(true);
      ExplosionCubicTNT explosion84 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 0.0, this.posZ - 2.0, f
      );
      explosion84.doExplosionA();
      explosion84.doExplosionB(true);
      ExplosionCubicTNT explosion85 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 1.0, this.posZ + 1.0, f
      );
      explosion85.doExplosionA();
      explosion85.doExplosionB(true);
      ExplosionCubicTNT explosion86 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 1.0, this.posZ - 1.0, f
      );
      explosion86.doExplosionA();
      explosion86.doExplosionB(true);
      ExplosionCubicTNT explosion87 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 1.0, this.posZ + 1.0, f
      );
      explosion87.doExplosionA();
      explosion87.doExplosionB(true);
      ExplosionCubicTNT explosion88 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 1.0, this.posZ - 1.0, f
      );
      explosion88.doExplosionA();
      explosion88.doExplosionB(true);
      ExplosionCubicTNT explosion89 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 2.0, this.posZ + 1.0, f
      );
      explosion89.doExplosionA();
      explosion89.doExplosionB(true);
      ExplosionCubicTNT explosion90 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 2.0, this.posZ + 2.0, f
      );
      explosion90.doExplosionA();
      explosion90.doExplosionB(true);
      ExplosionCubicTNT explosion91 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 2.0, this.posZ + 1.0, f
      );
      explosion91.doExplosionA();
      explosion91.doExplosionB(true);
      ExplosionCubicTNT explosion92 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 2.0, this.posZ + 2.0, f
      );
      explosion92.doExplosionA();
      explosion92.doExplosionB(true);
      ExplosionCubicTNT explosion93 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 2.0, this.posZ - 1.0, f
      );
      explosion93.doExplosionA();
      explosion93.doExplosionB(true);
      ExplosionCubicTNT explosion94 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 2.0, this.posZ - 2.0, f
      );
      explosion94.doExplosionA();
      explosion94.doExplosionB(true);
      ExplosionCubicTNT explosion95 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 2.0, this.posZ - 1.0, f
      );
      explosion95.doExplosionA();
      explosion95.doExplosionB(true);
      ExplosionCubicTNT explosion96 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 2.0, this.posZ - 2.0, f
      );
      explosion96.doExplosionA();
      explosion96.doExplosionB(true);
      ExplosionCubicTNT explosion97 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 1.0, this.posZ + 2.0, f
      );
      explosion97.doExplosionA();
      explosion97.doExplosionB(true);
      ExplosionCubicTNT explosion98 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 1.0, this.posZ + 2.0, f
      );
      explosion98.doExplosionA();
      explosion98.doExplosionB(true);
      ExplosionCubicTNT explosion99 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY + 1.0, this.posZ - 2.0, f
      );
      explosion99.doExplosionA();
      explosion99.doExplosionB(true);
      ExplosionCubicTNT explosion100 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 1.0, this.posY - 1.0, this.posZ - 2.0, f
      );
      explosion100.doExplosionA();
      explosion100.doExplosionB(true);
      ExplosionCubicTNT explosion101 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 0.0, this.posZ + 0.0, f
      );
      explosion101.doExplosionA();
      explosion101.doExplosionB(true);
      ExplosionCubicTNT explosion102 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 1.0, this.posZ + 0.0, f
      );
      explosion102.doExplosionA();
      explosion102.doExplosionB(true);
      ExplosionCubicTNT explosion103 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 2.0, this.posZ + 0.0, f
      );
      explosion103.doExplosionA();
      explosion103.doExplosionB(true);
      ExplosionCubicTNT explosion104 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 1.0, this.posZ + 0.0, f
      );
      explosion104.doExplosionA();
      explosion104.doExplosionB(true);
      ExplosionCubicTNT explosion105 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 2.0, this.posZ + 0.0, f
      );
      explosion105.doExplosionA();
      explosion105.doExplosionB(true);
      ExplosionCubicTNT explosion106 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 0.0, this.posZ + 1.0, f
      );
      explosion106.doExplosionA();
      explosion106.doExplosionB(true);
      ExplosionCubicTNT explosion107 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 0.0, this.posZ + 2.0, f
      );
      explosion107.doExplosionA();
      explosion107.doExplosionB(true);
      ExplosionCubicTNT explosion108 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 0.0, this.posZ - 1.0, f
      );
      explosion108.doExplosionA();
      explosion108.doExplosionB(true);
      ExplosionCubicTNT explosion109 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 0.0, this.posZ - 2.0, f
      );
      explosion109.doExplosionA();
      explosion109.doExplosionB(true);
      ExplosionCubicTNT explosion110 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 1.0, this.posZ + 1.0, f
      );
      explosion110.doExplosionA();
      explosion110.doExplosionB(true);
      ExplosionCubicTNT explosion111 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 1.0, this.posZ - 1.0, f
      );
      explosion111.doExplosionA();
      explosion111.doExplosionB(true);
      ExplosionCubicTNT explosion112 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 1.0, this.posZ + 1.0, f
      );
      explosion112.doExplosionA();
      explosion112.doExplosionB(true);
      ExplosionCubicTNT explosion113 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 1.0, this.posZ - 1.0, f
      );
      explosion113.doExplosionA();
      explosion113.doExplosionB(true);
      ExplosionCubicTNT explosion114 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 2.0, this.posZ + 1.0, f
      );
      explosion114.doExplosionA();
      explosion114.doExplosionB(true);
      ExplosionCubicTNT explosion115 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 2.0, this.posZ + 2.0, f
      );
      explosion115.doExplosionA();
      explosion115.doExplosionB(true);
      ExplosionCubicTNT explosion116 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 2.0, this.posZ + 1.0, f
      );
      explosion116.doExplosionA();
      explosion116.doExplosionB(true);
      ExplosionCubicTNT explosion117 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 2.0, this.posZ + 2.0, f
      );
      explosion117.doExplosionA();
      explosion117.doExplosionB(true);
      ExplosionCubicTNT explosion118 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 2.0, this.posZ - 1.0, f
      );
      explosion118.doExplosionA();
      explosion118.doExplosionB(true);
      ExplosionCubicTNT explosion119 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 2.0, this.posZ - 2.0, f
      );
      explosion119.doExplosionA();
      explosion119.doExplosionB(true);
      ExplosionCubicTNT explosion120 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 2.0, this.posZ - 1.0, f
      );
      explosion120.doExplosionA();
      explosion120.doExplosionB(true);
      ExplosionCubicTNT explosion121 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 2.0, this.posZ - 2.0, f
      );
      explosion121.doExplosionA();
      explosion121.doExplosionB(true);
      ExplosionCubicTNT explosion122 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 1.0, this.posZ + 2.0, f
      );
      explosion122.doExplosionA();
      explosion122.doExplosionB(true);
      ExplosionCubicTNT explosion123 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 1.0, this.posZ + 2.0, f
      );
      explosion123.doExplosionA();
      explosion123.doExplosionB(true);
      ExplosionCubicTNT explosion124 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY + 1.0, this.posZ - 2.0, f
      );
      explosion124.doExplosionA();
      explosion124.doExplosionB(true);
      ExplosionCubicTNT explosion125 = new ExplosionCubicTNT(
         this.world, (Entity)null, this.posX - 2.0, this.posY - 1.0, this.posZ - 2.0, f
      );
      explosion125.doExplosionA();
      explosion125.doExplosionB(true);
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
