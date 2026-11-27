package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityLightningTNTPrimed extends Entity {
   public int fuse = TooMuchTNT.LightningTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionLightningTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionLightningTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionLightningTNT explosion = new ExplosionLightningTNT(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      for (EntityPlayer entityplayer : this.world.playerEntities) {
         if (entityplayer.getDistanceSq(par2, par4, par6) < 4096.0) {
            ((EntityPlayerMP)entityplayer)
               .connection
               .sendPacket(
                  new SPacketExplosion(par2, par4, par6, par8, com.electrifiedded.archaiclib.world.BlastBatch.packetSample(explosion.affectedBlockPositions), (Vec3d)explosion.getPlayerKnockbackMap().get(entityplayer))
               );
         }
      }

      return explosion;
   }

   public EntityLightningTNTPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityLightningTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.LightningTNTfuse;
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

      this.Lightning4();
      this.Lightning4();
      this.Lightning4();
      this.Lightning4();
      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            this.explode1();
         }
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 1.5, 1.5, 0.8, new int[0]);
      }
   }

   private void explode() {
      int number = 20;
      double x = this.posX + this.world.rand.nextInt(number) - number / 2;
      double z = this.posZ + this.world.rand.nextInt(number) - number / 2;
      double y;
      if (this.world.getBlockState(new BlockPos(x, this.posY - 1.0, z)).isFullBlock()) {
         y = this.posY;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 2.0, z)).isFullBlock()) {
         y = this.posY - 1.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 3.0, z)).isFullBlock()) {
         y = this.posY - 2.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 4.0, z)).isFullBlock()) {
         y = this.posY - 3.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 5.0, z)).isFullBlock()) {
         y = this.posY - 4.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 6.0, z)).isFullBlock()) {
         y = this.posY - 5.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 7.0, z)).isFullBlock()) {
         y = this.posY - 6.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 8.0, z)).isFullBlock()) {
         y = this.posY - 7.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 9.0, z)).isFullBlock()) {
         y = this.posY - 8.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 10.0, z)).isFullBlock()) {
         y = this.posY - 9.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 11.0, z)).isFullBlock()) {
         y = this.posY - 10.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 12.0, z)).isFullBlock()) {
         y = this.posY - 11.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY - 13.0, z)).isFullBlock()) {
         y = this.posY - 12.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 1.0, z)).isFullBlock()) {
         y = this.posY;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 2.0, z)).isFullBlock()) {
         y = this.posY + 1.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 3.0, z)).isFullBlock()) {
         y = this.posY + 2.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 4.0, z)).isFullBlock()) {
         y = this.posY + 3.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 5.0, z)).isFullBlock()) {
         y = this.posY + 4.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 6.0, z)).isFullBlock()) {
         y = this.posY + 5.0;
      } else if (this.world.getBlockState(new BlockPos(x, this.posY + 7.0, z)).isFullBlock()) {
         y = this.posY + 6.0;
      } else {
         y = this.posY;
      }

      float f = TooMuchTNT.LightningTNTsize;
      this.createExplosion(this, x, y, z, f, true);
   }

   private void explode1() {
      float f = TooMuchTNT.LightningTNTsize + 4.0F;
      this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
   }

   public void Lightning4() {
      int randomFuse1 = this.world.rand.nextInt(TooMuchTNT.LightningTNTfuse - 80);
      int randomFuse2 = this.world.rand.nextInt(TooMuchTNT.LightningTNTfuse - 80);
      int randomFuse3 = this.world.rand.nextInt(TooMuchTNT.LightningTNTfuse - 80);
      int randomFuse4 = this.world.rand.nextInt(TooMuchTNT.LightningTNTfuse - 80);
      if (!this.world.isRemote && this.fuse == randomFuse1) {
         this.explode();
      }

      if (!this.world.isRemote && this.fuse == randomFuse2) {
         this.explode();
      }

      if (!this.world.isRemote && this.fuse == randomFuse3) {
         this.explode();
      }

      if (!this.world.isRemote && this.fuse == randomFuse4) {
         this.explode();
      }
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
