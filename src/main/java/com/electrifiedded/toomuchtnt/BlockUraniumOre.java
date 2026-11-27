package com.electrifiedded.toomuchtnt;
import net.minecraft.item.ItemStack;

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
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockUraniumOre extends Block {
   @Override
   public BlockUraniumOre setHardness(float hardness) {
      super.setHardness(hardness);
      return this;
   }

   @Override
   public BlockUraniumOre setResistance(float r) {
      super.setResistance(r);
      return this;
   }

   @Override
   public Block setSoundType(SoundType sound) {
      return super.setSoundType(sound);
   }

   private ThreadLocal<EntityPlayer> harvesters = new ThreadLocal<>();
   private final String name = "UraniumOre";

   public BlockUraniumOre(int par1) {
      super(Material.ROCK);
      this.setCreativeTab(TooMuchTNT.tabTooMuchTNT);
      LegacyGameRegistry.registerBlock(this, "UraniumOre");
      LegacyGameRegistry.registerItemModel(Item.getItemFromBlock(this), 0, "toomuchtnt:uraniumore", "inventory");
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void onExplosionDestroy(World worldIn, BlockPos pos, Explosion explosionIn) {
      if (!worldIn.isRemote) {
         EntityUraniumPrimed entitytntprimed = new EntityUraniumPrimed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, explosionIn.getExplosivePlacedBy(), 2.0F
         );
         entitytntprimed.fuse += 2;
         worldIn.spawnEntity(entitytntprimed);
      }
   }

   public void explode(World worldIn, BlockPos pos, EntityLivingBase igniter) {
      if (!worldIn.isRemote) {
         EntityUranium2Primed entitytntprimed = new EntityUranium2Primed(
            worldIn, pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, igniter
         );
         worldIn.spawnEntity(entitytntprimed);
         LegacySounds.playSoundAtEntity(worldIn, entitytntprimed, "random.break", 1.0F, 1.0F);
      }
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

   @Override
   public Item getItemDropped(IBlockState state, Random rand, int fortune) {
      return TooMuchTNT.Uranium;
   }

   @Override
   public int quantityDropped(Random var1) {
      return 1;
   }

   @Override
   public void harvestBlock(World worldIn, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack stack) {
      Random ran = new com.electrifiedded.archaiclib.util.FastRandom();
      int explodeChance = ran.nextInt(2);
      if (explodeChance == 0) {
         int i = pos.getX();
         int j = pos.getY();
         int k = pos.getZ();
         EntityUraniumPrimed entitytntprimed = new EntityUraniumPrimed(worldIn, i + 0.5F, j + 0.5F, k + 0.5F, player, TooMuchTNT.Uraniumsize);
         worldIn.spawnEntity(entitytntprimed);
         LegacySounds.playSoundAtEntity(worldIn, entitytntprimed, "random.break", 1.0F, 1.0F);
      } else {
         this.harvesters.set(player);
         int i1 = EnchantmentHelper.getEnchantmentLevel(net.minecraft.init.Enchantments.FORTUNE, player.getHeldItemMainhand());
         this.dropBlockAsItem(worldIn, pos, state, i1);
         this.harvesters.set(null);
      }
   }
}
