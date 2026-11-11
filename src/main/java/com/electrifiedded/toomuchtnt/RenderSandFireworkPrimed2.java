package com.electrifiedded.toomuchtnt;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderSandFireworkPrimed2 extends Render {
   public RenderSandFireworkPrimed2(RenderManager renderManager) {
      super(renderManager);
      this.shadowSize = 0.5F;
   }

   public void doRender(EntitySandFireworkPrimed2 entity, double x, double y, double z, float entityYaw, float partialTicks) {
      BlockRendererDispatcher blockrendererdispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)x, (float)y + 0.5F, (float)z);
      if (entity.fuse - partialTicks + 1.0F < 10.0F) {
         float f2 = 1.0F - (entity.fuse - partialTicks + 1.0F) / 10.0F;
         f2 = MathHelper.clamp(f2, 0.0F, 1.0F);
         f2 *= f2;
         f2 *= f2;
         float f3 = 1.0F + f2 * 0.3F;
         GlStateManager.scale(f3, f3, f3);
      }

      float f2 = (1.0F - (entity.fuse - partialTicks + 1.0F) / 100.0F) * 0.8F;
      this.bindEntityTexture(entity);
      GlStateManager.translate(-0.5F, -0.5F, 0.5F);
      blockrendererdispatcher.renderBlockBrightness(Blocks.SAND.getDefaultState(), entity.getBrightness());
      GlStateManager.translate(0.0F, 0.0F, 1.0F);
      if (entity.fuse == 0) {
         blockrendererdispatcher.renderBlockBrightness(Blocks.SAND.getDefaultState(), 1.0F);
      }

      GlStateManager.popMatrix();
      super.doRender(entity, x, y, z, entityYaw, partialTicks);
   }

   protected ResourceLocation func_180563_a(EntitySandFireworkPrimed2 p_180563_1_) {
      return TextureMap.LOCATION_BLOCKS_TEXTURE;
   }

   @Override
   protected ResourceLocation getEntityTexture(Entity entity) {
      return this.func_180563_a((EntitySandFireworkPrimed2)entity);
   }

   @Override
   public void doRender(Entity entity, double x, double y, double z, float entityYaw, float partialTicks) {
      this.doRender((EntitySandFireworkPrimed2)entity, x, y, z, entityYaw, partialTicks);
   }
}
