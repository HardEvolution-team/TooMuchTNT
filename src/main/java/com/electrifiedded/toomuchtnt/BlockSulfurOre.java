package com.electrifiedded.toomuchtnt;

import net.minecraft.block.SoundType;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockSulfurOre extends Block {
   @Override
   public BlockSulfurOre setHardness(float hardness) {
      super.setHardness(hardness);
      return this;
   }

   @Override
   public BlockSulfurOre setResistance(float r) {
      super.setResistance(r);
      return this;
   }

   @Override
   public Block setSoundType(SoundType sound) {
      return super.setSoundType(sound);
   }

   private final String name = "SulfurOre";

   public BlockSulfurOre(int par1) {
      super(Material.ROCK);
      LegacyGameRegistry.registerBlock(this, "SulfurOre");
      LegacyGameRegistry.registerItemModel(Item.getItemFromBlock(this), 0, "toomuchtnt:sulfurore", "inventory");
      this.setCreativeTab(TooMuchTNT.tabTooMuchTNT);
   }

   @SideOnly(Side.CLIENT)
   @Override
   public Item getItemDropped(IBlockState state, Random rand, int fortune) {
      return Items.GUNPOWDER;
   }

   @Override
   public int quantityDropped(Random var1) {
      return 5;
   }
}
