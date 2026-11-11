package com.electrifiedded.toomuchtnt;

import net.minecraft.block.SoundType;
import net.minecraft.block.Block;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import java.util.Random;
import net.minecraft.block.BlockNetherrack;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class BlockMeteorite extends BlockNetherrack {
   @Override
   public BlockMeteorite setHardness(float hardness) {
      super.setHardness(hardness);
      return this;
   }

   @Override
   public BlockMeteorite setResistance(float r) {
      super.setResistance(r);
      return this;
   }

   @Override
   public Block setSoundType(SoundType sound) {
      return super.setSoundType(sound);
   }

   private final String name = "Meteorite";

   public BlockMeteorite(int par1) {
      this.setCreativeTab(TooMuchTNT.tabTooMuchTNT);
      LegacyGameRegistry.registerBlock(this, "Meteorite");
      LegacyGameRegistry.registerItemModel(Item.getItemFromBlock(this), 0, "toomuchtnt:meteorite", "inventory");
   }

   @Override
   public Item getItemDropped(IBlockState state, Random rand, int fortune) {
      return Items.GUNPOWDER;
   }

   @Override
   public int quantityDropped(Random var1) {
      return 1;
   }

   @Override
   public void onEntityCollision(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
      entityIn.attackEntityFrom(DamageSource.CACTUS, 1.0F);
      entityIn.setFire(5);
   }

   public MapColor getMapColor(int meta) {
      return MapColor.NETHERRACK;
   }
}
