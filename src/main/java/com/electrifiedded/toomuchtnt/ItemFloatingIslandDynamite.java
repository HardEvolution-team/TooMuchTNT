package com.electrifiedded.toomuchtnt;

import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ItemFloatingIslandDynamite extends Item {
   private final String name = "FloatingIslandDynamite";

   public ItemFloatingIslandDynamite(int par1) {
      this.maxStackSize = 64;
      this.setCreativeTab(TooMuchTNT.tabDynamite);
      LegacyGameRegistry.registerItem(this, "FloatingIslandDynamite");
      LegacyGameRegistry.registerItemModel(this, 0, "toomuchtnt:floatingislanddynamite", "inventory");
   }

   @Override
   public ActionResult<ItemStack> onItemRightClick(World par2World, EntityPlayer par3EntityPlayer, EnumHand hand) {
      ItemStack par1ItemStack = par3EntityPlayer.getHeldItem(hand);
      if (!par3EntityPlayer.capabilities.isCreativeMode) {
         par1ItemStack.shrink(1);
      }

      LegacySounds.playSoundAtEntity(par2World, par3EntityPlayer, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
      if (!par2World.isRemote) {
         par2World.spawnEntity(new EntityFloatingIslandDynamite(par2World, par3EntityPlayer));
      }

      return new ActionResult<>(EnumActionResult.SUCCESS, par1ItemStack);
   }
}
