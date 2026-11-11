package com.electrifiedded.toomuchtnt;

import net.minecraft.util.EnumHand;
import net.minecraft.block.SoundType;
import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockEruptingTNT extends Block {
   @Override
   public BlockEruptingTNT setHardness(float hardness) {
      super.setHardness(hardness);
      return this;
   }

   @Override
   public Block setSoundType(SoundType sound) {
      return super.setSoundType(sound);
   }

   private final String name = "EruptingTNT";

   public BlockEruptingTNT(int par1) {
      super(Material.TNT);
      this.setCreativeTab(TooMuchTNT.tabTooMuchTNT);
      LegacyGameRegistry.registerBlock(this, "EruptingTNT");
      LegacyGameRegistry.registerItemModel(Item.getItemFromBlock(this), 0, "toomuchtnt:eruptingtnt", "inventory");
   }

      @Override
      public void onBlockAdded(World worldIn, BlockPos pos, IBlockState state) {
      super.onBlockAdded(worldIn, pos, state);
      if (worldIn.isBlockPowered(pos)) {
         this.onPlayerDestroy(worldIn, pos, worldIn.getBlockState(pos));
         worldIn.setBlockToAir(pos);
      }
   }

   public void neighborChanged(IBlockState state, World worldIn, BlockPos pos, Block neighborBlock, BlockPos fromPos) {
      if (worldIn.isBlockPowered(pos)) {
         this.onPlayerDestroy(worldIn, pos, worldIn.getBlockState(pos));
         worldIn.setBlockToAir(pos);
      }
   }

   @Override
   public int quantityDropped(Random par1Random) {
      return 1;
   }

   @Override
   public void onExplosionDestroy(World worldIn, BlockPos pos, Explosion explosionIn) {
      if (!worldIn.isRemote) {
         EntityEruptingTNTPrimed entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse1 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse2 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse3 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse4 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse5 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse6 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse7 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse8 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse9 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse10 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse11 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse12 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse13 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse14 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse15 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse16 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse17 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse18 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse19 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse20 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse21 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse22 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse23 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy()
         );
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse24 = true;
      }
   }

   public void onPlayerDestroy(World worldIn, BlockPos pos, IBlockState state) {
      this.explode(worldIn, pos, (EntityLivingBase)null);
   }

   public void explode(World worldIn, BlockPos pos, EntityLivingBase igniter) {
      if (!worldIn.isRemote) {
         EntityEruptingTNTPrimed entitytntprimed = new EntityEruptingTNTPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter
         );
         worldIn.spawnEntity(entitytntprimed);
         LegacySounds.playSoundAtEntity(worldIn, entitytntprimed, "game.tnt.primed", 1.0F, 1.0F);
         entitytntprimed.fuse1 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse2 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse3 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse4 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse5 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse6 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse7 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse8 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse9 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse10 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse11 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse12 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse13 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse14 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse15 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse16 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse17 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse18 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse19 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse20 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse21 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse22 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse23 = true;
         entitytntprimed = new EntityEruptingTNTPrimed(worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed.fuse24 = true;
      }
   }

   @Override
   public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
      if (playerIn.getHeldItemMainhand() != null) {
         Item item = playerIn.getHeldItemMainhand().getItem();
         if (item == Items.FLINT_AND_STEEL || item == Items.FIRE_CHARGE) {
            this.explode(worldIn, pos, playerIn);
            worldIn.setBlockToAir(pos);
            if (item == Items.FLINT_AND_STEEL) {
               playerIn.getHeldItemMainhand().damageItem(1, playerIn);
            } else if (!playerIn.capabilities.isCreativeMode) {
               playerIn.getHeldItemMainhand().shrink(1);
            }

            return true;
         }
      }

      return super.onBlockActivated(worldIn, pos, state, playerIn, hand, side, hitX, hitY, hitZ);
   }

   @Override
   public void onEntityCollision(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
      if (!worldIn.isRemote && entityIn instanceof EntityArrow) {
         EntityArrow entityarrow = (EntityArrow)entityIn;
         if (entityarrow.isBurning()) {
            this.explode(worldIn, pos, entityarrow.shootingEntity instanceof EntityLivingBase ? (EntityLivingBase)entityarrow.shootingEntity : null);
            worldIn.setBlockToAir(pos);
         }
      }
   }

   @Override
   public boolean canDropFromExplosion(Explosion explosionIn) {
      return false;
   }
}
