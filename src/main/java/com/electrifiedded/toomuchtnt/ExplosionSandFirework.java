package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class ExplosionSandFirework {
   public boolean isFlaming = false;
   public boolean DropsBlocks;
   public boolean isSmoking;
   private int field_77289_h;
   private Random explosionRNG;
   private World worldObj;
   public double explosionX;
   public double explosionY;
   public double explosionZ;
   public Entity exploder;
   public float explosionSize;
   public List<BlockPos> affectedBlockPositions;
   private Map<EntityPlayer, Vec3d> playerKnockbackMap;
   private Explosion TNT;

   public ExplosionSandFirework(World par1World, Entity par2Entity, double par3, double par5, double par7, float par9) {
      this.DropsBlocks = TooMuchTNT.DropsBlocks;
      this.isSmoking = true;
      this.field_77289_h = TooMuchTNT.SandFireworksmoothness;
      this.explosionRNG = new com.electrifiedded.archaiclib.util.FastRandom();
      this.affectedBlockPositions = new ArrayList<>();
      this.playerKnockbackMap = new HashMap<>();
      this.TNT = new Explosion(this.worldObj, this.exploder, this.explosionX, this.explosionY, this.explosionZ, this.explosionSize, false, true);
      this.worldObj = par1World;
      this.exploder = par2Entity;
      this.explosionSize = par9;
      this.explosionX = par3;
      this.explosionY = par5;
      this.explosionZ = par7;
   }

   public void doExplosionA() {
      if (this.worldObj.isRemote) return; // server computes blocks/damage; client gets chunk + sound
      boolean batch = com.electrifiedded.archaiclib.world.BlastBatch.open(this.worldObj);
      try {
         this.doExplosionA0();
      } finally {
         if (batch) com.electrifiedded.archaiclib.world.BlastBatch.close();
      }
   }

   private void doExplosionA0() {
      this.field_77289_h = com.electrifiedded.archaiclib.world.BlastBatch.rayGrid(this.field_77289_h, this.explosionSize, Math.max(1.0, Math.max(Math.max(1.0, 1.0), 1.0)));
      float f = this.explosionSize;
      com.electrifiedded.archaiclib.util.BlockPosSet hashset = new com.electrifiedded.archaiclib.util.BlockPosSet();

      com.electrifiedded.archaiclib.world.ParallelRays.run(this.worldObj, this.field_77289_h, i -> {
         for (int j = 0; j < this.field_77289_h; j++) {
            for (int k = 0; k < this.field_77289_h; k++) {
               if (i == 0 || i == this.field_77289_h - 1 || j == 0 || j == this.field_77289_h - 1 || k == 0 || k == this.field_77289_h - 1) {
                  double d3 = i / (this.field_77289_h - 1.0F) * 2.0F - 1.0F;
                  double d4 = j / (this.field_77289_h - 1.0F) * 2.0F - 1.0F;
                  double d5 = k / (this.field_77289_h - 1.0F) * 2.0F - 1.0F;
                  double d6 = Math.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
                  d3 /= d6;
                  d4 /= d6;
                  d5 /= d6;
                  float f1 = this.explosionSize * (0.7F + this.worldObj.rand.nextFloat() * 0.6F);
                  double d0 = this.explosionX;
                  double d1 = this.explosionY;
                  double d2 = this.explosionZ;

                  for (float f2 = 0.3F; f1 > 0.0F; f1 -= f2 * 0.75F) {
                     BlockPos blockpos = new BlockPos(d0, d1, d2);
                     int l = MathHelper.floor(d0);
                     int i1 = MathHelper.floor(d1);
                     int j1 = MathHelper.floor(d2);
                     IBlockState iblockstate = com.electrifiedded.archaiclib.world.ParallelRays.state(this.worldObj, blockpos);
                     if (iblockstate.getMaterial() != Material.AIR) {
                        float f3 = this.exploder != null
                           ? this.exploder.getExplosionResistance(this.TNT, this.worldObj, blockpos, iblockstate)
                           : iblockstate.getBlock().getExplosionResistance(this.worldObj, blockpos, (Entity)null, this.TNT);
                        f1 -= (f3 + 0.3F) * f2;
                     }

                     if (f1 > 0.0F && (this.exploder == null || this.exploder.canExplosionDestroyBlock(this.TNT, this.worldObj, blockpos, iblockstate, f1))) {
                        hashset.add(blockpos);
                     }

                     d0 += d3 * f2;
                     d1 += d4 * f2;
                     d2 += d5 * f2;
                  }
               }
            }
         }
      });

      this.affectedBlockPositions.addAll(hashset);
      this.explosionSize *= 2.0F;
      int var29 = MathHelper.floor(this.explosionX - this.explosionSize - 1.0);
      int j = MathHelper.floor(this.explosionX + this.explosionSize + 1.0);
      int kx = MathHelper.floor(this.explosionY - this.explosionSize - 1.0);
      int l1 = MathHelper.floor(this.explosionY + this.explosionSize + 1.0);
      int i2 = MathHelper.floor(this.explosionZ - this.explosionSize - 1.0);
      int j2 = MathHelper.floor(this.explosionZ + this.explosionSize + 1.0);
      List list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.exploder, new AxisAlignedBB(var29, kx, i2, j, l1, j2));
      Vec3d vec3 = new Vec3d(this.explosionX, this.explosionY, this.explosionZ);

      for (int k2 = 0; k2 < list.size(); k2++) {
         Entity entity = (Entity)list.get(k2);
         double d7 = entity.getDistance(this.explosionX, this.explosionY, this.explosionZ) / this.explosionSize;
         if (d7 <= 1.0) {
            double d0 = entity.posX - this.explosionX;
            double d1 = entity.posY + entity.getEyeHeight() - this.explosionY;
            double d2 = entity.posZ - this.explosionZ;
            double d8 = MathHelper.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
            if (d8 != 0.0) {
               d0 /= d8;
               d1 /= d8;
               d2 /= d8;
               double d9 = this.worldObj.getBlockDensity(vec3, entity.getEntityBoundingBox());
               double d10 = (1.0 - d7) * d9;
               double d11 = (entity instanceof EntityLivingBase ? EnchantmentProtection.getBlastDamageReduction((EntityLivingBase)entity, d10) : d10);
               entity.motionX += d0 * d11;
               entity.motionY += d1 * d11;
               entity.motionZ += d2 * d11;
               if (entity instanceof EntityPlayer) {
                  this.playerKnockbackMap.put((EntityPlayer)entity, new Vec3d(d0 * d10, d1 * d10, d2 * d10));
               }
            }
         }
      }

      this.explosionSize = f;
   }

   public void doExplosionB(boolean par1) {
      boolean batch = com.electrifiedded.archaiclib.world.BlastBatch.open(this.worldObj);
      try {
         this.doExplosionB0(par1);
      } finally {
         if (batch) com.electrifiedded.archaiclib.world.BlastBatch.close();
      }
   }

   private void doExplosionB0(boolean par1) {
      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      if (!this.worldObj.isRemote) {
         EntitySandFireworkPrimed2 entitytntprimed = new EntitySandFireworkPrimed2(
            this.worldObj, (float)this.explosionX + 0.5F, (float)this.explosionY + 0.5F, (float)this.explosionZ + 0.5F, null
         );
         this.worldObj.spawnEntity(entitytntprimed);
      }

      LegacySounds.playSoundEffect(this.worldObj, 
            this.explosionX,
            this.explosionY,
            this.explosionZ,
            "random.explode",
            4.0F,
            (1.0F + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2F) * 0.7F
         );
      if (this.explosionSize >= 2.0F && this.isSmoking) {
      }

      if (this.isSmoking) {
         for (BlockPos blockpos : this.affectedBlockPositions) {
            Block block = this.worldObj.getBlockState(blockpos).getBlock();
            if (par1) {
               double d0 = blockpos.getX() + this.worldObj.rand.nextFloat();
               double d1 = blockpos.getY() + this.worldObj.rand.nextFloat();
               double d2 = blockpos.getZ() + this.worldObj.rand.nextFloat();
               double d3 = d0 - this.explosionX;
               double d4 = d1 - this.explosionY;
               double d5 = d2 - this.explosionZ;
               double d6 = MathHelper.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
               d3 /= d6;
               d4 /= d6;
               d5 /= d6;
               double d7 = 0.5 / (d6 / this.explosionSize + 0.1);
               d7 *= this.worldObj.rand.nextFloat() * this.worldObj.rand.nextFloat() + 0.3F;
               d3 *= d7;
               d4 *= d7;
               d5 *= d7;
               this.worldObj.spawnParticle(EnumParticleTypes.REDSTONE, d0, d1, d2, d3 + 4.0, d4 + 5.0, d5, new int[0]);
            }

            if (block.getDefaultState().getMaterial() != Material.AIR) {
               if (this.DropsBlocks && block.canDropFromExplosion(this.TNT)) {
                  block.dropBlockAsItemWithChance(this.worldObj, blockpos, this.worldObj.getBlockState(blockpos), 1.0F / this.explosionSize, 0);
               }

               block.onBlockExploded(this.worldObj, blockpos, this.TNT);
            }
         }
      }

      if (this.isFlaming) {
         for (BlockPos blockpos : this.affectedBlockPositions) {
            int i = blockpos.getX();
            int j = blockpos.getY();
            int k = blockpos.getZ();
            BlockPos blockpos1 = new BlockPos(i, j, k);
            BlockPos blockpos2 = new BlockPos(i, j - 1, k);
            if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR
               && this.worldObj.getBlockState(blockpos2).isFullBlock()
               && this.explosionRNG.nextInt(3) == 0) {
               this.worldObj.setBlockState(new BlockPos(i, j, k), Blocks.FIRE.getDefaultState());
            }
         }
      }
   }

   public Map<EntityPlayer, Vec3d> getPlayerKnockbackMap() {
      return this.playerKnockbackMap;
   }

   public EntityLivingBase getExplosivePlacedBy() {
      return this.exploder == null
         ? null
         : (
            this.exploder instanceof EntitySandFireworkPrimed
               ? ((EntitySandFireworkPrimed)this.exploder).getTntPlacedBy()
               : (this.exploder instanceof EntityLivingBase ? (EntityLivingBase)this.exploder : null)
         );
   }
}
