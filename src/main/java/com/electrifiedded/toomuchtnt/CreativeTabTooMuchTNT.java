package com.electrifiedded.toomuchtnt;
import net.minecraft.item.ItemStack;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class CreativeTabTooMuchTNT extends CreativeTabs {
   CreativeTabTooMuchTNT(int par1, String par2Str) {
      super(par1, par2Str);
   }

   @SideOnly(Side.CLIENT)
   @Override
   public ItemStack createIcon() {
      return new ItemStack(TooMuchTNT.TNTx5);
   }
}
