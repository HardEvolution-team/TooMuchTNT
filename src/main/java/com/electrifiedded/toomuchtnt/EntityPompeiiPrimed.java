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

public class EntityPompeiiPrimed extends Entity {
   public int fuse = TooMuchTNT.Pompeiifuse + 140;
   private EntityLivingBase tntPlacedBy;

   public ExplosionPompeii createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionPompeii newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionPompeii explosion = new ExplosionPompeii(this.world, par1Entity, par2, par4, par6, par8);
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

   public EntityPompeiiPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityPompeiiPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.Pompeiifuse + 140;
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
      if (this.fuse == 140) {
         this.Rock32();
      }

      if (this.fuse == 130) {
         this.Rock8();
      }

      if (this.fuse == 120) {
         this.Rock32();
      }

      if (this.fuse == 110) {
         this.Rock8();
      }

      if (this.fuse == 100) {
         this.Rock32();
      }

      if (this.fuse == 90) {
         this.Rock8();
      }

      if (this.fuse == 80) {
         this.Rock32();
      }

      if (this.fuse == 70) {
         this.Rock8();
      }

      if (this.fuse == 60) {
         this.Rock32();
      }

      if (this.fuse == 50) {
         this.Rock8();
      }

      if (this.fuse == 40) {
         this.Rock32();
      }

      if (this.fuse == 30) {
         this.Rock8();
      }

      if (this.fuse == 20) {
         this.Rock32();
      }

      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         if (!this.world.isRemote) {
            this.explode();
         }
      } else {
         this.world.spawnParticle(EnumParticleTypes.LAVA, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world.spawnParticle(EnumParticleTypes.LAVA, this.posX, this.posY + 1.4, this.posZ, 0.0, 0.0, 0.0, new int[0]);
         this.world.spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.2, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 1.0, this.posZ, 0.05, 0.1, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 1.0, this.posZ, -0.05, 0.1, 0.0, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.1, 0.05, new int[0]);
         this.world
            .spawnParticle(EnumParticleTypes.FLAME, this.posX, this.posY + 1.0, this.posZ, 0.0, 0.1, -0.05, new int[0]);
      }
   }

   private void explode() {
      float f = TooMuchTNT.Pompeiisize;
      float f1 = TooMuchTNT.PompeiiLavasize;
      this.createExplosion(this, this.posX, this.posY, this.posZ, f, true);
      ExplosionPompeiiLava explosion = new ExplosionPompeiiLava(
         this.world, (Entity)null, this.posX, this.posY + 5.0, this.posZ, f1
      );
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   public void Rock32() {
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      LegacySounds.playSoundEffect(this.world, 
            this.posX,
            this.posY,
            this.posZ,
            "random.explode",
            10.0F,
            (1.0F + (this.world.rand.nextFloat() - this.world.rand.nextFloat()) * 0.2F) * 0.7F
         );
      LegacySounds.playSoundEffect(this.world, 
            this.posX,
            this.posY,
            this.posZ,
            "random.fizz",
            20.0F,
            (1.0F + (this.world.rand.nextFloat() - this.world.rand.nextFloat()) * 0.2F) * 0.7F
         );
   }

   public void Rock8() {
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      LegacySounds.playSoundEffect(this.world, 
            this.posX,
            this.posY,
            this.posZ,
            "random.explode",
            4.0F,
            (1.0F + (this.world.rand.nextFloat() - this.world.rand.nextFloat()) * 0.2F) * 0.7F
         );
      LegacySounds.playSoundEffect(this.world, 
            this.posX,
            this.posY,
            this.posZ,
            "random.fizz",
            10.0F,
            (1.0F + (this.world.rand.nextFloat() - this.world.rand.nextFloat()) * 0.2F) * 0.7F
         );
   }

   public void Rock() {
      if (!this.world.isRemote) {
         EntityPompeiiRockPrimed entitytntprimed = new EntityPompeiiRockPrimed(
            this.world, this.posX, this.posY + 2.0, this.posZ, null
         );
         this.world.spawnEntity(entitytntprimed);
         float f = (float)(Math.random() * Math.PI * 2.0);
         entitytntprimed.motionX = -((float)Math.sin(f)) * 2.5F * (Math.random() + 0.25);
         entitytntprimed.motionY = Math.abs(4.0 * Math.random()) + 2.5;
         entitytntprimed.motionZ = -((float)Math.cos(f)) * 2.5F * (Math.random() + 0.25);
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
