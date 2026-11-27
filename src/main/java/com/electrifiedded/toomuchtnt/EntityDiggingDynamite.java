package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.entity.LegacyThrowable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class EntityDiggingDynamite extends EntityThrowable {
   public int fuse;

   public ExplosionDiggingDynamite createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionDiggingDynamite newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionDiggingDynamite explosion = new ExplosionDiggingDynamite(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      for (EntityPlayer entityplayer : this.world.playerEntities) {
         if (entityplayer.getDistanceSq(par2, par4, par6) < 4096.0) {
            ((EntityPlayerMP)entityplayer)
               .connection
               .sendPacket(
                  new SPacketExplosion(par2, par4, par6, par8, com.electrifiedded.archaiclib.world.BlastBatch.packetSample(explosion.affectedBlockPositions), (Vec3d)explosion.getPlayerKnockbackMap().get(entityplayer))
               );
         }
      }

      return explosion;
   }

   public EntityDiggingDynamite(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.DiggingDynamitefuse;
   }

   public EntityDiggingDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      LegacyThrowable.applyLegacyThrowerInit(this, par2EntityLivingBase, 0.5F, 1.0F, 0.0F);
      this.fuse = TooMuchTNT.DiggingDynamitefuse;
   }

   public EntityDiggingDynamite(World par1World, double par2, double par4, double par6) {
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
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0, new int[0]);
      }

      if (!this.world.isRemote) {
         float f = TooMuchTNT.CubicTNTsize;
         this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
         this.createExplosion(this, this.posX, this.posY + 1.0, this.posZ, f, true);
         this.createExplosion(this, this.posX, this.posY - 1.0, this.posZ, f, true);
      }
   }

   @Override
   public void onUpdate() {
      super.onUpdate();
      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            float f = TooMuchTNT.CubicTNTsize;
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
            this.createExplosion(this, this.posX, this.posY + 1.0, this.posZ, f, true);
            this.createExplosion(this, this.posX, this.posY - 1.0, this.posZ, f, true);
         }
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 0.3, this.posZ, 0.0, 0.0, 0.0, new int[0]);
      }

      float f3 = this.getGravityVelocity();
      this.motionY += f3 * 1.0;
   }

   protected float func_70182_d() {
      return 0.5F;
   }
}
