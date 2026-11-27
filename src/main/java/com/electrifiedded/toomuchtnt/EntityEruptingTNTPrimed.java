package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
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

public class EntityEruptingTNTPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;
   public boolean fuse1;
   public boolean fuse2;
   public boolean fuse3;
   public boolean fuse4;
   public boolean fuse5;
   public boolean fuse6;
   public boolean fuse7;
   public boolean fuse8;
   public boolean fuse9;
   public boolean fuse10;
   public boolean fuse11;
   public boolean fuse12;
   public boolean fuse13;
   public boolean fuse14;
   public boolean fuse15;
   public boolean fuse16;
   public boolean fuse17;
   public boolean fuse18;
   public boolean fuse19;
   public boolean fuse20;
   public boolean fuse21;
   public boolean fuse22;
   public boolean fuse23;
   public boolean fuse24;
   public boolean pickle = TooMuchTNT.EruptionTNTcollides;

   public ExplosionEruptingTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionEruptingTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionEruptingTNT explosion = new ExplosionEruptingTNT(this.world, par1Entity, par2, par4, par6, par8);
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

   public EntityEruptingTNTPrimed(World par1World) {
      super(par1World);
      this.fuse = TooMuchTNT.EruptingTNTfuse;
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityEruptingTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = 0.0;
      this.motionY = 0.0;
      this.motionZ = 0.0;
      this.fuse = TooMuchTNT.EruptingTNTfuse;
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
      this.motionY -= 0.05999999910593033;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      this.soundGroup(480);
      this.soundGroup(468);
      this.soundGroup(456);
      this.soundGroup(444);
      if (this.fuse1 && this.fuse <= 480 && this.fuse >= 478) {
         this.eruptJump();
      }

      if (this.fuse2 && this.fuse <= 478 && this.fuse >= 476) {
         this.eruptJump();
      }

      if (this.fuse3 && this.fuse <= 476 && this.fuse >= 474) {
         this.eruptJump();
      }

      if (this.fuse4 && this.fuse <= 474 && this.fuse >= 472) {
         this.eruptJump();
      }

      if (this.fuse5 && this.fuse <= 472 && this.fuse >= 470) {
         this.eruptJump();
      }

      if (this.fuse6 && this.fuse <= 470 && this.fuse >= 468) {
         this.eruptJump();
      }

      if (this.fuse7 && this.fuse <= 468 && this.fuse >= 466) {
         this.eruptJump();
      }

      if (this.fuse8 && this.fuse <= 466 && this.fuse >= 464) {
         this.eruptJump();
      }

      if (this.fuse9 && this.fuse <= 464 && this.fuse >= 462) {
         this.eruptJump();
      }

      if (this.fuse10 && this.fuse <= 462 && this.fuse >= 460) {
         this.eruptJump();
      }

      if (this.fuse11 && this.fuse <= 460 && this.fuse >= 458) {
         this.eruptJump();
      }

      if (this.fuse12 && this.fuse <= 458 && this.fuse >= 456) {
         this.eruptJump();
      }

      if (this.fuse13 && this.fuse <= 456 && this.fuse >= 454) {
         this.eruptJump();
      }

      if (this.fuse14 && this.fuse <= 454 && this.fuse >= 452) {
         this.eruptJump();
      }

      if (this.fuse15 && this.fuse <= 452 && this.fuse >= 450) {
         this.eruptJump();
      }

      if (this.fuse16 && this.fuse <= 450 && this.fuse >= 448) {
         this.eruptJump();
      }

      if (this.fuse17 && this.fuse <= 448 && this.fuse >= 446) {
         this.eruptJump();
      }

      if (this.fuse18 && this.fuse <= 446 && this.fuse >= 444) {
         this.eruptJump();
      }

      if (this.fuse19 && this.fuse <= 444 && this.fuse >= 442) {
         this.eruptJump();
      }

      if (this.fuse20 && this.fuse <= 442 && this.fuse >= 440) {
         this.eruptJump();
      }

      if (this.fuse21 && this.fuse <= 440 && this.fuse >= 438) {
         this.eruptJump();
      }

      if (this.fuse22 && this.fuse <= 438 && this.fuse >= 436) {
         this.eruptJump();
      }

      if (this.fuse23 && this.fuse <= 436 && this.fuse >= 434) {
         this.eruptJump();
      }

      if (this.fuse24 && this.fuse <= 434 && this.fuse >= 432) {
         this.eruptJump();
      }

      if (this.fuse1 && this.fuse <= 478) {
         this.explode();
      }

      if (this.fuse2 && this.fuse <= 476) {
         this.explode();
      }

      if (this.fuse3 && this.fuse <= 474) {
         this.explode();
      }

      if (this.fuse4 && this.fuse <= 472) {
         this.explode();
      }

      if (this.fuse5 && this.fuse <= 470) {
         this.explode();
      }

      if (this.fuse6 && this.fuse <= 468) {
         this.explode();
      }

      if (this.fuse7 && this.fuse <= 466) {
         this.explode();
      }

      if (this.fuse8 && this.fuse <= 464) {
         this.explode();
      }

      if (this.fuse9 && this.fuse <= 462) {
         this.explode();
      }

      if (this.fuse10 && this.fuse <= 460) {
         this.explode();
      }

      if (this.fuse11 && this.fuse <= 458) {
         this.explode();
      }

      if (this.fuse12 && this.fuse <= 456) {
         this.explode();
      }

      if (this.fuse13 && this.fuse <= 454) {
         this.explode();
      }

      if (this.fuse14 && this.fuse <= 452) {
         this.explode();
      }

      if (this.fuse15 && this.fuse <= 450) {
         this.explode();
      }

      if (this.fuse16 && this.fuse <= 448) {
         this.explode();
      }

      if (this.fuse17 && this.fuse <= 446) {
         this.explode();
      }

      if (this.fuse18 && this.fuse <= 444) {
         this.explode();
      }

      if (this.fuse19 && this.fuse <= 442) {
         this.explode();
      }

      if (this.fuse20 && this.fuse <= 440) {
         this.explode();
      }

      if (this.fuse21 && this.fuse <= 438) {
         this.explode();
      }

      if (this.fuse22 && this.fuse <= 436) {
         this.explode();
      }

      if (this.fuse23 && this.fuse <= 434) {
         this.explode();
      }

      if (this.fuse24 && this.fuse <= 432) {
         this.explode();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         float f = TooMuchTNT.EruptingTNTsize;
         if (!this.world.isRemote) {
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
         }

         ExplosionParticleFire explosion = new ExplosionParticleFire(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      } else {
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.5, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 1.0, this.posZ, 0.05, 0.1, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 1.0, this.posZ, -0.05, 0.1, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.1, 0.05, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.1, -0.05, new int[0]);
         this.setFire(15);
      }
   }

   private void explode() {
      if (this.collided) {
         this.setDead();
         float f = TooMuchTNT.EruptingTNTsize;
         if (!this.world.isRemote) {
            this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
         }

         ExplosionParticleFire explosion = new ExplosionParticleFire(
            this.world, (Entity)null, this.posX, this.posY, this.posZ, f
         );
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }
   }

   private void eruptJump() {
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.12F;
      this.motionY = TooMuchTNT.EruptingTNTjumpHeight;
      this.motionZ = -((float)Math.cos(f)) * 0.12F;
   }

   private void soundGroup(int i) {
      if (this.fuse == i) {
         this.sound();
      }

      if (this.fuse == i - 2) {
         this.sound();
      }

      if (this.fuse == i - 4) {
         this.sound();
      }

      if (this.fuse == i - 6) {
         this.sound();
      }

      if (this.fuse == i - 8) {
         this.sound();
      }

      if (this.fuse == i - 10) {
         this.sound();
      }
   }

   private void sound() {
      LegacySounds.playSoundAtEntity(this.world, this, "random.explode", 0.2F, 1.0F);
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
