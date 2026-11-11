package com.electrifiedded.toomuchtnt;
import net.minecraft.world.gen.IChunkGenerator;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

public class WorldGeneratorTooMuchTNT implements IWorldGenerator {
   public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
      switch (world.provider.getDimension()) {
         case 1:
            this.generateNether(world, random, chunkX * 16, chunkZ * 16);
         case 0:
            this.generateSurface(world, random, chunkX * 16, chunkZ * 16);
         case -1:
            this.generateEnd(world, random, chunkX * 16, chunkZ * 16);
      }
   }

   private void generateEnd(World world, Random random, int chunkX, int chunkZ) {
   }

   private void generateSurface(World world, Random random, int chunkX, int chunkZ) {
      for (int i = 0; i < 4; i++) {
         int xCoord = chunkX + random.nextInt(4);
         int yCoord = random.nextInt(64);
         int zCoord = chunkZ + random.nextInt(4);
         BlockPos blockpos = new BlockPos(xCoord, yCoord, zCoord);
         new WorldGenMinable(TooMuchTNT.SulfurOre.getDefaultState(), 10).generate(world, random, blockpos);
      }

      for (int i = 0; i < 1; i++) {
         int xCoord = chunkX + random.nextInt(4);
         int yCoord = random.nextInt(48);
         int zCoord = chunkZ + random.nextInt(4);
         BlockPos blockpos = new BlockPos(xCoord, yCoord, zCoord);
         new WorldGenMinable(TooMuchTNT.UraniumOre.getDefaultState(), 4).generate(world, random, blockpos);
      }
   }

   private void generateNether(World world, Random random, int chunkX, int chunkZ) {
   }
}
