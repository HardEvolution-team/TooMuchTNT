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
public class RenderTimerTNTPrimed extends Render {
   public RenderTimerTNTPrimed(RenderManager renderManager) {
      super(renderManager);
      this.shadowSize = 0.5F;
   }

   public void doRender(EntityTimerTNTPrimed entity, double x, double y, double z, float entityYaw, float partialTicks) {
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
      if (entity.fuse >= 350
         || entity.fuse < 340 && entity.fuse >= 330
         || entity.fuse < 320 && entity.fuse >= 310
         || entity.fuse < 300 && entity.fuse >= 290
         || entity.fuse < 280 && entity.fuse >= 270
         || entity.fuse < 260 && entity.fuse >= 250
         || entity.fuse < 240 && entity.fuse >= 230
         || entity.fuse < 220 && entity.fuse >= 210
         || entity.fuse < 200 && entity.fuse >= 190
         || entity.fuse < 180 && entity.fuse >= 170
         || entity.fuse < 160 && entity.fuse >= 150
         || entity.fuse < 140 && entity.fuse >= 130
         || entity.fuse < 120 && entity.fuse >= 110
         || entity.fuse < 100 && entity.fuse >= 90
         || entity.fuse < 80 && entity.fuse >= 70
         || entity.fuse < 60 && entity.fuse >= 50
         || entity.fuse < 40 && entity.fuse >= 30
         || entity.fuse < 20 && entity.fuse >= 10) {
         blockrendererdispatcher.renderBlockBrightness(TooMuchTNT.TimerTNT.getDefaultState(), entity.getBrightness());
      }

      if (entity.fuse < 350 && entity.fuse >= 340
         || entity.fuse < 330 && entity.fuse >= 320
         || entity.fuse < 310 && entity.fuse >= 300
         || entity.fuse < 290 && entity.fuse >= 280
         || entity.fuse < 270 && entity.fuse >= 260
         || entity.fuse < 250 && entity.fuse >= 240
         || entity.fuse < 230 && entity.fuse >= 220
         || entity.fuse < 210 && entity.fuse >= 200
         || entity.fuse < 190 && entity.fuse >= 180) {
         blockrendererdispatcher.renderBlockBrightness(TooMuchTNT.TNTx20.getDefaultState(), entity.getBrightness());
      }

      if (entity.fuse < 170 && entity.fuse >= 160
         || entity.fuse < 150 && entity.fuse >= 140
         || entity.fuse < 130 && entity.fuse >= 120
         || entity.fuse < 110 && entity.fuse >= 100
         || entity.fuse < 90 && entity.fuse >= 80
         || entity.fuse < 70 && entity.fuse >= 60) {
         blockrendererdispatcher.renderBlockBrightness(TooMuchTNT.MultiplyTNT.getDefaultState(), entity.getBrightness());
      }

      if (entity.fuse < 50 && entity.fuse >= 40 || entity.fuse < 30 && entity.fuse >= 20 || entity.fuse < 10 && entity.fuse >= 0) {
         blockrendererdispatcher.renderBlockBrightness(Blocks.TNT.getDefaultState(), entity.getBrightness());
      }

      GlStateManager.translate(0.0F, 0.0F, 1.0F);
      GlStateManager.popMatrix();
      super.doRender(entity, x, y, z, entityYaw, partialTicks);
   }

   protected ResourceLocation func_180563_a(EntityTimerTNTPrimed p_180563_1_) {
      return TextureMap.LOCATION_BLOCKS_TEXTURE;
   }

   @Override
   protected ResourceLocation getEntityTexture(Entity entity) {
      return this.func_180563_a((EntityTimerTNTPrimed)entity);
   }

   @Override
   public void doRender(Entity entity, double x, double y, double z, float entityYaw, float partialTicks) {
      this.doRender((EntityTimerTNTPrimed)entity, x, y, z, entityYaw, partialTicks);
   }
}
