package com.electrifiedded.toomuchtnt;

import com.electrifiedded.archaiclib.legacy.registry.LegacyRecipes;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;

import net.minecraft.block.SoundType;
import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod(modid = Reference.MOD_ID, name = Reference.MOD_NAME, version = Reference.VERSION, dependencies = "required-after:archaiclib@[1.46.0,)")
public class TooMuchTNT {
   @SidedProxy(clientSide = "com.electrifiedded.toomuchtnt.ClientProxyTooMuchTNT", serverSide = "com.electrifiedded.toomuchtnt.CommonProxyTooMuchTNT")
   public static CommonProxyTooMuchTNT proxy;
   public static CreativeTabs tabTooMuchTNT = new CreativeTabTooMuchTNT(CreativeTabs.getNextID(), "TooMuchTNT");
   public static CreativeTabs tabDynamite = new CreativeTabDynamite(CreativeTabs.getNextID(), "Dynamite");
   public static CreativeTabs tabTheTNTGods = new CreativeTabTheTNTGods(CreativeTabs.getNextID(), "TheTNTGods");
   public static Block TNTx5;
   public static Block TNTx20;
   public static Block TNTx100;
   public static Block TNTx500;
   public static Block MeteorTNT;
   public static Block FlatTNT;
   public static Block MiningFlatTNT;
   public static Block CompactTNT;
   public static Block HouseTNT;
   public static Block WoodHouseTNT;
   public static Block BrickHouseTNT;
   public static Block FireTNT;
   public static Block SnowTNT;
   public static Block OceanTNT;
   public static Block HellFireTNT;
   public static Block VaporizeTNT;
   public static Block EnderTNT;
   public static Block NuclearTNT;
   public static Block DiggingTNT;
   public static Block DrillingTNT;
   public static Block GhostTNT;
   public static Block MultiplyTNT;
   public static Block CubicTNT;
   public static Block EruptingTNT;
   public static Block ChemicalTNT;
   public static Block FloatingTNT;
   public static Block IceTNT;
   public static Block TimerTNT;
   public static Block ReactionTNT;
   public static Block AnimalTNT;
   public static Block SandFirework;
   public static Block FloatingIslandTNT;
   public static Block TNTFirework;
   public static Block GravityTNT;
   public static Block MeteorShowerTNT;
   public static Block SpiralTNT;
   public static Block GroveTNT;
   public static Block InvertedTNT;
   public static Block SphereTNT;
   public static Block ArrowTNT;
   public static Block LightningTNT;
   public static Block CustomTNT;
   public static Block EasterEgg;
   public static Block MountainTopRemoval;
   public static Block MankindsMark;
   public static Block PoseidonsWave;
   public static Block HellsGate;
   public static Block DustBowl;
   public static Block Hexahedron;
   public static Block Pompeii;
   public static Block HeavensGate;
   public static Block TheRevolution;
   public static Block GlobalDisaster;
   public static Block Chicxulub;
   public static Block NuclearWaste;
   public static Block SulfurOre;
   public static Block UraniumOre;
   public static Block Meteorite;
   public static Item Dynamite;
   public static Item Dynamitex5;
   public static Item Dynamitex20;
   public static Item Dynamitex100;
   public static Item Dynamitex500;
   public static Item MeteorDynamite;
   public static Item FlatDynamite;
   public static Item MiningFlatDynamite;
   public static Item CompactDynamite;
   public static Item FireDynamite;
   public static Item SnowDynamite;
   public static Item OceanDynamite;
   public static Item HellFireDynamite;
   public static Item VaporizeDynamite;
   public static Item EnderDynamite;
   public static Item NuclearDynamite;
   public static Item DiggingDynamite;
   public static Item GhostDynamite;
   public static Item CubicDynamite;
   public static Item EruptingDynamite;
   public static Item ChemicalDynamite;
   public static Item FloatingDynamite;
   public static Item IceDynamite;
   public static Item TimerDynamite;
   public static Item ReactionDynamite;
   public static Item AnimalDynamite;
   public static Item FloatingIslandDynamite;
   public static Item DynamiteFirework;
   public static Item SpiralDynamite;
   public static Item GroveDynamite;
   public static Item SphereDynamite;
   public static Item ArrowDynamite;
   public static Item LightningDynamite;
   public static Item Uranium;
   public static int IDB;
   public static int TNTx5ID;
   public static int TNTx20ID;
   public static int TNTx100ID;
   public static int TNTx500ID;
   public static int MeteorTNTID;
   public static int FlatTNTID;
   public static int MiningFlatTNTID;
   public static int CompactTNTID;
   public static int HouseTNTID;
   public static int WoodHouseTNTID;
   public static int BrickHouseTNTID;
   public static int FireTNTID;
   public static int SnowTNTID;
   public static int OceanTNTID;
   public static int HellFireTNTID;
   public static int VaporizeTNTID;
   public static int EnderTNTID;
   public static int NuclearTNTID;
   public static int DiggingTNTID;
   public static int DrillingTNTID;
   public static int GhostTNTID;
   public static int MultiplyTNTID;
   public static int CubicTNTID;
   public static int EruptingTNTID;
   public static int ChemicalTNTID;
   public static int FloatingTNTID;
   public static int IceTNTID;
   public static int TimerTNTID;
   public static int ReactionTNTID;
   public static int AnimalTNTID;
   public static int SandFireworkID;
   public static int FloatingIslandTNTID;
   public static int TNTFireworkID;
   public static int GravityTNTID;
   public static int MeteorShowerTNTID;
   public static int SpiralTNTID;
   public static int GroveTNTID;
   public static int InvertedTNTID;
   public static int SphereTNTID;
   public static int ArrowTNTID;
   public static int LightningTNTID;
   public static int CustomTNTID;
   public static int EasterEggID;
   public static int MountainTopRemovalID;
   public static int MankindsMarkID;
   public static int PoseidonsWaveID;
   public static int HellsGateID;
   public static int DustBowlID;
   public static int HexahedronID;
   public static int PompeiiID;
   public static int HeavensGateID;
   public static int TheRevolutionID;
   public static int GlobalDisasterID;
   public static int ChicxulubID;
   public static int NuclearWasteID;
   public static int SulfurOreID;
   public static int UraniumOreID;
   public static int MeteoriteID;
   public static int IDI;
   public static int DynamiteID;
   public static int Dynamitex5ID;
   public static int Dynamitex20ID;
   public static int Dynamitex100ID;
   public static int Dynamitex500ID;
   public static int MeteorDynamiteID;
   public static int FlatDynamiteID;
   public static int MiningFlatDynamiteID;
   public static int CompactDynamiteID;
   public static int FireDynamiteID;
   public static int SnowDynamiteID;
   public static int OceanDynamiteID;
   public static int HellFireDynamiteID;
   public static int VaporizeDynamiteID;
   public static int EnderDynamiteID;
   public static int NuclearDynamiteID;
   public static int DiggingDynamiteID;
   public static int GhostDynamiteID;
   public static int CubicDynamiteID;
   public static int EruptingDynamiteID;
   public static int ChemicalDynamiteID;
   public static int FloatingDynamiteID;
   public static int IceDynamiteID;
   public static int TimerDynamiteID;
   public static int ReactionDynamiteID;
   public static int AnimalDynamiteID;
   public static int FloatingIslandDynamiteID;
   public static int DynamiteFireworkID;
   public static int SpiralDynamiteID;
   public static int GroveDynamiteID;
   public static int SphereDynamiteID;
   public static int ArrowDynamiteID;
   public static int LightningDynamiteID;
   public static int UraniumID;
   public static int IDE;
   public static int TNTx5fuse;
   public static int TNTx20fuse;
   public static int TNTx100fuse;
   public static int TNTx500fuse;
   public static int MeteorTNTfuse = 1000;
   public static int FlatTNTfuse;
   public static int MiningFlatTNTfuse;
   public static int CompactTNTfuse;
   public static int HouseTNTfuse;
   public static int WoodHouseTNTfuse;
   public static int BrickHouseTNTfuse;
   public static int FireTNTfuse;
   public static int SnowTNTfuse;
   public static int OceanTNTfuse;
   public static int HellFireTNTfuse;
   public static int VaporizeTNTfuse;
   public static int EnderTNTfuse;
   public static int NuclearTNTfuse;
   public static int DiggingTNTfuse;
   public static int DrillingTNTfuse;
   public static int GhostTNTfuse;
   public static int MultiplyTNTfuse;
   public static int CubicTNTfuse;
   public static int EruptingTNTfuse = 500;
   public static int ChemicalTNTfuse;
   public static int ChemicalMeltfuse = 100;
   public static int FloatingTNTfuse;
   public static int IceTNTfuse;
   public static int TimerTNTfuse;
   public static int ReactionTNTfuse;
   public static int AnimalTNTfuse;
   public static int SandFireworkfuse = 45;
   public static int SandFirework2fuse = 500;
   public static int FloatingIslandTNTfuse;
   public static int TNTFireworkfuse = 45;
   public static int GravityTNTfuse;
   public static int MeteorShowerTNTfuse = 2000;
   public static int SpiralTNTfuse = 500;
   public static int GroveTNTfuse;
   public static int InvertedTNTfuse;
   public static int SphereTNTfuse;
   public static int ArrowTNTfuse;
   public static int LightningTNTfuse;
   public static int EasterEggfuse = 120;
   public static int MountainTopRemovalfuse;
   public static int MankindsMarkfuse;
   public static int PoseidonsWavefuse;
   public static int HellsGatefuse;
   public static int DustBowlfuse;
   public static int Hexahedronfuse;
   public static int Pompeiifuse;
   public static int HeavensGatefuse;
   public static int GlobalDisasterfuse;
   public static int GhostDynamitefuse;
   public static int DiggingDynamitefuse = 100;
   public static int FloatingDynamitefuse;
   public static int TimerDynamitefuse;
   public static int ReactionDynamitefuse = 80;
   public static int DynamiteFireworkfuse;
   public static int LightningDynamitefuse = 80;
   public static float TNTx5size = 8.0F;
   public static float TNTx20size = 18.0F;
   public static float TNTx100size = 40.0F;
   public static float TNTx500size = 70.0F;
   public static float MeteorTNTsize = 30.0F;
   public static float FlatTNTsize = 30.0F;
   public static float MiningFlatTNTsize = 30.0F;
   public static float CompactTNTsize = 8.0F;
   public static float HouseTNTsize = 4.0F;
   public static float FireTNTsize = 7.0F;
   public static float SnowTNTsize = 7.0F;
   public static float OceanTNTsize = 20.0F;
   public static float HellFireTNTsize = 20.0F;
   public static float VaporizeTNTsize = 25.0F;
   public static float EnderTNTsize = 30.0F;
   public static float NuclearTNTsize = 10.0F;
   public static float NuclearClearsize = 30.0F;
   public static float DiggingTNTsize = 60.0F;
   public static float DrillingTNTsize = 6.0F;
   public static float GhostTNTsize = 6.0F;
   public static float MultiplyTNTsize = 4.0F;
   public static float CubicTNTsize = 0.5F;
   public static float EruptingTNTsize = 8.0F;
   public static float ChemicalTNTsize = 10.0F;
   public static float ChemicalMeltsize = 3.0F;
   public static float FloatingTNTsize = 35.0F;
   public static float IceTNTsize = 8.0F;
   public static float TimerTNTsize = 8.0F;
   public static float ReactionTNTsize = 8.0F;
   public static float AnimalTNTsize = 8.0F;
   public static float SandFireworksize = 4.0F;
   public static float FloatingIslandTNTsize = 12.0F;
   public static float TNTFireworksize = 4.0F;
   public static float GravityTNTsize = 12.0F;
   public static float MeteorShowerTNTsize = 3.0F;
   public static float SpiralTNTsize = 12.0F;
   public static float GroveTNTsize = 12.0F;
   public static float InvertedTNTsize = 30.0F;
   public static float SphereTNTsize = 10.0F;
   public static float ArrowTNTsize = 4.0F;
   public static float LightningTNTsize = 4.0F;
   public static float Uraniumsize = 8.0F;
   public static float EasterEggsize = 10.0F;
   public static float MountainTopRemovalsize = 50.0F;
   public static float PoseidonsWavesize = 40.0F;
   public static float HellsGatesize = 12.0F;
   public static float DustBowlsize = 20.0F;
   public static float Pompeiisize = 4.0F;
   public static float PompeiiLavasize = 10.0F;
   public static float PompeiiRocksize = 3.0F;
   public static float HeavensGatesize = 18.0F;
   public static float GlobalDisastersize = 40.0F;
   public static float TheRevolutionsize = 6.0F;
   public static float Chicxulubsize = 4.0F;
   public static float ChicxulubCratersize = 30.0F;
   public static float Astroidsize = 3.0F;
   public static float Dynamitesize = 2.0F;
   public static float Dynamitex5size = 4.0F;
   public static float Dynamitex20size = 8.0F;
   public static float Dynamitex100size = 18.0F;
   public static float Dynamitex500size = 40.0F;
   public static float MeteorDynamitesize = 35.0F;
   public static float FlatDynamitesize = 12.0F;
   public static float MiningFlatDynamitesize = 12.0F;
   public static float CompactDynamitesize = 3.0F;
   public static float FireDynamitesize = 3.0F;
   public static float SnowDynamitesize = 3.0F;
   public static float OceanDynamitesize = 8.0F;
   public static float HellFireDynamitesize = 8.0F;
   public static float VaporizeDynamitesize = 8.0F;
   public static float EnderDynamitesize = 8.0F;
   public static float NuclearDynamitesize = 4.0F;
   public static float GhostDynamitesize = 5.0F;
   public static float ChemicalDynamitesize = 7.0F;
   public static float FloatingDynamitesize = 20.0F;
   public static float IceDynamitesize = 4.0F;
   public static float ReactionDynamitesize = 6.0F;
   public static float AnimalDynamitesize = 4.0F;
   public static float FloatingIslandDynamitesize = 6.0F;
   public static float GroveDynamitesize = 6.0F;
   public static float SphereDynamitesize = 5.0F;
   public static float ArrowDynamitesize = 4.0F;
   public static float LightningDynamitesize = 4.0F;
   public static float UraniumThrowablesize = 2.0F;
   public static int TNTx5smoothness = 64;
   public static int TNTx20smoothness = 128;
   public static int TNTx100smoothness = 180;
   public static int TNTx500smoothness = 128;
   public static int MeteorTNTsmoothness = 128;
   public static int FlatTNTsmoothness = 128;
   public static int MiningFlatTNTsmoothness = 128;
   public static int CompactTNTsmoothness = 64;
   public static int HouseTNTsmoothness = 1;
   public static int FireTNTsmoothness = 64;
   public static int SnowTNTsmoothness = 64;
   public static int OceanTNTsmoothness = 128;
   public static int HellFireTNTsmoothness = 128;
   public static int VaporizeTNTsmoothness = 64;
   public static int EnderTNTsmoothness = 1;
   public static int NuclearTNTsmoothness = 64;
   public static int DiggingTNTsmoothness = 64;
   public static int DrillingTNTsmoothness = 128;
   public static int GhostTNTsmoothness = 64;
   public static int MultiplyTNTsmoothness = 32;
   public static int CubicTNTsmoothness = 1;
   public static int EruptingTNTsmoothness = 16;
   public static int ChemicalTNTsmoothness = 16;
   public static int ChemicalMeltsmoothness = 4;
   public static int FloatingTNTsmoothness = 48;
   public static int IceTNTsmoothness = 64;
   public static int TimerTNTsmoothness = 64;
   public static int ReactionTNTsmoothness = 48;
   public static int AnimalTNTsmoothness = 64;
   public static int SandFireworksmoothness = 16;
   public static int SandFirework2smoothness = 1;
   public static int FloatingIslandTNTsmoothness = 64;
   public static int TNTFireworksmoothness = 16;
   public static int GravityTNTsmoothness = 1;
   public static int MeteorShowerTNTsmoothness = 8;
   public static int SpiralTNTsmoothness = 32;
   public static int GroveTNTsmoothness = 128;
   public static int InvertedTNTsmoothness = 16;
   public static int SphereTNTsmoothness = 64;
   public static int ArrowTNTsmoothness = 16;
   public static int LightningTNTsmoothness = 8;
   public static int Uraniumsmoothness = 16;
   public static int EasterEggsmoothness = 64;
   public static int MountainTopRemovalsmoothness = 128;
   public static int PoseidonsWavesmoothness = 128;
   public static int HellsGatesmoothness = 85;
   public static int DustBowlsmoothness = 64;
   public static int Pompeiismoothness = 64;
   public static int PompeiiLavasmoothness = 32;
   public static int PompeiiRocksmoothness = 6;
   public static int HeavensGatesmoothness = 85;
   public static int TheRevolutionsmoothness = 16;
   public static int GlobalDisastersmoothness = 128;
   public static int Chicxulubsmoothness = 16;
   public static int ChicxulubCratersmoothness = 128;
   public static int Astroidsmoothness = 6;
   public static int MeteorDynamitesmoothness = 64;
   public static int FireDynamitesmoothness = 16;
   public static int SnowDynamitesmoothness = 16;
   public static int NuclearDynamitesmoothness = 64;
   public static int ChemicalDynamitesmoothness = 8;
   public static int DefaultReactTime = 4;
   public static int DefaultReactBenchmark = 8;
   public static int SlowReactTime = 4;
   public static int SlowReactBenchmark = 4;
   public static int SlowerReactTime = 2;
   public static int SlowerReactBenchmark = 2;
   public static int FullReactTime = 1;
   public static int FullReactBenchmark = 1;
   public static double TNTx5damage;
   public static double TNTx20damage;
   public static double TNTx100damage;
   public static double TNTx500damage;
   public static double CompactTNTdamage;
   public static double NuclearTNTdamage;
   public static double EruptingTNTdamage;
   public static double ChemicalTNTdamage;
   public static double ReactionTNTdamage;
   public static double MeteorShowerTNTdamage;
   public static double SpiralTNTdamage;
   public static double Chicxulubdamage;
   public static double Uraniumdamage = 0.4;
   public static double Uraniumdamage2 = 4.0;
   public static boolean Fire = true;
   public static boolean DropsBlocks;
   public static boolean MeteorTNThasLava;
   public static boolean MeteorTNThasObsidian;
   public static boolean EruptionTNTcollides = false;
   public static double EruptingTNTjumpHeight;
   public static boolean EasterEggTNTinGame;
   public static boolean EruptingTNTleavesFire;
   public static int FloatingTNTfloat = 4;
   public static int FloatingIslandHeight;
   public static int SpiralTNTfloat = 3;
   public static boolean christmas;
   public static int CustomTNTfuseLength;
   public static int CustomTNTsize;
   public static int CustomTNTexplosionSmoothness;
   public static boolean CustomTNTdoesDamageToPlayer;
   public static double CustomTNTifDamageToPlayer_damageAmount;
   public static double CustomTNTPlayerKnockBack;
   public static boolean CustomTNTexplodesOnImpactToGround;
   public static boolean CustomTNTfallsThroughBlocks;
   public static int CustomTNTactsLikeFlatTNT_changeToZero;
   public static boolean CustomTNTallBlocksHaveWeakResistance;
   public static boolean CustomTNTplacesBlocksAfterExplosion;
   public static int CustomTNTtypeOfBlockPlaced;
   public static int CustomTNThowCommonIsBlock;
   public static int CustomTNThowHighWillBlocksPlacedByExplosionBeStacked;
   public static boolean CustomTNTleavesDestroyedBlocks;
   public static double CustomTNTifLeavesDestroyedBlocks_RatioOfBlocksDestroyedGetsDropped;
   public static double CustomTNTexplosionWidth;
   public static double CustomTNTexplosionHeight;
   public static double CustomTNTexplosionLength;
   public static int CustomTNTspawnXcoordinate;
   public static int CustomTNTspawnYcoordinate;
   public static int CustomTNTspawnZcoordinate;
   public static double CustomTNTjumpHeight;
   public static int CustomTNTradiusOfMovementOnXaxis;
   public static int CustomTNTradiusOfMovementOnZaxis;
   public static double CustomTNTfallingSpeed;
   public static boolean CustomTNTplacesSecondaryBlocksAfterExplosion;
   public static int CustomTNTsecondaryTypeOfBlockPlaced;
   public static int CustomTNThowCommonIsBlock2;
   public static boolean CustomTNTplacesTertiaryBlocksAfterExplosion;
   public static int CustomTNTtertiaryTypeOfBlockPlaced;
   public static int CustomTNThowCommonIsBlock3;

