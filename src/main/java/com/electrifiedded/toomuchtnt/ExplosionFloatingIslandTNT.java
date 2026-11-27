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

public class ExplosionFloatingIslandTNT {
   public boolean isFlaming = true;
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

   public ExplosionFloatingIslandTNT(World par1World, Entity par2Entity, double par3, double par5, double par7, float par9) {
      this.DropsBlocks = TooMuchTNT.DropsBlocks;
      this.isSmoking = true;
      this.field_77289_h = TooMuchTNT.FloatingIslandTNTsmoothness;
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
      this.field_77289_h = com.electrifiedded.archaiclib.world.BlastBatch.rayGrid(this.field_77289_h, this.explosionSize, Math.max(1.0, Math.max(Math.max(1.0, (double)(8.0)), 1.0)));
      float f = this.explosionSize;
      com.electrifiedded.archaiclib.util.BlockPosSet hashset = new com.electrifiedded.archaiclib.util.BlockPosSet();

      com.electrifiedded.archaiclib.world.ParallelRays.run(this.worldObj, this.field_77289_h, i -> {
         for (int j = 0; j < this.field_77289_h; j++) {
            for (int k = 0; k < this.field_77289_h; k++) {
               if (i == 0 || i == this.field_77289_h - 1 || j == 0 || j == this.field_77289_h - 1 || k == 0 || k == this.field_77289_h - 1) {
                  double d3 = i / (this.field_77289_h - 1.0F) * 2.0F - 1.0F;
                  double d4 = j / (this.field_77289_h - 1.0F) * 1.0F - 1.0F;
                  double d5 = k / (this.field_77289_h - 1.0F) * 2.0F - 1.0F;
                  double d6 = Math.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
                  d3 /= d6;
                  d4 /= d6;
                  d5 /= d6;
                  float f1 = this.explosionSize * (0.9F + this.worldObj.rand.nextFloat() * 0.3F);
                  double d0 = this.explosionX;
                  double d1 = this.explosionY;
                  double d2 = this.explosionZ;

                  for (float f2 = 0.3F; f1 > 0.0F; f1 -= f2 * 0.75F) {
                     BlockPos blockpos = new BlockPos(d0, d1, d2);
                     int l = MathHelper.floor(d0);
                     int i1 = MathHelper.floor(d1);
                     int j1 = MathHelper.floor(d2);
                     IBlockState iblockstate = com.electrifiedded.archaiclib.world.ParallelRays.state(this.worldObj, blockpos);
                     if (iblockstate.getMaterial() != Material.AIR && iblockstate.getBlock() != TooMuchTNT.FloatingIslandTNT) {
                        float f3 = this.exploder != null
                           ? this.exploder.getExplosionResistance(this.TNT, this.worldObj, blockpos, iblockstate)
                           : iblockstate.getBlock().getExplosionResistance(this.worldObj, blockpos, (Entity)null, this.TNT);
                        f1 -= (f3 + 1000.0F) * f2;
                     }

                     if (f1 > 0.0F && (this.exploder == null || this.exploder.canExplosionDestroyBlock(this.TNT, this.worldObj, blockpos, iblockstate, f1))) {
                        hashset.add(blockpos);
                     }

                     d0 += d3 * f2;
                     d1 += d4 * f2 * 8.0;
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
      LegacySounds.playSoundEffect(this.worldObj, 
            this.explosionX,
            this.explosionY + TooMuchTNT.FloatingIslandHeight,
            this.explosionZ,
            "random.explode",
            8.0F,
            (1.0F + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2F) * 0.7F
         );
      if (this.explosionSize >= 2.0F && this.isSmoking) {
         this.worldObj
            .spawnParticle(
               EnumParticleTypes.EXPLOSION_HUGE, this.explosionX, this.explosionY + TooMuchTNT.FloatingIslandHeight, this.explosionZ, 1.0, 0.0, 0.0, new int[0]
            );
      } else {
         this.worldObj
            .spawnParticle(
               EnumParticleTypes.EXPLOSION_LARGE,
               this.explosionX,
               this.explosionY + TooMuchTNT.FloatingIslandHeight,
               this.explosionZ,
               1.0,
               0.0,
               0.0,
               new int[0]
            );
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
               this.worldObj
                  .spawnParticle(
                     EnumParticleTypes.EXPLOSION_NORMAL,
                     (d0 + this.explosionX * 1.0) / 2.0,
                     (d1 + this.explosionY * 1.0) / 2.0 + TooMuchTNT.FloatingIslandHeight,
                     (d2 + this.explosionZ * 1.0) / 2.0,
                     d3,
                     d4,
                     d5,
                     new int[0]
                  );
               this.worldObj.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, d0, d1 + TooMuchTNT.FloatingIslandHeight, d2, d3, d4, d5, new int[0]);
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
            BlockPos blockpos0 = new BlockPos(i, j, k);
            BlockPos blockpos1 = new BlockPos(i, j - 1, k);
            BlockPos blockpos2 = new BlockPos(i, j - 2, k);
            BlockPos blockpos3 = new BlockPos(i, j - 3, k);
            BlockPos blockpos4 = new BlockPos(i, j - 4, k);
            BlockPos blockpos5 = new BlockPos(i, j - 5, k);
            BlockPos blockpos6 = new BlockPos(i, j - 6, k);
            BlockPos blockpos7 = new BlockPos(i, j - 7, k);
            BlockPos blockpos8 = new BlockPos(i, j - 8, k);
            BlockPos blockpos9 = new BlockPos(i, j - 9, k);
            BlockPos blockpos10 = new BlockPos(i, j - 10, k);
            Block block1 = this.worldObj.getBlockState(blockpos1).getBlock();
            Block block2 = this.worldObj.getBlockState(blockpos2).getBlock();
            Block block3 = this.worldObj.getBlockState(blockpos3).getBlock();
            Block block4 = this.worldObj.getBlockState(blockpos4).getBlock();
            Block block5 = this.worldObj.getBlockState(blockpos5).getBlock();
            Block block6 = this.worldObj.getBlockState(blockpos6).getBlock();
            Block block7 = this.worldObj.getBlockState(blockpos7).getBlock();
            Block block8 = this.worldObj.getBlockState(blockpos8).getBlock();
            Block block9 = this.worldObj.getBlockState(blockpos9).getBlock();
            Block block10 = this.worldObj.getBlockState(blockpos10).getBlock();
            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight, k), block1.getDefaultState());
               if (block1 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block1 == Blocks.GOLD_BLOCK
                  || block1 == Blocks.DIAMOND_BLOCK
                  || block1 == Blocks.ENDER_CHEST
                  || block1 == Blocks.BEDROCK
                  || block1 == Blocks.DRAGON_EGG
                  || block1 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 1, k), block2.getDefaultState());
               if (block2 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 1, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block2 == Blocks.GOLD_BLOCK
                  || block2 == Blocks.DIAMOND_BLOCK
                  || block2 == Blocks.ENDER_CHEST
                  || block2 == Blocks.BEDROCK
                  || block2 == Blocks.DRAGON_EGG
                  || block2 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 1, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 2, k), block3.getDefaultState());
               if (block3 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 2, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block3 == Blocks.GOLD_BLOCK
                  || block3 == Blocks.DIAMOND_BLOCK
                  || block3 == Blocks.ENDER_CHEST
                  || block3 == Blocks.BEDROCK
                  || block3 == Blocks.DRAGON_EGG
                  || block3 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 2, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 3, k), block4.getDefaultState());
               if (block4 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 3, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block4 == Blocks.GOLD_BLOCK
                  || block4 == Blocks.DIAMOND_BLOCK
                  || block4 == Blocks.ENDER_CHEST
                  || block4 == Blocks.BEDROCK
                  || block4 == Blocks.DRAGON_EGG
                  || block4 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 3, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 4, k), block5.getDefaultState());
               if (block5 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 4, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block5 == Blocks.GOLD_BLOCK
                  || block5 == Blocks.DIAMOND_BLOCK
                  || block5 == Blocks.ENDER_CHEST
                  || block5 == Blocks.BEDROCK
                  || block5 == Blocks.DRAGON_EGG
                  || block5 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 4, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 5, k), block6.getDefaultState());
               if (block6 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 5, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block6 == Blocks.GOLD_BLOCK
                  || block6 == Blocks.DIAMOND_BLOCK
                  || block6 == Blocks.ENDER_CHEST
                  || block6 == Blocks.BEDROCK
                  || block6 == Blocks.DRAGON_EGG
                  || block6 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 5, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 6, k), block7.getDefaultState());
               if (block7 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 6, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block7 == Blocks.GOLD_BLOCK
                  || block7 == Blocks.DIAMOND_BLOCK
                  || block7 == Blocks.ENDER_CHEST
                  || block7 == Blocks.BEDROCK
                  || block7 == Blocks.DRAGON_EGG
                  || block7 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 6, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 7, k), block8.getDefaultState());
               if (block8 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 7, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block8 == Blocks.GOLD_BLOCK
                  || block8 == Blocks.DIAMOND_BLOCK
                  || block8 == Blocks.ENDER_CHEST
                  || block8 == Blocks.BEDROCK
                  || block8 == Blocks.DRAGON_EGG
                  || block8 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 7, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 8, k), block9.getDefaultState());
               if (block9 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 8, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block9 == Blocks.GOLD_BLOCK
                  || block9 == Blocks.DIAMOND_BLOCK
                  || block9 == Blocks.ENDER_CHEST
                  || block9 == Blocks.BEDROCK
                  || block9 == Blocks.DRAGON_EGG
                  || block9 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 8, k), Blocks.STONE.getDefaultState());
               }
            }

            if (this.worldObj.getBlockState(blockpos0).getMaterial() == Material.AIR) {
               this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 9, k), block10.getDefaultState());
               if (block10 == Blocks.TALLGRASS) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 9, k), Blocks.TALLGRASS.getStateFromMeta(1), 3);
               }

               if (block10 == Blocks.GOLD_BLOCK
                  || block10 == Blocks.DIAMOND_BLOCK
                  || block10 == Blocks.ENDER_CHEST
                  || block10 == Blocks.BEDROCK
                  || block10 == Blocks.DRAGON_EGG
                  || block10 == Blocks.ENCHANTING_TABLE) {
                  this.worldObj.setBlockState(new BlockPos(i, j + TooMuchTNT.FloatingIslandHeight - 9, k), Blocks.STONE.getDefaultState());
               }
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
            this.exploder instanceof EntityFloatingIslandTNTPrimed
               ? ((EntityFloatingIslandTNTPrimed)this.exploder).getTntPlacedBy()
               : (this.exploder instanceof EntityLivingBase ? (EntityLivingBase)this.exploder : null)
         );
   }
}
