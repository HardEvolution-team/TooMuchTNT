package com.electrifiedded.toomuchtnt;

import net.minecraft.util.EnumHand;
import net.minecraft.block.SoundType;
import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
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

public class BlockCustomTNT extends Block {
   @Override
   public BlockCustomTNT setHardness(float hardness) {
      super.setHardness(hardness);
      return this;
   }

   @Override
   public Block setSoundType(SoundType sound) {
      return super.setSoundType(sound);
   }

   public static final PropertyBool EXPLODE = PropertyBool.create("explode");
   private final String name = "CustomTNT";

   public BlockCustomTNT(int par1) {
      super(Material.TNT);
      this.setCreativeTab(TooMuchTNT.tabTooMuchTNT);
      LegacyGameRegistry.registerBlock(this, "CustomTNT");
      LegacyGameRegistry.registerItemModel(Item.getItemFromBlock(this), 0, "toomuchtnt:customtnt", "inventory");
   }

      @Override
      public void onBlockAdded(World worldIn, BlockPos pos, IBlockState state) {
      super.onBlockAdded(worldIn, pos, state);
      if (worldIn.isBlockPowered(pos)) {
         this.onPlayerDestroy(worldIn, pos, state.withProperty(EXPLODE, true));
         worldIn.setBlockToAir(pos);
      }
   }

   public void neighborChanged(IBlockState state, World worldIn, BlockPos pos, Block neighborBlock, BlockPos fromPos) {
      if (worldIn.isBlockPowered(pos)) {
         this.onPlayerDestroy(worldIn, pos, state.withProperty(EXPLODE, true));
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
         EntityCustomTNTPrimed entitytntprimed = new EntityCustomTNTPrimed(
            worldIn,
            pos.getX() + 0.5F + TooMuchTNT.CustomTNTspawnXcoordinate,
            pos.getY() + 0.5F + TooMuchTNT.CustomTNTspawnYcoordinate,
            pos.getZ() + 0.5F + TooMuchTNT.CustomTNTspawnZcoordinate,
            explosionIn.getExplosivePlacedBy()
         );
         entitytntprimed.fuse = worldIn.rand.nextInt(entitytntprimed.fuse / TooMuchTNT.DefaultReactTime)
            + entitytntprimed.fuse / TooMuchTNT.DefaultReactBenchmark;
         worldIn.spawnEntity(entitytntprimed);
      }
   }

   @Override
   public void onPlayerDestroy(World worldIn, BlockPos pos, IBlockState state) {
      this.explode(worldIn, pos, state, (EntityLivingBase)null);
   }

   public void explode(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase igniter) {
      if (!worldIn.isRemote && (Boolean)state.getValue(EXPLODE)) {
         EntityCustomTNTPrimed entitytntprimed = new EntityCustomTNTPrimed(
            worldIn,
            pos.getX() + 0.5F + TooMuchTNT.CustomTNTspawnXcoordinate,
            pos.getY() + 0.5F + TooMuchTNT.CustomTNTspawnYcoordinate,
            pos.getZ() + 0.5F + TooMuchTNT.CustomTNTspawnZcoordinate,
            igniter
         );
         worldIn.spawnEntity(entitytntprimed);
         LegacySounds.playSoundAtEntity(worldIn, entitytntprimed, "game.tnt.primed", 1.0F, 1.0F);
      }
   }

   @Override
   public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
      if (playerIn.getHeldItemMainhand() != null) {
         Item item = playerIn.getHeldItemMainhand().getItem();
         if (item == Items.FLINT_AND_STEEL || item == Items.FIRE_CHARGE) {
            this.explode(worldIn, pos, state.withProperty(EXPLODE, true), playerIn);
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
            this.explode(
               worldIn,
               pos,
               worldIn.getBlockState(pos).withProperty(EXPLODE, true),
               entityarrow.shootingEntity instanceof EntityLivingBase ? (EntityLivingBase)entityarrow.shootingEntity : null
            );
            worldIn.setBlockToAir(pos);
         }
      }
   }

   @Override
   public boolean canDropFromExplosion(Explosion explosionIn) {
      return false;
   }

   @Override
   public IBlockState getStateFromMeta(int meta) {
      return this.getDefaultState().withProperty(EXPLODE, (meta & 1) > 0);
   }

   @Override
   public int getMetaFromState(IBlockState state) {
      return state.getValue(EXPLODE) ? 1 : 0;
   }

   @Override
   protected BlockStateContainer createBlockState() {
      return new BlockStateContainer(this, new IProperty[]{EXPLODE});
   }
}
