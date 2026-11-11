package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.entity.LegacyThrowable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityTimerDynamite extends EntityThrowable {
   public int fuse;

   public EntityTimerDynamite(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.TimerDynamitefuse;
   }

   public EntityTimerDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      LegacyThrowable.applyLegacyThrowerInit(this, par2EntityLivingBase);
      this.fuse = TooMuchTNT.TimerDynamitefuse;
   }

   public EntityTimerDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   @Override
   protected void onImpact(RayTraceResult par1MovingObjectPosition) {
      if (par1MovingObjectPosition.entityHit != null) {
         byte b0 = 0;
         par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), b0);
      }

      int i = 0;

      while (i < 8) {
         i++;
      }

      this.setVelocity(0.0, 0.0, 0.0);
   }

   @Override
   public void onUpdate() {
      super.onUpdate();
      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            float f = TooMuchTNT.Dynamitex5size;
            this.world.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
         }
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 0.0, 0.0, 0.0, new int[0]);
      }
   }
}
