package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.entity.LegacyThrowable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityReactionDynamite extends EntityThrowable {
   public int fuse;

   public ExplosionReactionTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionReactionTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionReactionTNT explosion = new ExplosionReactionTNT(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityReactionDynamite(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.ReactionDynamitefuse;
   }

   public EntityReactionDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      LegacyThrowable.applyLegacyThrowerInit(this, par2EntityLivingBase);
      this.fuse = TooMuchTNT.ReactionDynamitefuse;
   }

   public EntityReactionDynamite(World par1World, double par2, double par4, double par6) {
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
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 1.0, 5.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 0.5, 2.0, 2.0, new int[0]);
      }

      this.setVelocity(0.0, 0.0, 0.0);
      this.fuse = 40;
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

         ExplosionParticleChemical explosion = new ExplosionParticleChemical(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 1.0, 5.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 0.3, this.posZ, 0.5, 2.0, 2.0, new int[0]);
      }

      if (this.fuse <= 40) {
         this.setVelocity(0.0, 0.0, 0.0);
      }

      if (this.fuse == 39) {
         this.explode();
      }

      if (this.fuse == 36) {
         this.explode();
      }

      if (this.fuse == 33) {
         this.explode();
      }

      if (this.fuse == 30) {
         this.explode();
      }

      if (this.fuse == 27) {
         this.explode();
      }

      if (this.fuse == 24) {
         this.explode();
      }

      if (this.fuse == 21) {
         this.explode();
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
      double x = 15.0 * (-((float)Math.sin((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double y = 15.0 * (Math.random() - 0.75);
      double z = 15.0 * (-((float)Math.cos((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double x2 = this.posX + x;
      double y2 = this.posY + y;
      double z2 = this.posZ + z;
      float f = TooMuchTNT.ReactionDynamitesize;
      if (!this.world.isRemote) {
         this.createExplosion(this, x2, y2, z2, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(this.world, (Entity)null, x2, y2, z2, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }
}
