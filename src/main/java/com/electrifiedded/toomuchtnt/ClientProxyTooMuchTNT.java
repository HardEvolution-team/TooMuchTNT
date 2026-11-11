package com.electrifiedded.toomuchtnt;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ClientProxyTooMuchTNT extends CommonProxyTooMuchTNT {
   @Override
   public void PreInit() {
   }

   @Override
   public void Init() {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
      this.Render(EntityTNTx5Primed.class, new RenderTNTx5Primed(renderManager));
      this.Render(EntityTNTx20Primed.class, new RenderTNTx20Primed(renderManager));
      this.Render(EntityTNTx100Primed.class, new RenderTNTx100Primed(renderManager));
      this.Render(EntityTNTx500Primed.class, new RenderTNTx500Primed(renderManager));
      this.Render(EntityMeteorTNTPrimed2.class, new RenderMeteorTNTPrimed(renderManager));
      this.Render(EntityFlatTNTPrimed.class, new RenderFlatTNTPrimed(renderManager));
      this.Render(EntityMiningFlatTNTPrimed.class, new RenderMiningFlatTNTPrimed(renderManager));
      this.Render(EntityCompactTNTPrimed.class, new RenderCompactTNTPrimed(renderManager));
      this.Render(EntityHouseTNTPrimed.class, new RenderHouseTNTPrimed(renderManager));
      this.Render(EntityWoodHouseTNTPrimed.class, new RenderWoodHouseTNTPrimed(renderManager));
      this.Render(EntityBrickHouseTNTPrimed.class, new RenderBrickHouseTNTPrimed(renderManager));
      this.Render(EntityFireTNTPrimed.class, new RenderFireTNTPrimed(renderManager));
      this.Render(EntitySnowTNTPrimed.class, new RenderSnowTNTPrimed(renderManager));
      this.Render(EntityOceanTNTPrimed.class, new RenderOceanTNTPrimed(renderManager));
      this.Render(EntityHellFireTNTPrimed.class, new RenderHellFireTNTPrimed(renderManager));
      this.Render(EntityVaporizeTNTPrimed.class, new RenderVaporizeTNTPrimed(renderManager));
      this.Render(EntityEnderTNTPrimed.class, new RenderEnderTNTPrimed(renderManager));
      this.Render(EntityNuclearTNTPrimed.class, new RenderNuclearTNTPrimed(renderManager));
      this.Render(EntityDiggingTNTPrimed.class, new RenderDiggingTNTPrimed(renderManager));
      this.Render(EntityDrillingTNTPrimed.class, new RenderDrillingTNTPrimed(renderManager));
      this.Render(EntityGhostTNTPrimed.class, new RenderGhostTNTPrimed(renderManager));
      this.Render(EntityMultiplyTNTPrimed.class, new RenderMultiplyTNTPrimed(renderManager));
      this.Render(EntityCubicTNTPrimed.class, new RenderCubicTNTPrimed(renderManager));
      this.Render(EntityEruptingTNTPrimed.class, new RenderEruptingTNTPrimed(renderManager));
      this.Render(EntityChemicalTNTPrimed.class, new RenderChemicalTNTPrimed(renderManager));
      this.Render(EntityChemicalMeltPrimed.class, new RenderChemicalMeltPrimed(renderManager));
      this.Render(EntityFloatingTNTPrimed.class, new RenderFloatingTNTPrimed(renderManager));
      this.Render(EntityIceTNTPrimed.class, new RenderIceTNTPrimed(renderManager));
      this.Render(EntityTimerTNTPrimed.class, new RenderTimerTNTPrimed(renderManager));
      this.Render(EntityReactionTNTPrimed.class, new RenderReactionTNTPrimed(renderManager));
      this.Render(EntityAnimalTNTPrimed.class, new RenderAnimalTNTPrimed(renderManager));
      this.Render(EntitySandFireworkPrimed.class, new RenderSandFireworkPrimed(renderManager));
      this.Render(EntitySandFireworkPrimed2.class, new RenderSandFireworkPrimed2(renderManager));
      this.Render(EntityFloatingIslandTNTPrimed.class, new RenderFloatingIslandTNTPrimed(renderManager));
      this.Render(EntityTNTFireworkPrimed.class, new RenderTNTFireworkPrimed(renderManager));
      this.Render(EntityTNTFireworkPrimed2.class, new RenderTNTFireworkPrimed2(renderManager));
      this.Render(EntityGravityTNTPrimed.class, new RenderGravityTNTPrimed(renderManager));
      this.Render(EntityMeteorShowerTNTPrimed2.class, new RenderMeteorShowerTNTPrimed(renderManager));
      this.Render(EntitySpiralTNTPrimed.class, new RenderSpiralTNTPrimed(renderManager));
      this.Render(EntityGroveTNTPrimed.class, new RenderGroveTNTPrimed(renderManager));
      this.Render(EntityInvertedTNTPrimed.class, new RenderInvertedTNTPrimed(renderManager));
      this.Render(EntitySphereTNTPrimed.class, new RenderSphereTNTPrimed(renderManager));
      this.Render(EntityArrowTNTPrimed.class, new RenderArrowTNTPrimed(renderManager));
      this.Render(EntityLightningTNTPrimed.class, new RenderLightningTNTPrimed(renderManager));
      this.Render(EntityCustomTNTPrimed.class, new RenderCustomTNTPrimed(renderManager));
      this.Render(EntityPickleHamPrimed.class, new RenderPickleHamPrimed(renderManager));
      this.Render(EntityPickleHam2Primed.class, new RenderPickleHam2Primed(renderManager));
      this.Render(EntityPickleHam3Primed.class, new RenderPickleHam3Primed(renderManager));
      this.Render(EntityMeteorDynamitePrimed.class, new RenderMeteorDynamitePrimed(renderManager));
      this.Render(EntityMountainTopRemovalPrimed.class, new RenderMountainTopRemovalPrimed(renderManager));
      this.Render(EntityMankindsMarkPrimed.class, new RenderMankindsMarkPrimed(renderManager));
      this.Render(EntityPoseidonsWavePrimed.class, new RenderPoseidonsWavePrimed(renderManager));
      this.Render(EntityHellsGatePrimed.class, new RenderHellsGatePrimed(renderManager));
      this.Render(EntityDustBowlPrimed.class, new RenderDustBowlPrimed(renderManager));
      this.Render(EntityHexahedronPrimed.class, new RenderHexahedronPrimed(renderManager));
      this.Render(EntityPompeiiPrimed.class, new RenderPompeiiPrimed(renderManager));
      this.Render(EntityPompeiiRockPrimed.class, new RenderPompeiiRockPrimed(renderManager));
      this.Render(EntityHeavensGatePrimed.class, new RenderHeavensGatePrimed(renderManager));
      this.Render(EntityTheRevolutionPrimed.class, new RenderTheRevolutionPrimed(renderManager));
      this.Render(EntityTheRevolutionPrimed2.class, new RenderTheRevolutionPrimed2(renderManager));
      this.Render(EntityGlobalDisasterPrimed.class, new RenderGlobalDisasterPrimed(renderManager));
      this.Render(EntityChicxulubPrimed.class, new RenderChicxulubPrimed(renderManager));
      this.Render(EntityAstroidPrimed.class, new RenderAstroidPrimed(renderManager));
      this.Render(EntityAstroid2Primed.class, new RenderAstroid2Primed(renderManager));
      this.Render(EntityDynamite.class, new RenderDynamite(renderManager, renderItem));
      this.Render(EntityDynamitex5.class, new RenderDynamitex5(renderManager, renderItem));
      this.Render(EntityDynamitex20.class, new RenderDynamitex20(renderManager, renderItem));
      this.Render(EntityDynamitex100.class, new RenderDynamitex100(renderManager, renderItem));
      this.Render(EntityDynamitex500.class, new RenderDynamitex500(renderManager, renderItem));
      this.Render(EntityMeteorDynamite.class, new RenderMeteorDynamite(renderManager, renderItem));
      this.Render(EntityFlatDynamite.class, new RenderFlatDynamite(renderManager, renderItem));
      this.Render(EntityMiningFlatDynamite.class, new RenderMiningFlatDynamite(renderManager, renderItem));
      this.Render(EntityCompactDynamite.class, new RenderCompactDynamite(renderManager, renderItem));
      this.Render(EntityFireDynamite.class, new RenderFireDynamite(renderManager, renderItem));
      this.Render(EntitySnowDynamite.class, new RenderSnowDynamite(renderManager, renderItem));
      this.Render(EntityOceanDynamite.class, new RenderOceanDynamite(renderManager, renderItem));
      this.Render(EntityHellFireDynamite.class, new RenderHellFireDynamite(renderManager, renderItem));
      this.Render(EntityVaporizeDynamite.class, new RenderVaporizeDynamite(renderManager, renderItem));
      this.Render(EntityEnderDynamite.class, new RenderEnderDynamite(renderManager, renderItem));
      this.Render(EntityNuclearDynamite.class, new RenderNuclearDynamite(renderManager, renderItem));
      this.Render(EntityDiggingDynamite.class, new RenderDiggingDynamite(renderManager, renderItem));
      this.Render(EntityGhostDynamite.class, new RenderGhostDynamite(renderManager, renderItem));
      this.Render(EntityCubicDynamite.class, new RenderCubicDynamite(renderManager, renderItem));
      this.Render(EntityEruptingDynamite.class, new RenderEruptingDynamite(renderManager, renderItem));
      this.Render(EntityChemicalDynamite.class, new RenderChemicalDynamite(renderManager, renderItem));
      this.Render(EntityFloatingDynamite.class, new RenderFloatingDynamite(renderManager, renderItem));
      this.Render(EntityIceDynamite.class, new RenderIceDynamite(renderManager, renderItem));
      this.Render(EntityTimerDynamite.class, new RenderTimerDynamite(renderManager, renderItem));
      this.Render(EntityReactionDynamite.class, new RenderReactionDynamite(renderManager, renderItem));
      this.Render(EntityAnimalDynamite.class, new RenderAnimalDynamite(renderManager, renderItem));
      this.Render(EntityAnimalDynamite.class, new RenderAnimalDynamite(renderManager, renderItem));
      this.Render(EntityFloatingIslandDynamite.class, new RenderFloatingIslandDynamite(renderManager, renderItem));
      this.Render(EntityDynamiteFirework.class, new RenderDynamiteFirework(renderManager, renderItem));
      this.Render(EntitySpiralDynamite.class, new RenderSpiralDynamite(renderManager, renderItem));
      this.Render(EntityGroveDynamite.class, new RenderGroveDynamite(renderManager, renderItem));
      this.Render(EntitySphereDynamite.class, new RenderSphereDynamite(renderManager, renderItem));
      this.Render(EntityArrowDynamite.class, new RenderArrowDynamite(renderManager, renderItem));
      this.Render(EntityLightningDynamite.class, new RenderLightningDynamite(renderManager, renderItem));
      this.Render(EntityUranium.class, new RenderUranium(renderManager, renderItem));
   }

   public void Render(Class<? extends Entity> par1, Render par2) {
      RenderingRegistry.registerEntityRenderingHandler(par1, par2);
   }

   @Override
   public void PostInit() {
   }
}