   @EventHandler
   public void PreInit(FMLPreInitializationEvent event) {
      Configuration config = new Configuration(event.getSuggestedConfigurationFile());
      config.load();
      IDB = config.get("Block ID's", "00) + or - to all Block IDs (easier than changing each individually)", 0).getInt();
      TNTx5ID = config.get("Block ID's", "01) TNTx5 ID", 3545).getInt();
      TNTx20ID = config.get("Block ID's", "02) TNTx20 ID", 3546).getInt();
      TNTx100ID = config.get("Block ID's", "03) TNTx100 ID", 3547).getInt();
      TNTx500ID = config.get("Block ID's", "04) TNTx500 ID", 3548).getInt();
      MeteorTNTID = config.get("Block ID's", "05) MeteorTNT ID", 3549).getInt();
      FlatTNTID = config.get("Block ID's", "06) FlatTNT ID", 3550).getInt();
      MiningFlatTNTID = config.get("Block ID's", "07) MiningFlatTNT ID", 3551).getInt();
      CompactTNTID = config.get("Block ID's", "08) CompactTNT ID", 3552).getInt();
      HouseTNTID = config.get("Block ID's", "09) HouseTNT ID", 3553).getInt();
      WoodHouseTNTID = config.get("Block ID's", "10) WoodHouseTNT ID", 3554).getInt();
      BrickHouseTNTID = config.get("Block ID's", "11) BrickHouseTNT ID", 3555).getInt();
      FireTNTID = config.get("Block ID's", "12) FireTNT ID", 3556).getInt();
      SnowTNTID = config.get("Block ID's", "13) SnowTNT ID", 3557).getInt();
      OceanTNTID = config.get("Block ID's", "14) OceanTNT ID", 3558).getInt();
      HellFireTNTID = config.get("Block ID's", "15) HellFireTNT ID", 3559).getInt();
      VaporizeTNTID = config.get("Block ID's", "16) VaporizeTNT ID", 3560).getInt();
      EnderTNTID = config.get("Block ID's", "17) EnderTNT ID", 3561).getInt();
      NuclearTNTID = config.get("Block ID's", "18) NuclearTNT ID", 3562).getInt();
      DiggingTNTID = config.get("Block ID's", "19) DiggingTNT ID", 3563).getInt();
      DrillingTNTID = config.get("Block ID's", "20) DrillingTNT ID", 3564).getInt();
      GhostTNTID = config.get("Block ID's", "21) GhostTNT ID", 3565).getInt();
      MultiplyTNTID = config.get("Block ID's", "22) MultiplyTNT ID", 3566).getInt();
      CubicTNTID = config.get("Block ID's", "23) CubicTNT ID", 3567).getInt();
      EruptingTNTID = config.get("Block ID's", "24) EruptingTNT ID", 3568).getInt();
      ChemicalTNTID = config.get("Block ID's", "25) ChemicalTNT ID", 3569).getInt();
      FloatingTNTID = config.get("Block ID's", "26) FloatingTNT ID", 3570).getInt();
      IceTNTID = config.get("Block ID's", "27) IceTNT ID", 3571).getInt();
      TimerTNTID = config.get("Block ID's", "28) TimerTNT ID", 3572).getInt();
      ReactionTNTID = config.get("Block ID's", "29) ReactionTNT ID", 3573).getInt();
      AnimalTNTID = config.get("Block ID's", "30) AnimalTNT ID", 3574).getInt();
      SandFireworkID = config.get("Block ID's", "31) SandFirework ID", 3575).getInt();
      FloatingIslandTNTID = config.get("Block ID's", "32) FloatingIslandTNT ID", 3576).getInt();
      TNTFireworkID = config.get("Block ID's", "33) TNTFirework ID", 3577).getInt();
      GravityTNTID = config.get("Block ID's", "34) GravityTNT ID", 3578).getInt();
      MeteorShowerTNTID = config.get("Block ID's", "35) MeteorShowerTNT ID", 3579).getInt();
      SpiralTNTID = config.get("Block ID's", "36) GravityTNT ID", 3580).getInt();
      GroveTNTID = config.get("Block ID's", "37) GroveTNT ID", 3581).getInt();
      InvertedTNTID = config.get("Block ID's", "38) InvertedTNT ID", 3582).getInt();
      SphereTNTID = config.get("Block ID's", "39) InvertedTNT ID", 3583).getInt();
      ArrowTNTID = config.get("Block ID's", "40) InvertedTNT ID", 3584).getInt();
      LightningTNTID = config.get("Block ID's", "41) InvertedTNT ID", 3585).getInt();
      CustomTNTID = config.get("Block ID's", "42) CustomTNT ID", 3586).getInt();
      EasterEggID = config.get("Block ID's", "43) EasterEgg ID", 3587).getInt();
      MountainTopRemovalID = config.get("Block ID's", "44) MountainTopRemoval ID", 3588).getInt();
      MankindsMarkID = config.get("Block ID's", "45) Mankind'sMark ID", 3589).getInt();
      PoseidonsWaveID = config.get("Block ID's", "46) Poseidon'sWave ID", 3590).getInt();
      HellsGateID = config.get("Block ID's", "47) Hell's Gate ID", 3591).getInt();
      DustBowlID = config.get("Block ID's", "48) Dust Bowl ID", 3592).getInt();
      HexahedronID = config.get("Block ID's", "49) Hexahedron ID", 3593).getInt();
      PompeiiID = config.get("Block ID's", "50) Pompeii ID", 3594).getInt();
      HeavensGateID = config.get("Block ID's", "51) Heaven's Gate ID", 3595).getInt();
      TheRevolutionID = config.get("Block ID's", "52) TheRevolution ID", 3596).getInt();
      GlobalDisasterID = config.get("Block ID's", "53) GlobalDisaster ID", 3597).getInt();
      ChicxulubID = config.get("Block ID's", "54) Chicxulub ID", 3598).getInt();
      IDI = config.get("Block/Item ID's", "00) + or - to all Item IDs (easier than changing each individually)", 0).getInt();
      NuclearWasteID = config.get("Block/Item ID's", "01) NuclearWaste ID", 3598).getInt();
      SulfurOreID = config.get("Block/Item ID's", "02) SulfurOre ID", 3599).getInt();
      UraniumOreID = config.get("Block/Item ID's", "03) UraaniumOre ID", 3600).getInt();
      MeteoriteID = config.get("Block/Item ID's", "04) Meteorite ID", 3601).getInt();
      DynamiteID = config.get("Block/Item ID's", "05) Dynamite ID", 29510).getInt();
      Dynamitex5ID = config.get("Block/Item ID's", "06) Dynamite x5 ID", 29511).getInt();
      Dynamitex20ID = config.get("Block/Item ID's", "07) Dynamite x20 ID", 29512).getInt();
      Dynamitex100ID = config.get("Block/Item ID's", "08) Dynamite x100 ID", 29513).getInt();
      Dynamitex500ID = config.get("Block/Item ID's", "09) Dynamite x500 ID", 29514).getInt();
      MeteorDynamiteID = config.get("Block/Item ID's", "10) MeteorDynamite ID", 29515).getInt();
      FlatDynamiteID = config.get("Block/Item ID's", "11) FlatDynamite ID", 29516).getInt();
      MiningFlatDynamiteID = config.get("Block/Item ID's", "12) MiningFlatDynamite ID", 29517).getInt();
      CompactDynamiteID = config.get("Block/Item ID's", "13) CompactDynamite ID", 29518).getInt();
      FireDynamiteID = config.get("Block/Item ID's", "14) FireDynamite ID", 29519).getInt();
      SnowDynamiteID = config.get("Block/Item ID's", "15) SnowDynamite ID", 29520).getInt();
      OceanDynamiteID = config.get("Block/Item ID's", "16) OceanDynamite ID", 29521).getInt();
      HellFireDynamiteID = config.get("Block/Item ID's", "17) HellFireDynamite ID", 29522).getInt();
      VaporizeDynamiteID = config.get("Block/Item ID's", "18) VaporizeDynamite ID", 29523).getInt();
      EnderDynamiteID = config.get("Block/Item ID's", "19) EnderDynamite ID", 29524).getInt();
      NuclearDynamiteID = config.get("Block/Item ID's", "20) NuclearDynamite ID", 29525).getInt();
      DiggingDynamiteID = config.get("Block/Item ID's", "21) DiggingDynamite ID", 29526).getInt();
      GhostDynamiteID = config.get("Block/Item ID's", "21) GhostDynamite ID", 29527).getInt();
      CubicDynamiteID = config.get("Block/Item ID's", "22) CubicDynamite ID", 29528).getInt();
      EruptingDynamiteID = config.get("Block/Item ID's", "23) EruptingDynamite ID", 29529).getInt();
      ChemicalDynamiteID = config.get("Block/Item ID's", "24) ChemicalDynamite ID", 29530).getInt();
      FloatingDynamiteID = config.get("Block/Item ID's", "25) FloatingDynamite ID", 29531).getInt();
      IceDynamiteID = config.get("Block/Item ID's", "27) IceDynamite ID", 29532).getInt();
      TimerDynamiteID = config.get("Block/Item ID's", "28) IceDynamite ID", 29533).getInt();
      ReactionDynamiteID = config.get("Block/Item ID's", "29) ReactionDynamite ID", 29534).getInt();
      AnimalDynamiteID = config.get("Block/Item ID's", "30) AnimalDynamite ID", 29535).getInt();
      FloatingIslandDynamiteID = config.get("Block/Item ID's", "31) FloatingIslandDynamite ID", 29536).getInt();
      DynamiteFireworkID = config.get("Block/Item ID's", "32) DynamiteFirework ID", 29537).getInt();
      SpiralDynamiteID = config.get("Block/Item ID's", "33) SpiralDynamite ID", 29538).getInt();
      GroveDynamiteID = config.get("Block/Item ID's", "34) GroveDynamite ID", 29539).getInt();
      SphereDynamiteID = config.get("Block/Item ID's", "35) SphereDynamite ID", 29540).getInt();
      ArrowDynamiteID = config.get("Block/Item ID's", "36) ArrowDynamite ID", 29541).getInt();
      LightningDynamiteID = config.get("Block/Item ID's", "37) LightningDynamite ID", 29542).getInt();
      UraniumID = config.get("Block/Item ID's", "38) Uranium ID", 29543).getInt();
      IDE = config.get("Change all Entity IDs", "The number represents where the entity IDs start counting", 50).getInt();
      TNTx5fuse = config.get("Fuse Lengths", "TNTx5 fuse", 100).getInt();
      TNTx20fuse = config.get("Fuse Lengths", "TNTx20 fuse", 150).getInt();
      TNTx100fuse = config.get("Fuse Lengths", "TNTx100f fuse", 180).getInt();
      TNTx500fuse = config.get("Fuse Lengths", "TNTx500 fuse", 200).getInt();
      FlatTNTfuse = config.get("Fuse Lengths", "FlatTNT fuse", 80).getInt();
      MiningFlatTNTfuse = config.get("Fuse Lengths", "MiningFlatTNT fuse", 80).getInt();
      CompactTNTfuse = config.get("Fuse Lengths", "CompactTNT fuse", 100).getInt();
      HouseTNTfuse = config.get("Fuse Lengths", "HouseTNT fuse", 80).getInt();
      WoodHouseTNTfuse = config.get("Fuse Lengths", "WoodHouseTNT fuse", 80).getInt();
      BrickHouseTNTfuse = config.get("Fuse Lengths", "BrickHouseTNT fuse", 80).getInt();
      FireTNTfuse = config.get("Fuse Lengths", "FireTNT fuse", 100).getInt();
      SnowTNTfuse = config.get("Fuse Lengths", "SnowTNT fuse", 100).getInt();
      OceanTNTfuse = config.get("Fuse Lengths", "OceanTNT fuse", 100).getInt();
      HellFireTNTfuse = config.get("Fuse Lengths", "HellFireTNT fuse", 180).getInt();
      VaporizeTNTfuse = config.get("Fuse Lengths", "VaporizeTNT fuse", 80).getInt();
      EnderTNTfuse = config.get("Fuse Lengths", "EnderTNT fuse", 100).getInt();
      NuclearTNTfuse = config.get("Fuse Lengths", "NuclearTNT fuse", 180).getInt();
      DiggingTNTfuse = config.get("Fuse Lengths", "DiggingTNT fuse", 80).getInt();
      DrillingTNTfuse = config.get("Fuse Lengths", "DrillingTNT fuse", 100).getInt();
      GhostTNTfuse = config.get("Fuse Lengths", "GhostTNT fuse", 80).getInt();
      MultiplyTNTfuse = config.get("Fuse Lengths", "MultiplyTNT fuse", 80).getInt();
      CubicTNTfuse = config.get("Fuse Lengths", "CubicTNT fuse", 80).getInt();
      ChemicalTNTfuse = config.get("Fuse Lengths", "ChemicalTNT fuse", 100).getInt();
      FloatingTNTfuse = config.get("Fuse Lengths", "FloatingTNT fuse", 120).getInt();
      IceTNTfuse = config.get("Fuse Lengths", "IceTNT fuse", 120).getInt();
      TimerTNTfuse = config.get("Fuse Lengths", "TimerTNT fuse", 360).getInt();
      ReactionTNTfuse = config.get("Fuse Lengths", "ReactionTNT fuse", 250).getInt();
      AnimalTNTfuse = config.get("Fuse Lengths", "AnimalTNT fuse", 80).getInt();
      FloatingIslandTNTfuse = config.get("Fuse Lengths", "FloatingIslandTNT fuse", 100).getInt();
      GravityTNTfuse = config.get("Fuse Lengths", "GravityTNT fuse", 200).getInt();
      GroveTNTfuse = config.get("Fuse Lengths", "GroveTNT fuse", 100).getInt();
      InvertedTNTfuse = config.get("Fuse Lengths", "InvertedTNT fuse", 150).getInt();
      SphereTNTfuse = config.get("Fuse Lengths", "SphereTNT fuse", 120).getInt();
      ArrowTNTfuse = config.get("Fuse Lengths", "ArrowTNT fuse", 100).getInt();
      LightningTNTfuse = config.get("Fuse Lengths", "LightningTNT fuse", 120).getInt();
      MountainTopRemovalfuse = config.get("Fuse Lengths", "MountainTopRemoval fuse", 100).getInt();
      MankindsMarkfuse = config.get("Fuse Lengths", "Mankind'sMark fuse", 100).getInt();
      PoseidonsWavefuse = config.get("Fuse Lengths", "PoseidonsWave fuse", 120).getInt();
      HellsGatefuse = config.get("Fuse Lengths", "Hell's Gate fuse", 200).getInt();
      DustBowlfuse = config.get("Fuse Lengths", "Dust Bowl fuse", 100).getInt();
      Hexahedronfuse = config.get("Fuse Lengths", "Hexahedron fuse", 120).getInt();
      Pompeiifuse = config.get("Fuse Lengths", "Pompeii fuse", 100).getInt();
      HeavensGatefuse = config.get("Fuse Lengths", "Heaven's Gate fuse", 100).getInt();
      GlobalDisasterfuse = config.get("Fuse Lengths", "Global Disaster fuse", 150).getInt();
      GhostDynamitefuse = config.get("Fuse Lengths", "GhostDynamite fuse", 25).getInt();
      FloatingDynamitefuse = config.get("Fuse Lengths", "FloatingDynamite fuse", 60).getInt();
      TimerDynamitefuse = config.get("Fuse Lengths", "TimerDynamite fuse", 180).getInt();
      DynamiteFireworkfuse = config.get("Fuse Lengths", "DynamiteFirework fuse", 45).getInt();
      TNTx5damage = config.get("Explosion damage on Player", "TNTx5 damage", 1.0).getDouble(TNTx5damage);
      TNTx20damage = config.get("Explosion damage on Player", "TNTx20 damage", 0.5).getDouble(TNTx20damage);
      TNTx100damage = config.get("Explosion damage on Player", "TNTx100 damage", 0.025).getDouble(TNTx100damage);
      TNTx500damage = config.get("Explosion damage on Player", "TNTx500 damage", 0.02).getDouble(TNTx500damage);
      CompactTNTdamage = config.get("Explosion damage on Player", "CompactTNT damage", 1.0).getDouble(CompactTNTdamage);
      NuclearTNTdamage = config.get("Explosion damage on Player", "NuclearTNT damage", 0.05).getDouble(NuclearTNTdamage);
      EruptingTNTdamage = config.get("Explosion damage on Player", "EruptingTNT damage", 0.5).getDouble(EruptingTNTdamage);
      ChemicalTNTdamage = config.get("Explosion damage on Player", "ChemicalTNT damage", 0.5).getDouble(ChemicalTNTdamage);
      ReactionTNTdamage = config.get("Explosion damage on Player", "ReactionTNT damage", 0.1).getDouble(ReactionTNTdamage);
      MeteorShowerTNTdamage = config.get("Explosion damage on Player", "MeteorShowerTNT damage", 0.1).getDouble(MeteorShowerTNTdamage);
      SpiralTNTdamage = config.get("Explosion damage on Player", "SpiralTNT damage", 0.5).getDouble(SpiralTNTdamage);
      Chicxulubdamage = config.get("Explosion damage on Player", "Chicxulub damage", 0.1).getDouble(Chicxulubdamage);
      DropsBlocks = config.get("Other", "Do all TNT's leave destroyed blocks", false).getBoolean(DropsBlocks);
      MeteorTNThasLava = config.get("Other", "Does MeteorTNT leave Lava", false).getBoolean(MeteorTNThasLava);
      MeteorTNThasObsidian = config.get("Other", "Does MeteorTNT leave Obsidian", false).getBoolean(MeteorTNThasObsidian);
      EasterEggTNTinGame = config.get("Other", "Is EasterEgg in the game", true).getBoolean(EasterEggTNTinGame);
      EruptingTNTleavesFire = config.get("Other", "EruptingTNT leaves fire", false).getBoolean(EruptingTNTleavesFire);
      EruptingTNTjumpHeight = config.get("Other", "EruptingTNT jump height", 3.0).getDouble(EruptingTNTjumpHeight);
      FloatingIslandHeight = config.get("Other", "FloatingIsland spawn height", 45).getInt();
      christmas = config.get("Other", "GroveTNT explodes Christmas trees", false).getBoolean(christmas);
      CustomTNTfuseLength = config.get("Settings for CustomTNT", "01) CustomTNT fuse length", 80).getInt();
      CustomTNTsize = config.get("Settings for CustomTNT", "02) CustomTNT explosion size", 4).getInt();
      CustomTNTexplosionSmoothness = config.get("Settings for CustomTNT", "03) CustomTNT explosion smoothness", 64).getInt();
      CustomTNTdoesDamageToPlayer = config.get("Settings for CustomTNT", "04) CustomTNT does damage to player", false).getBoolean(CustomTNTdoesDamageToPlayer);
      CustomTNTifDamageToPlayer_damageAmount = config.get("Settings for CustomTNT", "05) CustomTNT if tnt does damage how powerful", 1.0)
         .getDouble(CustomTNTifDamageToPlayer_damageAmount);
      CustomTNTPlayerKnockBack = config.get("Settings for CustomTNT", "06) CustomTNT player knock back from explosion", 1.0)
         .getDouble(CustomTNTPlayerKnockBack);
      CustomTNTexplodesOnImpactToGround = config.get("Settings for CustomTNT", "07) CustomTNT explodes on impact to ground", false)
         .getBoolean(CustomTNTexplodesOnImpactToGround);
      CustomTNTfallsThroughBlocks = config.get("Settings for CustomTNT", "08) CustomTNT can fall through blocks", false)
         .getBoolean(CustomTNTfallsThroughBlocks);
      CustomTNTactsLikeFlatTNT_changeToZero = config.get("Settings for CustomTNT", "09) CustomTNT acts like FlatTNT (change 1 to 0)", 1).getInt();
      CustomTNTallBlocksHaveWeakResistance = config.get("Settings for CustomTNT", "10) CustomTNT most blocks have weak resistance", false)
         .getBoolean(CustomTNTallBlocksHaveWeakResistance);
      CustomTNTplacesBlocksAfterExplosion = config.get("Settings for CustomTNT", "11) CustomTNT places blocks after explosion", true)
         .getBoolean(CustomTNTplacesBlocksAfterExplosion);
      CustomTNTtypeOfBlockPlaced = config.get(
            "Settings for CustomTNT",
            "12) CustomTNT if 11 is true what block ID (go to website link at bottom of page for Block ID's)",
            Block.getIdFromBlock(Blocks.FIRE)
         )
         .getInt();
      CustomTNThowCommonIsBlock = config.get("Settings for CustomTNT", "13) CustomTNT if 11 is true how common is block placed (3 is maximum)", 1).getInt();
      CustomTNThowHighWillBlocksPlacedByExplosionBeStacked = config.get(
            "Settings for CustomTNT", "14) CustomTNT if 11 is true how high are the blocks stacked", 1
         )
         .getInt();
      CustomTNTleavesDestroyedBlocks = config.get("Settings for CustomTNT Advanced", "15) CustomTNT drops destroyed blocks", false)
         .getBoolean(CustomTNTleavesDestroyedBlocks);
      CustomTNTifLeavesDestroyedBlocks_RatioOfBlocksDestroyedGetsDropped = config.get(
            "Settings for CustomTNT Advanced", "16) CustomTNT if 2.6 is true, ratio of blocks gets dropped", 0.3
         )
         .getDouble(CustomTNTifLeavesDestroyedBlocks_RatioOfBlocksDestroyedGetsDropped);
      CustomTNTexplosionWidth = config.get("Settings for CustomTNT Advanced", "17) CustomTNT how many times larger is explosions width", 1.0)
         .getDouble(CustomTNTexplosionWidth);
      CustomTNTexplosionHeight = config.get("Settings for CustomTNT Advanced", "18) CustomTNT how many times larger is explosions height", 1.0)
         .getDouble(CustomTNTexplosionHeight);
      CustomTNTexplosionLength = config.get("Settings for CustomTNT Advanced", "19) CustomTNT how many times larger is explosions length", 1.0)
         .getDouble(CustomTNTexplosionLength);
      CustomTNTspawnXcoordinate = config.get("Settings for CustomTNT Advanced", "20) CustomTNT spawn x coordinate form activated location (+ or -)", 0)
         .getInt();
      CustomTNTspawnYcoordinate = config.get("Settings for CustomTNT Advanced", "21) CustomTNT spawn y coordinate form activated location (+ or -)", 0)
         .getInt();
      CustomTNTspawnZcoordinate = config.get("Settings for CustomTNT Advanced", "22) CustomTNT spawn z coordinate form activated location (+ or -)", 0)
         .getInt();
      CustomTNTjumpHeight = config.get("Settings for CustomTNT Advanced", "23) CustomTNT jump height", 1.0).getDouble(CustomTNTjumpHeight);
      CustomTNTradiusOfMovementOnXaxis = config.get("Settings for CustomTNT Advanced", "24) CustomTNT how far tnt randomly jumps on width", 1).getInt();
      CustomTNTradiusOfMovementOnZaxis = config.get("Settings for CustomTNT Advanced", "25) CustomTNT how far tnt randomly jumps on length", 1).getInt();
      CustomTNTfallingSpeed = config.get("Settings for CustomTNT Advanced", "26) CustomTNT falling speed", 1.0).getDouble(CustomTNTfallingSpeed);
      CustomTNTplacesSecondaryBlocksAfterExplosion = config.get(
            "Settings for CustomTNT Advanced", "27) CustomTNT places secondary blocks after explosion", false
         )
         .getBoolean(CustomTNTplacesSecondaryBlocksAfterExplosion);
      CustomTNTsecondaryTypeOfBlockPlaced = config.get(
            "Settings for CustomTNT Advanced", "28) CustomTNT if 27 is true what block ID", Block.getIdFromBlock(Blocks.SNOW_LAYER)
         )
         .getInt();
      CustomTNThowCommonIsBlock2 = config.get("Settings for CustomTNT Advanced", "29) CustomTNT if 27 is true how common is block placed (3 is maximum)", 1)
         .getInt();
      CustomTNTplacesTertiaryBlocksAfterExplosion = config.get("Settings for CustomTNT Advanced", "30) CustomTNT places tertiary blocks after explosion", false)
         .getBoolean(CustomTNTplacesTertiaryBlocksAfterExplosion);
      CustomTNTtertiaryTypeOfBlockPlaced = config.get(
            "Settings for CustomTNT Advanced", "31) CustomTNT if 30 is true what block ID", Block.getIdFromBlock(Blocks.BRICK_BLOCK)
         )
         .getInt();
      CustomTNThowCommonIsBlock3 = config.get("Settings for CustomTNT Advanced", "32) CustomTNT if 30 is true how common is block placed (3 is maximum)", 1)
         .getInt();
      config.addCustomCategoryComment("Settings for CustomTNT Block ID List", "link to a list of Block ID's --> http://www.minecraftinfo.com/IDList.htm");
      config.save();
      this.registerContent();
   }

