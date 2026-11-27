package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityMeteorDynamitePrimed extends Entity {
   public int fuse = TooMuchTNT.MeteorTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionMeteorDynamite createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionMeteorDynamite newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionMeteorDynamite explosion = new ExplosionMeteorDynamite(this.world, par1Entity, par2, par4, par6, par8);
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

   public EntityMeteorDynamitePrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(2.94F, 2.94F);
      this.fallDistance = this.height / 2.5F;
   }

   public EntityMeteorDynamitePrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.0;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.MeteorTNTfuse;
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
      this.motionY -= 0.17;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.0;
      this.motionY *= 0.98F;
      this.motionZ *= 0.0;
      if (this.onGround) {
         this.motionX *= 0.0;
         this.motionZ *= 0.0;
         this.motionY *= -1.5;
      }

      if (this.onGround) {
         this.setDead();
         float f = TooMuchTNT.MeteorDynamitesize;
         if (!this.world.isRemote) {
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
         }

         ExplosionParticleFire explosion = new ExplosionParticleFire(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse-- <= 0) {
         this.setDead();
      } else {
         this.world.spawnParticle(EnumParticleTypes.LAVA, this.posX, this.posY + 5.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX + 2.0, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX, this.posY + 2.0, this.posZ + 2.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX - 2.0, this.posY + 2.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX, this.posY + 3.0, this.posZ - 2.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX + 2.0, this.posY + 4.3, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX, this.posY + 1.0, this.posZ + 2.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX - 2.0, this.posY + 2.0, this.posZ + 1.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX + 1.0, this.posY + 3.5, this.posZ - 2.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX + 2.0, this.posY + 6.5, this.posZ + 2.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.LAVA, this.posX - 2.0, this.posY + 4.5, this.posZ - 2.0, 0.0, 0.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 5.0, this.posZ, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX + 1.0, this.posY + 5.0, this.posZ, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 5.0, this.posZ + 1.0, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX - 1.0, this.posY + 5.0, this.posZ, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 5.0, this.posZ - 1.0, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 1.0, this.posY + 5.0, this.posZ + 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 1.0, this.posY + 5.0, this.posZ + 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 1.0, this.posY + 5.0, this.posZ - 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 1.0, this.posY + 5.0, this.posZ - 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX + 2.0, this.posY + 5.0, this.posZ, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX - 2.0, this.posY + 5.0, this.posZ, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 5.0, this.posZ + 2.0, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 5.0, this.posZ - 2.0, 0.0, 1.0, 0.0, new int[0]);
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 1.0, this.posY + 5.0, this.posZ + 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX + 1.0, this.posY + 5.0, this.posZ - 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 1.0, this.posY + 5.0, this.posZ + 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(
               EnumParticleTypes.SMOKE_NORMAL, this.posX - 1.0, this.posY + 5.0, this.posZ - 1.0, 0.0, 1.0, 0.0, new int[0]
            );
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX + 0.5, this.posY + 5.0, this.posZ, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX + 2.0, this.posY + 1.0, this.posZ + 1.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX + 1.0, this.posY + 2.0, this.posZ + 2.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX - 2.0, this.posY + 2.0, this.posZ + 1.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 3.0, this.posZ - 2.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX + 2.0, this.posY + 4.3, this.posZ, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 1.0, this.posZ + 2.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX - 2.0, this.posY + 2.0, this.posZ + 1.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX + 1.0, this.posY - 0.5, this.posZ - 2.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX + 2.0, this.posY + 6.5, this.posZ + 1.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX - 2.0, this.posY - 1.0, this.posZ - 2.0, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.EXPLOSION_LARGE, this.posX, this.posY + 1.5, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.setFire(15);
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
