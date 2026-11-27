package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.entity.LegacyThrowable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityLightningDynamite extends EntityThrowable {
   public int fuse;

   public ExplosionLightningTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionLightningTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionLightningTNT explosion = new ExplosionLightningTNT(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityLightningDynamite(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.ReactionDynamitefuse;
   }

   public EntityLightningDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      LegacyThrowable.applyLegacyThrowerInit(this, par2EntityLivingBase);
      this.fuse = TooMuchTNT.ReactionDynamitefuse;
   }

   public EntityLightningDynamite(World par1World, double par2, double par4, double par6) {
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
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 1.5, 1.5, 0.8, new int[0]);
      }

      this.setVelocity(0.0, 0.0, 0.0);
      this.fuse = 19;
   }

   @Override
   public void onUpdate() {
      super.onUpdate();
      if (this.fuse-- <= 0) {
         this.setDead();
         float f = TooMuchTNT.ReactionDynamitesize;
         if (!this.world.isRemote) {
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
         }
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 1.5, 1.5, 0.8, new int[0]);
      }

      if (this.fuse <= 19) {
         this.setVelocity(0.0, 0.0, 0.0);
      }

      if (this.fuse == 18) {
         this.explode();
      }

      if (this.fuse == 15) {
         this.explode();
      }

      if (this.fuse == 12) {
         this.explode();
      }

      if (this.fuse == 9) {
         this.explode();
      }

      if (this.fuse == 6) {
         this.explode();
      }

      if (this.fuse == 3) {
         this.explode();
      }
   }

   private void explode() {
      int number = 10;
      double x = this.posX + this.world.rand.nextInt(number) - number / 2;
      double z = this.posZ + this.world.rand.nextInt(number) - number / 2;
      double y;
      if (this.world.getBlockState(new BlockPos(x, this.posY - 1.0, z)).isFullBlock()) {
         y = this.posY;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 2.0, z)).isFullBlock()) {
         y = this.posY - 1.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 3.0, z)).isFullBlock()) {
         y = this.posY - 2.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 4.0, z)).isFullBlock()) {
         y = this.posY - 3.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 5.0, z)).isFullBlock()) {
         y = this.posY - 4.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 6.0, z)).isFullBlock()) {
         y = this.posY - 5.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 7.0, z)).isFullBlock()) {
         y = this.posY - 6.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 8.0, z)).isFullBlock()) {
         y = this.posY - 7.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 9.0, z)).isFullBlock()) {
         y = this.posY - 8.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 10.0, z)).isFullBlock()) {
         y = this.posY - 9.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 11.0, z)).isFullBlock()) {
         y = this.posY - 10.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 12.0, z)).isFullBlock()) {
         y = this.posY - 11.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 13.0, z)).isFullBlock()) {
         y = this.posY - 12.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 1.0, z)).isFullBlock()) {
         y = this.posY;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 2.0, z)).isFullBlock()) {
         y = this.posY + 1.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 3.0, z)).isFullBlock()) {
         y = this.posY + 2.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 4.0, z)).isFullBlock()) {
         y = this.posY + 3.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 5.0, z)).isFullBlock()) {
         y = this.posY + 4.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 6.0, z)).isFullBlock()) {
         y = this.posY + 5.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 7.0, z)).isFullBlock()) {
         y = this.posY + 6.0;
      } else {
         y = this.posY;
      }

      float f = TooMuchTNT.LightningDynamitesize;
      this.createExplosion(this, x, y, z, f, true);
   }
}