   @EventHandler
   public void Init(FMLInitializationEvent event) {
      proxy.Init();
   }

   private void registerContent() {
      this.Render(EntityTNTx5Primed.class, "entitytntx5", 0 + IDE, this, 256, 1, false);
      this.Render(EntityTNTx20Primed.class, "entitytntx20", 1 + IDE, this, 256, 1, false);
      this.Render(EntityTNTx100Primed.class, "entitytntx100", 2 + IDE, this, 256, 1, false);
      this.Render(EntityTNTx500Primed.class, "entitytntx500", 3 + IDE, this, 256, 1, false);
      this.Render(EntityMeteorTNTPrimed2.class, "entitymeteortnt", 4 + IDE, this, 1024, 1, false);
      this.Render(EntityFlatTNTPrimed.class, "entityFlatTNT", 5 + IDE, this, 256, 1, false);
      this.Render(EntityMiningFlatTNTPrimed.class, "entityminingFlatTNT", 6 + IDE, this, 256, 1, false);
      this.Render(EntityCompactTNTPrimed.class, "entitycompacttnt", 7 + IDE, this, 256, 1, false);
      this.Render(EntityHouseTNTPrimed.class, "entityhousetnt", 8 + IDE, this, 256, 1, false);
      this.Render(EntityWoodHouseTNTPrimed.class, "entitywoodhousetnt", 9 + IDE, this, 256, 1, true);
      this.Render(EntityBrickHouseTNTPrimed.class, "entitybrickhousetnt", 10 + IDE, this, 256, 1, false);
      this.Render(EntityFireTNTPrimed.class, "entityfiretnt", 11 + IDE, this, 256, 1, false);
      this.Render(EntitySnowTNTPrimed.class, "entitysnowtnt", 12 + IDE, this, 256, 1, false);
      this.Render(EntityOceanTNTPrimed.class, "entityoceantnt", 13 + IDE, this, 256, 1, false);
      this.Render(EntityHellFireTNTPrimed.class, "entityhellfiretnt", 14 + IDE, this, 256, 1, false);
      this.Render(EntityVaporizeTNTPrimed.class, "entityvaporizetnt", 15 + IDE, this, 256, 1, false);
      this.Render(EntityEnderTNTPrimed.class, "entityendertnt", 16 + IDE, this, 256, 1, false);
      this.Render(EntityNuclearTNTPrimed.class, "entitynucleartnt", 17 + IDE, this, 256, 1, false);
      this.Render(EntityDiggingTNTPrimed.class, "entitydiggingtnt", 18 + IDE, this, 256, 1, false);
      this.Render(EntityDrillingTNTPrimed.class, "entitydrillingtnt", 19 + IDE, this, 256, 1, false);
      this.Render(EntityGhostTNTPrimed.class, "entityghosttnt", 20 + IDE, this, 256, 1, false);
      this.Render(EntityMultiplyTNTPrimed.class, "entitymultiplytnt", 21 + IDE, this, 256, 1, false);
      this.Render(EntityCubicTNTPrimed.class, "entitycubictnt", 22 + IDE, this, 256, 1, false);
      this.Render(EntityEruptingTNTPrimed.class, "entityeruptingtnt", 23 + IDE, this, 512, 1, false);
      this.Render(EntityChemicalTNTPrimed.class, "entitychemicaltnt", 24 + IDE, this, 512, 1, false);
      this.Render(EntityChemicalMeltPrimed.class, "entitychemicalmelt", 25 + IDE, this, 512, 1, false);
      this.Render(EntityFloatingTNTPrimed.class, "entityfloatingtnt", 26 + IDE, this, 512, 1, false);
      this.Render(EntityIceTNTPrimed.class, "entityicetnt", 27 + IDE, this, 256, 1, false);
      this.Render(EntityTimerTNTPrimed.class, "entitytimertnt", 28 + IDE, this, 512, 1, false);
      this.Render(EntityReactionTNTPrimed.class, "entityreactiontnt", 29 + IDE, this, 512, 1, false);
      this.Render(EntityAnimalTNTPrimed.class, "entityanimaltnt", 30 + IDE, this, 256, 1, false);
      this.Render(EntitySandFireworkPrimed.class, "entitysandfirework", 31 + IDE, this, 512, 1, false);
      this.Render(EntitySandFireworkPrimed2.class, "entitysandfirework2", 32 + IDE, this, 512, 1, false);
      this.Render(EntityFloatingIslandTNTPrimed.class, "entityfloatingislandtnt", 33 + IDE, this, 256, 1, false);
      this.Render(EntityTNTFireworkPrimed.class, "entitytntfirework", 34 + IDE, this, 512, 1, false);
      this.Render(EntityTNTFireworkPrimed2.class, "entitytntfirework2", 35 + IDE, this, 512, 1, false);
      this.Render(EntityGravityTNTPrimed.class, "entitygravitytnt", 36 + IDE, this, 256, 1, false);
      this.Render(EntityMeteorShowerTNTPrimed2.class, "entitymeteorshowertnt", 37 + IDE, this, 1024, 1, false);
      this.Render(EntitySpiralTNTPrimed.class, "entityspiraltnt", 38 + IDE, this, 256, 1, false);
      this.Render(EntityGroveTNTPrimed.class, "entitygrovetnt", 39 + IDE, this, 256, 1, false);
      this.Render(EntityInvertedTNTPrimed.class, "entityinvertedtnt", 40 + IDE, this, 256, 1, false);
      this.Render(EntitySphereTNTPrimed.class, "entityspheretnt", 41 + IDE, this, 256, 1, false);
      this.Render(EntityArrowTNTPrimed.class, "entityarrowtnt", 42 + IDE, this, 256, 1, false);
      this.Render(EntityLightningTNTPrimed.class, "entitylightningtnt", 43 + IDE, this, 256, 1, false);
      this.Render(EntityCustomTNTPrimed.class, "entitycustomtnt", 44 + IDE, this, 512, 1, false);
      this.Render(EntityPickleHamPrimed.class, "entitypickleham", 45 + IDE, this, 1024, 1, false);
      this.Render(EntityPickleHam2Primed.class, "entitypickleham2", 46 + IDE, this, 1024, 1, false);
      this.Render(EntityPickleHam3Primed.class, "entitypickleham3", 47 + IDE, this, 1024, 1, false);
      this.Render(EntityUraniumPrimed.class, "entityuraniumprimed", 48 + IDE, this, 1024, 1, false);
      this.Render(EntityUranium2Primed.class, "entityuranium2primed", 49 + IDE, this, 1024, 1, false);
      this.Render(EntityMountainTopRemovalPrimed.class, "entitymountaintopremovalprimed", 50 + IDE, this, 512, 1, false);
      this.Render(EntityMankindsMarkPrimed.class, "entitymankindsmarkprimed", 51 + IDE, this, 512, 1, false);
      this.Render(EntityPoseidonsWavePrimed.class, "entityposeidonswaveprimed", 52 + IDE, this, 1024, 1, false);
      this.Render(EntityHellsGatePrimed.class, "entityhellsgateprimed", 53 + IDE, this, 1024, 1, false);
      this.Render(EntityDustBowlPrimed.class, "entitydustbowlprimed", 54 + IDE, this, 1024, 1, false);
      this.Render(EntityHexahedronPrimed.class, "entityhexahedronprimed", 55 + IDE, this, 1024, 1, false);
      this.Render(EntityPompeiiPrimed.class, "entitypompeiiprimed", 56 + IDE, this, 1024, 1, false);
      this.Render(EntityPompeiiRockPrimed.class, "entitypompeiirockprimed", 57 + IDE, this, 1024, 1, false);
      this.Render(EntityHeavensGatePrimed.class, "entityheavensgateprimed", 58 + IDE, this, 1024, 1, false);
      this.Render(EntityTheRevolutionPrimed.class, "entitytherevolutionprimed", 59 + IDE, this, 1024, 1, false);
      this.Render(EntityTheRevolutionPrimed2.class, "entitytherevolutionprimed2", 60 + IDE, this, 1024, 1, false);
      this.Render(EntityGlobalDisasterPrimed.class, "entityglobaldisasterprimed", 61 + IDE, this, 1024, 1, false);
      this.Render(EntityChicxulubPrimed.class, "entitychicxulubprimed", 62 + IDE, this, 1024, 1, false);
      this.Render(EntityAstroidPrimed.class, "entityastroidprimed", 63 + IDE, this, 1024, 1, false);
      this.Render(EntityAstroid2Primed.class, "entityastroid2primed", 64 + IDE, this, 1024, 1, false);
      this.Render(EntityDynamite.class, "entitydynamite", 65 + IDE, this, 512, 1, true);
      this.Render(EntityDynamitex5.class, "entitydynamitex5", 66 + IDE, this, 512, 1, true);
      this.Render(EntityDynamitex20.class, "entitydynamitex20", 67 + IDE, this, 512, 1, true);
      this.Render(EntityDynamitex100.class, "entitydynamitex100", 68 + IDE, this, 512, 1, true);
      this.Render(EntityDynamitex500.class, "entitydynamitex500", 69 + IDE, this, 512, 1, true);
      this.Render(EntityMeteorDynamite.class, "entitymeteordynamite", 70 + IDE, this, 512, 1, true);
      this.Render(EntityMeteorDynamitePrimed.class, "entitymeteordynamiteprimed", 71 + IDE, this, 512, 1, true);
      this.Render(EntityFlatDynamite.class, "entityflatdynamite", 72 + IDE, this, 512, 1, true);
      this.Render(EntityMiningFlatDynamite.class, "entitymimingflatdynamite", 73 + IDE, this, 512, 1, true);
      this.Render(EntityCompactDynamite.class, "entitycompactdynamite", 74 + IDE, this, 512, 1, true);
      this.Render(EntityFireDynamite.class, "entityfiredynamite", 75 + IDE, this, 512, 1, true);
      this.Render(EntitySnowDynamite.class, "entitysnowdynamite", 76 + IDE, this, 512, 1, true);
      this.Render(EntityOceanDynamite.class, "entityoceandynamite", 77 + IDE, this, 512, 1, true);
      this.Render(EntityHellFireDynamite.class, "entityhellfiredynamite", 78 + IDE, this, 512, 1, true);
      this.Render(EntityVaporizeDynamite.class, "entityvaporizedynamite", 79 + IDE, this, 512, 1, true);
      this.Render(EntityEnderDynamite.class, "entityenderdynamite", 80 + IDE, this, 512, 1, true);
      this.Render(EntityNuclearDynamite.class, "entitynucleardynamiteprimed", 81 + IDE, this, 512, 1, true);
      this.Render(EntityDiggingDynamite.class, "entitydiggingdynamiteprimed", 82 + IDE, this, 512, 1, true);
      this.Render(EntityGhostDynamite.class, "entityghostdynamiteprimed", 83 + IDE, this, 512, 1, true);
      this.Render(EntityCubicDynamite.class, "entitycubicdynamiteprimed", 84 + IDE, this, 512, 1, true);
      this.Render(EntityEruptingDynamite.class, "entityeruptingdynamiteprimed", 85 + IDE, this, 512, 1, true);
      this.Render(EntityChemicalDynamite.class, "entitychemicaldynamiteprimed", 86 + IDE, this, 512, 1, true);
      this.Render(EntityFloatingDynamite.class, "entityfloatingdynamiteprimed", 87 + IDE, this, 512, 1, true);
      this.Render(EntityIceDynamite.class, "entityicedynamiteprimed", 88 + IDE, this, 512, 1, true);
      this.Render(EntityTimerDynamite.class, "entitytimerdynamiteprimed", 89 + IDE, this, 512, 1, true);
      this.Render(EntityReactionDynamite.class, "entityreactiondynamiteprimed", 90 + IDE, this, 512, 1, true);
      this.Render(EntityAnimalDynamite.class, "entityanimaldynamiteprimed", 91 + IDE, this, 512, 1, true);
      this.Render(EntityFloatingIslandDynamite.class, "entityfloatingislanddynamiteprimed", 92 + IDE, this, 512, 1, true);
      this.Render(EntityDynamiteFirework.class, "entitydynamitefireworkprimed", 93 + IDE, this, 512, 1, true);
      this.Render(EntitySpiralDynamite.class, "entityspiraldynamiteprimed", 94 + IDE, this, 512, 1, true);
      this.Render(EntityGroveDynamite.class, "entitygrovedynamiteprimed", 95 + IDE, this, 512, 1, true);
      this.Render(EntitySphereDynamite.class, "entityspheredynamiteprimed", 96 + IDE, this, 512, 1, true);
      this.Render(EntityArrowDynamite.class, "entityarrowdynamiteprimed", 97 + IDE, this, 512, 1, true);
      this.Render(EntityLightningDynamite.class, "entitylightningdynamiteprimed", 98 + IDE, this, 512, 1, true);
      this.Render(EntityUranium.class, "entityuranium", 99 + IDE, this, 512, 1, true);
      TNTx5 = new BlockTNTx5(TNTx5ID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("TNTx5");
      TNTx20 = new BlockTNTx20(TNTx20ID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("TNTx20");
      TNTx100 = new BlockTNTx100(TNTx100ID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("TNTx100");
      TNTx500 = new BlockTNTx500(TNTx500ID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("TNTx500");
      MeteorTNT = new BlockMeteorTNT(MeteorTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setLightLevel(0.5F).setTranslationKey("MeteorTNT");
      FlatTNT = new BlockFlatTNT(FlatTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("FlatTNT");
      MiningFlatTNT = new BlockMiningFlatTNT(MiningFlatTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("MiningFlatTNT");
      CompactTNT = new BlockCompactTNT(CompactTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("CompactTNT");
      HouseTNT = new BlockHouseTNT(HouseTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("HouseTNT");
      WoodHouseTNT = new BlockWoodHouseTNT(WoodHouseTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("WoodHouseTNT");
      BrickHouseTNT = new BlockBrickHouseTNT(BrickHouseTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("BrickHouseTNT");
      FireTNT = new BlockFireTNT(FireTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("FireTNT");
      SnowTNT = new BlockSnowTNT(SnowTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("SnowTNT");
      OceanTNT = new BlockOceanTNT(OceanTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("OceanTNT");
      HellFireTNT = new BlockHellFireTNT(HellFireTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("HellFireTNT");
      VaporizeTNT = new BlockVaporizeTNT(VaporizeTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("VaporizeTNT");
      EnderTNT = new BlockEnderTNT(EnderTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("EnderTNT");
      NuclearTNT = new BlockNuclearTNT(NuclearTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("NuclearTNT");
      DiggingTNT = new BlockDiggingTNT(DiggingTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("DiggingTNT");
      DrillingTNT = new BlockDrillingTNT(DrillingTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("DrillingTNT");
      GhostTNT = new BlockGhostTNT(GhostTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("GhostTNT");
      MultiplyTNT = new BlockMultiplyTNT(MultiplyTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("MultiplyTNT");
      CubicTNT = new BlockCubicTNT(CubicTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("CubicTNT");
      EruptingTNT = new BlockEruptingTNT(EruptingTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("EruptingTNT");
      ChemicalTNT = new BlockChemicalTNT(ChemicalTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("ChemicalTNT");
      FloatingTNT = new BlockFloatingTNT(FloatingTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("FloatingTNT");
      IceTNT = new BlockIceTNT(IceTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("IceTNT");
      TimerTNT = new BlockTimerTNT(TimerTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("TimerTNT");
      ReactionTNT = new BlockReactionTNT(ReactionTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("ReactionTNT");
      AnimalTNT = new BlockAnimalTNT(AnimalTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("AnimalTNT");
      SandFirework = new BlockSandFirework(SandFireworkID + IDB).setHardness(0.0F).setSoundType(SoundType.SAND).setTranslationKey("SandFirework");
      FloatingIslandTNT = new BlockFloatingIslandTNT(FloatingIslandTNTID + IDB)
         .setHardness(0.0F)
         .setSoundType(SoundType.PLANT)
         .setTranslationKey("FloatingIslandTNT");
      TNTFirework = new BlockTNTFirework(TNTFireworkID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("TNTFirework");
      GravityTNT = new BlockGravityTNT(GravityTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("GravityTNT");
      MeteorShowerTNT = new BlockMeteorShowerTNT(MeteorShowerTNTID + IDB)
         .setHardness(0.0F)
         .setSoundType(SoundType.PLANT)
         .setTranslationKey("MeteorShowerTNT");
      SpiralTNT = new BlockSpiralTNT(SpiralTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("SpiralTNT");
      GroveTNT = new BlockGroveTNT(GroveTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("GroveTNT");
      InvertedTNT = new BlockInvertedTNT(InvertedTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("InvertedTNT");
      SphereTNT = new BlockSphereTNT(SphereTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("SphereTNT");
      ArrowTNT = new BlockArrowTNT(ArrowTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("ArrowTNT");
      LightningTNT = new BlockLightningTNT(LightningTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("LightningTNT");
      CustomTNT = new BlockCustomTNT(CustomTNTID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("CustomTNT");
      EasterEgg = new BlockPickleHam(EasterEggID + IDB).setHardness(0.0F).setSoundType(SoundType.PLANT).setTranslationKey("EasterEgg");
      MountainTopRemoval = new BlockMountainTopRemoval(MountainTopRemovalID + IDB)
         .setHardness(0.0F)
         .setSoundType(SoundType.STONE)
         .setTranslationKey("MountainTopRemoval");
      MankindsMark = new BlockMankindsMark(MankindsMarkID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("MankindsMark");
      PoseidonsWave = new BlockPoseidonsWave(PoseidonsWaveID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("PoseidonsWave");
      HellsGate = new BlockHellsGate(HellsGateID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("HellsGate");
      DustBowl = new BlockDustBowl(DustBowlID + IDB).setHardness(0.0F).setSoundType(SoundType.SAND).setTranslationKey("DustBowl");
      Hexahedron = new BlockHexahedron(HexahedronID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("Hexahedron");
      Pompeii = new BlockPompeii(PompeiiID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setLightLevel(0.25F).setTranslationKey("Pompeii");
      HeavensGate = new BlockHeavensGate(HeavensGateID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("HeavensGate");
      TheRevolution = new BlockTheRevolution(TheRevolutionID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("TheRevolution");
      GlobalDisaster = new BlockGlobalDisaster(GlobalDisasterID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setTranslationKey("GlobalDisaster");
      Chicxulub = new BlockChicxulub(ChicxulubID + IDB).setHardness(0.0F).setSoundType(SoundType.STONE).setLightLevel(0.75F).setTranslationKey("Chicxulub");
      NuclearWaste = new BlockNuclearWaste(NuclearWasteID + IDB)
         .setHardness(0.1F)
         .setSoundType(SoundType.SNOW)
         .setLightLevel(0.5F)
         .setTranslationKey("NuclearWaste");
      SulfurOre = new BlockSulfurOre(SulfurOreID + IDB).setHardness(3.0F).setResistance(5.0F).setSoundType(SoundType.STONE).setTranslationKey("SulfurOre");
      UraniumOre = new BlockUraniumOre(UraniumOreID + IDB)
         .setHardness(3.0F)
         .setResistance(5.0F)
         .setSoundType(SoundType.STONE)
         .setLightLevel(0.5F)
         .setTranslationKey("UraniumOre");
      Meteorite = new BlockMeteorite(MeteoriteID + IDB)
         .setHardness(3.0F)
         .setResistance(5.0F)
         .setSoundType(SoundType.STONE)
         .setLightLevel(0.5F)
         .setTranslationKey("Meteorite");
      Dynamite = new ItemDynamite(DynamiteID + IDI).setTranslationKey("Dynamite");
      Dynamitex5 = new ItemDynamitex5(Dynamitex5ID + IDI).setTranslationKey("Dynamitex5");
      Dynamitex20 = new ItemDynamitex20(Dynamitex20ID + IDI).setTranslationKey("Dynamitex20");
      Dynamitex100 = new ItemDynamitex100(Dynamitex100ID + IDI).setTranslationKey("Dynamitex100");
      Dynamitex500 = new ItemDynamitex500(Dynamitex500ID + IDI).setTranslationKey("Dynamitex500");
      MeteorDynamite = new ItemMeteorDynamite(MeteorDynamiteID + IDI).setTranslationKey("MeteorDynamite");
      FlatDynamite = new ItemFlatDynamite(FlatDynamiteID + IDI).setTranslationKey("FlatDynamite");
      MiningFlatDynamite = new ItemMiningFlatDynamite(MiningFlatDynamiteID + IDI).setTranslationKey("MiningFlatDynamite");
      CompactDynamite = new ItemCompactDynamite(CompactDynamiteID + IDI).setTranslationKey("CompactDynamite");
      FireDynamite = new ItemFireDynamite(FireDynamiteID + IDI).setTranslationKey("FireDynamite");
      SnowDynamite = new ItemSnowDynamite(SnowDynamiteID + IDI).setTranslationKey("SnowDynamite");
      OceanDynamite = new ItemOceanDynamite(OceanDynamiteID + IDI).setTranslationKey("OceanDynamite");
      HellFireDynamite = new ItemHellFireDynamite(HellFireDynamiteID + IDI).setTranslationKey("HellFireDynamite");
      VaporizeDynamite = new ItemVaporizeDynamite(VaporizeDynamiteID + IDI).setTranslationKey("VaporizeDynamite");
      EnderDynamite = new ItemEnderDynamite(EnderDynamiteID + IDI).setTranslationKey("EnderDynamite");
      NuclearDynamite = new ItemNuclearDynamite(NuclearDynamiteID + IDI).setTranslationKey("NuclearDynamite");
      DiggingDynamite = new ItemDiggingDynamite(DiggingDynamiteID + IDI).setTranslationKey("DiggingDynamite");
      GhostDynamite = new ItemGhostDynamite(GhostDynamiteID + IDI).setTranslationKey("GhostDynamite");
      CubicDynamite = new ItemCubicDynamite(CubicDynamiteID + IDI).setTranslationKey("CubicDynamite");
      EruptingDynamite = new ItemEruptingDynamite(EruptingDynamiteID + IDI).setTranslationKey("EruptingDynamite");
      ChemicalDynamite = new ItemChemicalDynamite(ChemicalDynamiteID + IDI).setTranslationKey("ChemicalDynamite");
      FloatingDynamite = new ItemFloatingDynamite(FloatingDynamiteID + IDI).setTranslationKey("FloatingDynamite");
      IceDynamite = new ItemIceDynamite(IceDynamiteID + IDI).setTranslationKey("IceDynamite");
      TimerDynamite = new ItemTimerDynamite(TimerDynamiteID + IDI).setTranslationKey("TimerDynamite");
      ReactionDynamite = new ItemReactionDynamite(ReactionDynamiteID + IDI).setTranslationKey("ReactionDynamite");
      AnimalDynamite = new ItemAnimalDynamite(AnimalDynamiteID + IDI).setTranslationKey("AnimalDynamite");
      FloatingIslandDynamite = new ItemFloatingIslandDynamite(FloatingIslandDynamiteID + IDI).setTranslationKey("FloatingIslandDynamite");
      DynamiteFirework = new ItemDynamiteFirework(DynamiteFireworkID + IDI).setTranslationKey("DynamiteFirework");
      SpiralDynamite = new ItemSpiralDynamite(SpiralDynamiteID + IDI).setTranslationKey("SpiralDynamite");
      GroveDynamite = new ItemGroveDynamite(GroveDynamiteID + IDI).setTranslationKey("GroveDynamite");
      SphereDynamite = new ItemSphereDynamite(SphereDynamiteID + IDI).setTranslationKey("SphereDynamite");
      ArrowDynamite = new ItemArrowDynamite(ArrowDynamiteID + IDI).setTranslationKey("ArrowDynamite");
      LightningDynamite = new ItemLightningDynamite(LightningDynamiteID + IDI).setTranslationKey("LightningDynamite");
      Uranium = new ItemUranium(UraniumID + IDI).setTranslationKey("Uranium");
      this.R(new ItemStack(TNTx5, 1), "##", "##", '#', Blocks.TNT);
      this.R(new ItemStack(TNTx20, 1), "##", "##", '#', TNTx5);
      this.R(new ItemStack(TNTx100, 1), "##", "##", '#', TNTx20);
      this.R(new ItemStack(TNTx500, 1), "##", "##", '#', TNTx100);
      this.R(new ItemStack(MeteorTNT, 1), "XXX", "XMX", "X#X", '#', TNTx500, 'X', Blocks.OBSIDIAN, 'M', Items.LAVA_BUCKET);
      this.R(new ItemStack(FlatTNT, 1), "#", "X", '#', TNTx20, 'X', Blocks.OBSIDIAN);
      this.R(new ItemStack(MiningFlatTNT, 1), "XXX", "M#M", "XXX", '#', FlatTNT, 'X', Blocks.TORCH, 'M', TNTx5);
      this.R(new ItemStack(CompactTNT, 1), "XXX", "X#X", "XXX", '#', TNTx5, 'X', Blocks.TNT);
      this.R(new ItemStack(HouseTNT, 1), "XXX", "G#G", "XMX", '#', TNTx5, 'X', Blocks.COBBLESTONE, 'M', Blocks.CRAFTING_TABLE, 'G', Blocks.GLASS);
      this.R(new ItemStack(WoodHouseTNT, 1), "XXX", "M#M", "XXX", '#', HouseTNT, 'X', Blocks.PLANKS, 'M', Items.GOLD_INGOT);
      this.R(new ItemStack(BrickHouseTNT, 1), "XXX", "M#M", "XXX", '#', HouseTNT, 'X', Blocks.BRICK_BLOCK, 'M', Items.DIAMOND);
      this.S(new ItemStack(FireTNT, 1), Items.FLINT_AND_STEEL, TNTx5);
      this.S(new ItemStack(SnowTNT, 1), Blocks.SNOW, TNTx5);
      this.R(new ItemStack(OceanTNT, 1), " X ", "X#X", " X ", '#', TNTx100, 'X', Items.WATER_BUCKET);
      this.R(new ItemStack(HellFireTNT, 1), " M ", "X#X", " M ", '#', FireTNT, 'X', TNTx20, 'M', Items.GHAST_TEAR);
      this.R(new ItemStack(HellFireTNT, 1), " M ", "X#X", " M ", '#', FireTNT, 'M', TNTx20, 'X', Items.GHAST_TEAR);
      this.R(new ItemStack(VaporizeTNT, 1), " X ", "X#X", " X ", '#', TNTx20, 'X', Items.BUCKET);
      this.S(new ItemStack(EnderTNT, 1), Items.ENDER_PEARL, Blocks.TNT);
      this.R(new ItemStack(NuclearTNT, 1), "X#X", "#M#", "X#X", '#', TNTx20, 'X', Items.GLOWSTONE_DUST, 'M', Blocks.GOLD_BLOCK);
      this.R(new ItemStack(DiggingTNT, 1), "#", "#", "X", '#', TNTx5, 'X', Items.WATER_BUCKET);
      this.R(new ItemStack(DrillingTNT, 1), "#", "X", '#', DiggingTNT, 'X', TNTx100);
      this.S(new ItemStack(GhostTNT, 1), Items.MILK_BUCKET, TNTx20);
      this.R(new ItemStack(MultiplyTNT, 1), "MXM", "X#X", "MXM", '#', TNTx5, 'X', Items.GOLD_INGOT, 'M', new ItemStack(Items.DYE, 1, 15));
      this.R(new ItemStack(CubicTNT, 1), "XXX", "X#X", "XXX", '#', TNTx5, 'X', Blocks.COBBLESTONE);
      this.S(new ItemStack(EruptingTNT, 1), CompactTNT, Items.FIRE_CHARGE);
      this.S(new ItemStack(ChemicalTNT, 1), TNTx100, Items.WATER_BUCKET, Items.GUNPOWDER, Items.REDSTONE);
      this.S(new ItemStack(FloatingTNT, 1), TNTx20, Items.FEATHER);
      this.S(new ItemStack(IceTNT, 1), TNTx20, Items.SNOWBALL, Items.WATER_BUCKET);
      this.R(new ItemStack(TimerTNT, 1), "X", "#", '#', TNTx5, 'X', Items.REDSTONE);
      this.S(new ItemStack(ReactionTNT, 1), ChemicalTNT, CompactTNT);
      this.S(new ItemStack(AnimalTNT, 1), Blocks.TNT, Items.PORKCHOP, Items.ROTTEN_FLESH, Items.CHICKEN, Items.BEEF);
      this.R(new ItemStack(SandFirework, 1), "XXX", "X#X", "XMX", '#', TNTx5, 'X', Blocks.SAND, 'M', Items.FIREWORK_CHARGE);
      this.R(new ItemStack(FloatingIslandTNT, 1), "X#X", '#', FloatingTNT, 'X', MultiplyTNT);
      this.R(new ItemStack(TNTFirework, 1), "XXX", "X#X", "XMX", '#', TNTx5, 'X', CompactTNT, 'M', Items.FIREWORK_CHARGE);
      this.S(new ItemStack(GravityTNT, 1), EnderTNT, Items.APPLE);
      this.R(new ItemStack(MeteorShowerTNT, 1), " X ", "X#X", " X ", '#', EruptingTNT, 'X', CompactTNT);
      this.S(new ItemStack(SpiralTNT, 1), EruptingTNT, FloatingTNT);
      this.R(
         new ItemStack(GroveTNT, 1),
         "MMM",
         "F#F",
         "XXX",
         '#',
         TNTx5,
         'X',
         Blocks.DIRT,
         'M',
         Blocks.SAPLING,
         'F',
         new ItemStack(Items.DYE, 1, 15)
      );
      this.R(new ItemStack(InvertedTNT, 1), " X ", "X#X", " X ", '#', TNTx100, 'X', MultiplyTNT);
      this.R(new ItemStack(SphereTNT, 1), "# #", " X ", "# #", '#', Blocks.COBBLESTONE, 'X', TNTx100);
      this.R(new ItemStack(ArrowTNT, 1), "###", "#X#", "###", '#', Items.ARROW, 'X', TNTx5);
      this.S(new ItemStack(LightningTNT, 1), CompactTNT, Items.BLAZE_ROD);
      this.R(
         new ItemStack(EasterEgg, 1),
         "M#M",
         "XXX",
         "P#P",
         '#',
         TNTx20,
         'X',
         new ItemStack(Items.DYE, 1, 15),
         'M',
         Items.MELON_SEEDS,
         'P',
         Items.PUMPKIN_SEEDS
      );
      this.S(new ItemStack(NuclearWaste, 2), Items.GLOWSTONE_DUST, Items.SLIME_BALL);
      this.S(
         new ItemStack(Blocks.SAND, 32),
         Items.WATER_BUCKET,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE,
         Blocks.COBBLESTONE
      );
      this.S(new ItemStack(MountainTopRemoval, 1), FlatTNT, Uranium);
      this.S(new ItemStack(MankindsMark, 1), HouseTNT, Uranium);
      this.S(new ItemStack(PoseidonsWave, 1), OceanTNT, Uranium);
      this.S(new ItemStack(HellsGate, 1), HellFireTNT, Uranium);
      this.S(new ItemStack(DustBowl, 1), VaporizeTNT, Uranium);
      this.S(new ItemStack(Hexahedron, 1), CubicTNT, Uranium);
      this.S(new ItemStack(Pompeii, 1), EruptingTNT, Uranium);
      this.S(new ItemStack(HeavensGate, 1), FloatingIslandTNT, Uranium);
      this.S(new ItemStack(TheRevolution, 1), SpiralTNT, Uranium);
      this.S(new ItemStack(Chicxulub, 1), MeteorTNT, Uranium);
      this.S(new ItemStack(GlobalDisaster, 1), SphereTNT, Uranium);
      this.S(new ItemStack(Dynamite, 4), Blocks.TNT);
      this.S(new ItemStack(Dynamitex5, 4), TNTx5);
      this.S(new ItemStack(Dynamitex20, 4), TNTx20);
      this.S(new ItemStack(Dynamitex100, 4), TNTx100);
      this.S(new ItemStack(Dynamitex500, 4), TNTx500);
      this.S(new ItemStack(MeteorDynamite, 4), MeteorTNT);
      this.S(new ItemStack(FlatDynamite, 4), FlatTNT);
      this.S(new ItemStack(MiningFlatDynamite, 4), MiningFlatTNT);
      this.S(new ItemStack(CompactDynamite, 4), CompactTNT);
      this.S(new ItemStack(FireDynamite, 4), FireTNT);
      this.S(new ItemStack(SnowDynamite, 4), SnowTNT);
      this.S(new ItemStack(OceanDynamite, 4), OceanTNT);
      this.S(new ItemStack(HellFireDynamite, 4), HellFireTNT);
      this.S(new ItemStack(VaporizeDynamite, 4), VaporizeTNT);
      this.S(new ItemStack(EnderDynamite, 4), EnderTNT);
      this.S(new ItemStack(NuclearDynamite, 4), NuclearTNT);
      this.S(new ItemStack(DiggingDynamite, 2), DiggingTNT);
      this.S(new ItemStack(GhostDynamite, 2), GhostTNT);
      this.S(new ItemStack(CubicDynamite, 4), CubicTNT);
      this.S(new ItemStack(EruptingDynamite, 4), EruptingTNT);
      this.S(new ItemStack(ChemicalDynamite, 2), ChemicalTNT);
      this.S(new ItemStack(FloatingDynamite, 4), FloatingTNT);
      this.S(new ItemStack(IceDynamite, 4), IceTNT);
      this.S(new ItemStack(ReactionDynamite, 4), TimerTNT);
      this.S(new ItemStack(AnimalDynamite, 4), TimerTNT);
      this.S(new ItemStack(FloatingIslandDynamite, 4), TimerTNT);
      this.S(new ItemStack(DynamiteFirework, 4), TNTFirework);
      this.S(new ItemStack(SpiralDynamite, 3), SpiralTNT);
      this.S(new ItemStack(GroveDynamite, 4), GroveTNT);
      this.S(new ItemStack(SphereDynamite, 4), SphereTNT);
      this.S(new ItemStack(ArrowDynamite, 4), ArrowTNT);
      this.S(new ItemStack(LightningDynamite, 4), LightningTNT);
      GameRegistry.registerWorldGenerator(new WorldGeneratorTooMuchTNT(), 1);
      System.out.println("Loading TooMuchTNT");
   }

   public void Render(Class<? extends Entity> par1, String par2, int par3, Object par4, int par5, int par6, boolean par7) {
      LegacyGameRegistry.registerModEntity(par1, par2, par3, par4, par5, par6, par7);
   }

   public void R(ItemStack output, Object... params) {
      LegacyRecipes.addRecipe(output, params);
   }

   public void S(ItemStack output, Object... params) {
      LegacyRecipes.addShapelessRecipe(output, params);
   }

   @EventHandler
   public void postInit(FMLPostInitializationEvent event) {
      System.out.println("Done loading TooMuchTNT");
   }
}
