package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityHellsGatePrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;
   BlockPos spawn = this.world.getSpawnPoint();
   public static final PropertyEnum AXIS = PropertyEnum.create("axis", Axis.class, new Axis[]{Axis.X, Axis.Z});

   public EntityHellsGatePrimed(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.HellsGatefuse;
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityHellsGatePrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.HellsGatefuse;
      this.prevPosX = par2;
      this.prevPosY = par4;
      this.prevPosZ = par6;
      this.tntPlacedBy = par8EntityLivingBase;
   }

   @Override
   protected void entityInit() {
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   @Override
   public boolean canBeCollidedWith() {
      return !this.isDead;
   }

   @Override
   public void onUpdate() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      this.motionY -= 0.04F;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (this.fuse == 100) {
         this.ghastScream();
      }

      if (this.fuse == 88) {
         this.ghastScream();
      }

      if (this.fuse == 76) {
         this.ghastScream();
      }

      if (this.fuse == 68) {
         this.ghastScream();
      }

      if (this.fuse == 60) {
         this.ghastScream();
      }

      if (this.fuse == 52) {
         this.ghastScream();
      }

      if (this.fuse == 44) {
         this.ghastScream();
      }

      if (this.fuse == 40) {
         this.ghastScream();
      }

      if (this.fuse == 36) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == this.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse-- <= 0) {
         this.ghastScream();
         this.setDead();
         this.explode();
         this.world.setSpawnPoint(new BlockPos(this.posX, this.posY, this.posZ));
      } else {
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.FLAME,
               this.posX,
               this.posY + 0.5,
               this.posZ,
               0.4 * -((float)Math.sin((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.tan((float)(Math.random() * Math.PI * 2.0))),
               0.4 * -((float)Math.cos((float)(Math.random() * Math.PI * 2.0))),
               new int[0]
            );
         this.setFire(15);
         int current = (int)this.world.getWorldTime();
         int random = this.rand.nextInt(6);
         int shift;
         if (random == 0) {
            shift = -960;
         } else {
            shift = 480;
         }

         int time = current + shift;
         this.world.setWorldTime(time);
         BlockPos spawn = this.world.getSpawnPoint();
      }
   }

   private void explode() {
      float f = TooMuchTNT.HellsGatesize;
      if (!this.world.isRemote) {
         ExplosionHellsGate explosion = new ExplosionHellsGate(this.world, (Entity)null, this.posX, this.posY, this.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      ExplosionParticleFire explosion = new ExplosionParticleFire(
         this.world, (Entity)null, this.posX, this.posY, this.posZ, f
      );
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      this.portal();
   }

   private void portal() {
      if (!this.world.isRemote) {
         int rand = this.world.rand.nextInt(2);
         System.out.println(rand);
         if (rand == 0) {
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 2.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
         } else {
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 2),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 2),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 2),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 2),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 2),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.OBSIDIAN.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z),
                  2
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX + 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ - 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 2),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 4, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 1, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 2, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
            this.world
               .setBlockState(
                  new BlockPos(this.posX - 1.0, (int)this.posY + TooMuchTNT.FloatingIslandHeight + 3, (int)this.posZ + 1),
                  Blocks.AIR.getDefaultState()
               );
         }
      }
   }

   private void ghastScream() {
      LegacySounds.playSoundEffect(this.world, this.posX, this.posY, this.posZ, "mob.ghast.scream", 6.0F, 1.0F);
   }

   @Override
   protected void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
      par1NBTTagCompound.setByte("Fuse", (byte)this.fuse);
   }

   @Override
   protected void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
      this.fuse = par1NBTTagCompound.getByte("Fuse");
   }

   @SideOnly(Side.CLIENT)
   public float getShadowSize() {
      return 0.0F;
   }

   public EntityLivingBase getTntPlacedBy() {
      return this.tntPlacedBy;
   }
}
