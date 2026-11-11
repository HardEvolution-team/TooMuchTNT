package com.electrifiedded.toomuchtnt;

import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;

import net.minecraft.block.SoundType;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockNuclearWaste extends Block {
   @Override
   public BlockNuclearWaste setHardness(float hardness) {
      super.setHardness(hardness);
      return this;
   }

   @Override
   public Block setSoundType(SoundType sound) {
      return super.setSoundType(sound);
   }

   private final String name = "NuclearWaste";

   protected BlockNuclearWaste(int par1) {
      super(Material.SNOW);
      this.setTickRandomly(true);
      this.setCreativeTab(TooMuchTNT.tabTooMuchTNT);
      LegacyGameRegistry.registerBlock(this, "NuclearWaste");
      LegacyGameRegistry.registerItemModel(Item.getItemFromBlock(this), 0, "toomuchtnt:nuclearwaste", "inventory");
   }

   @Override
   public Item getItemDropped(IBlockState state, Random rand, int fortune) {
      return rand.nextInt(4) == 0 ? Items.SLIME_BALL : Items.AIR;
   }

   @Override
   public void onEntityCollision(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
      entityIn.attackEntityFrom(DamageSource.CACTUS, 1.0F);
      if (entityIn instanceof EntityLivingBase) {
         ((EntityLivingBase)entityIn).addPotionEffect(new PotionEffect(MobEffects.POISON, 150, 0));
      }
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void randomDisplayTick(IBlockState state, World worldIn, BlockPos pos, Random rand) {
      super.randomDisplayTick(state, worldIn, pos, rand);
      if (rand.nextInt(10) == 0) {
         worldIn.spawnParticle(
            EnumParticleTypes.REDSTONE,
            pos.getX() + rand.nextDouble(),
            pos.getY() + 0.3F,
            pos.getZ() + rand.nextDouble(),
            1.0,
            5.0,
            0.0,
            new int[0]
         );
      }
   }

   @Override
   public MapColor getMapColor(IBlockState state, IBlockAccess worldIn, BlockPos pos) {
      return MapColor.LIME;
   }

   private static final AxisAlignedBB LAYER_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);

   @Override
   public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
      return LAYER_AABB;
   }

   @Override
   public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess worldIn, BlockPos pos) {
      return NULL_AABB;
   }

   @Override
   public boolean isOpaqueCube(IBlockState state) {
      return false;
   }

   @Override
   public boolean isFullCube(IBlockState state) {
      return false;
   }


   @Override
   public boolean canPlaceBlockAt(World worldIn, BlockPos pos) {
      IBlockState iblockstate = worldIn.getBlockState(pos.down());
      Block block = iblockstate.getBlock();
      return block != Blocks.ICE && block != Blocks.PACKED_ICE
         ? (block.isLeaves(iblockstate, worldIn, pos.down()) ? true : iblockstate.isOpaqueCube())
         : false;
   }

   public void neighborChanged(IBlockState state, World worldIn, BlockPos pos, Block neighborBlock, BlockPos fromPos) {
      this.checkAndDropBlock(worldIn, pos, state);
   }

   private boolean checkAndDropBlock(World worldIn, BlockPos pos, IBlockState state) {
      if (!this.canPlaceBlockAt(worldIn, pos)) {
         worldIn.setBlockToAir(pos);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void harvestBlock(World worldIn, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack stack) {
      super.harvestBlock(worldIn, player, pos, state, te, stack);
      worldIn.setBlockToAir(pos);
   }

   @Override
   public int quantityDropped(Random random) {
      return 1;
   }

   @Override
   public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      if (worldIn.getLightFor(EnumSkyBlock.BLOCK, pos) > 11) {
         worldIn.setBlockToAir(pos);
      }
   }

   @SideOnly(Side.CLIENT)
   @Override
   public boolean shouldSideBeRendered(IBlockState state, IBlockAccess worldIn, BlockPos pos, EnumFacing side) {
      return side == EnumFacing.UP ? true : super.shouldSideBeRendered(state, worldIn, pos, side);
   }
}
