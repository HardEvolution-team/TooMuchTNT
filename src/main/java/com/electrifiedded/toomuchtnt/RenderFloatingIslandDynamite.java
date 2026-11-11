package com.electrifiedded.toomuchtnt;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderFloatingIslandDynamite extends Render {
   private final RenderItem itemRenderer;

   public RenderFloatingIslandDynamite(RenderManager p_i46137_1_, RenderItem p_i46137_3_) {
      super(p_i46137_1_);
      this.itemRenderer = p_i46137_3_;
   }

   @Override
   public void doRender(Entity entity, double x, double y, double z, float entityYaw, float partialTicks) {
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)x, (float)y, (float)z);
      GlStateManager.enableRescaleNormal();
      GlStateManager.scale(0.5F, 0.5F, 0.5F);
      GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
      this.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
      this.itemRenderer.renderItem(this.getStackToRender(entity), net.minecraft.client.renderer.block.model.ItemCameraTransforms.TransformType.GROUND);
      GlStateManager.disableRescaleNormal();
      GlStateManager.popMatrix();
      super.doRender(entity, x, y, z, entityYaw, partialTicks);
   }

   public ItemStack getStackToRender(Entity entityIn) {
      return new ItemStack(TooMuchTNT.FloatingIslandDynamite, 1, 0);
   }

   @Override
   protected ResourceLocation getEntityTexture(Entity entity) {
      return TextureMap.LOCATION_BLOCKS_TEXTURE;
   }
}
