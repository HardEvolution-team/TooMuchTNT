package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.entity.LegacyThrowable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityNuclearDynamite extends EntityThrowable {
   public EntityNuclearDynamite(World par1World) {
      super(par1World);
   }

   public EntityNuclearDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      LegacyThrowable.applyLegacyThrowerInit(this, par2EntityLivingBase);
   }

   public EntityNuclearDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   @Override
   protected void onImpact(RayTraceResult par1MovingObjectPosition) {
      // impact is decided by the server only: the client copy has no thrower and used to "hit" the throwing player
      if (this.world.isRemote) return;
      if (par1MovingObjectPosition.entityHit != null && par1MovingObjectPosition.entityHit == this.getThrower() && this.ticksExisted < 20) return;
      this.world.setEntityState(this, (byte)3);
      this.impactBody(par1MovingObjectPosition);
   }

   @Override
   public void handleStatusUpdate(byte id) {
      if (id == 3) {
         this.impactBody(new RayTraceResult(RayTraceResult.Type.MISS, new net.minecraft.util.math.Vec3d(this.posX, this.posY, this.posZ), net.minecraft.util.EnumFacing.UP, new net.minecraft.util.math.BlockPos(this)));
      }
   }

   private void impactBody(RayTraceResult par1MovingObjectPosition) {
      if (par1MovingObjectPosition.entityHit != null) {
         byte b0 = 0;
         par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), b0);
      }

      for (int i = 0; i < 8; i++) {
         this.world.spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY, this.posZ, 1.0, 5.0, 0.0, new int[0]);
      }

      float f = TooMuchTNT.NuclearDynamitesize;
      if (!this.world.isRemote) {
         ExplosionNuclearDynamite explosion = new ExplosionNuclearDynamite(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      ExplosionParticleNuclear explosion = new ExplosionParticleNuclear(
         this.world, (Entity)null, this.posX, this.posY, this.posZ, f
      );
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      float f1 = 15.0F;
      ExplosionNuclearTNT2 explosion1 = new ExplosionNuclearTNT2(
         this.world, (Entity)null, this.posX + 30.0, this.posY + 5.0, this.posZ, f1
      );
      explosion1.doExplosionA();
      explosion1.doExplosionB(true);
      ExplosionNuclearTNT2 explosion2 = new ExplosionNuclearTNT2(
         this.world, (Entity)null, this.posX - 30.0, this.posY + 5.0, this.posZ, f1
      );
      explosion2.doExplosionA();
      explosion2.doExplosionB(true);
      ExplosionNuclearTNT2 explosion3 = new ExplosionNuclearTNT2(
         this.world, (Entity)null, this.posX, this.posY + 5.0, this.posZ + 30.0, f1
      );
      explosion3.doExplosionA();
      explosion3.doExplosionB(true);
      ExplosionNuclearTNT2 explosion4 = new ExplosionNuclearTNT2(
         this.world, (Entity)null, this.posX, this.posY + 5.0, this.posZ - 30.0, f1
      );
      explosion4.doExplosionA();
      explosion4.doExplosionB(true);
      this.setDead();
   }

   @Override
   public void onUpdate() {
      super.onUpdate();
      this.world.spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 1.0, 5.0, 0.0, new int[0]);
   }
}
