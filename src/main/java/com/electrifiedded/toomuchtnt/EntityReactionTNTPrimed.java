package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityReactionTNTPrimed extends Entity {
   public int fuse = TooMuchTNT.ReactionTNTfuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionReactionTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionReactionTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionReactionTNT explosion = new ExplosionReactionTNT(this.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityReactionTNTPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityReactionTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 0.02F;
      this.motionY = 0.2F;
      this.motionZ = -((float)Math.cos(f)) * 0.02F;
      this.fuse = TooMuchTNT.ReactionTNTfuse;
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
         this.motionY *= 0.0;
      }

      if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 99) {
         this.motionX *= 0.0;
         this.motionY += 0.03399999910593033;
         this.motionZ *= 0.0;
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 100) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 103) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 106) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 109) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 112) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 115) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 118) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 121) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 124) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 127) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 130) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 133) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 136) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 139) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 142) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 145) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 148) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 151) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 154) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 157) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 160) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 163) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 166) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 169) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 172) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 175) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 178) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 181) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 184) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 187) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 190) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 193) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 196) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 199) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 202) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 205) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 208) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 211) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 214) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 217) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 220) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 223) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 226) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 229) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 231) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 234) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 237) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 240) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 243) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 246) {
         this.explode();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 100) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 103) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 106) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 109) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 112) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 115) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 118) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 121) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 124) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 127) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 130) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 133) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 136) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 139) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 142) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 145) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 148) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 151) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 154) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 157) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 160) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 163) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 166) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 169) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 172) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 175) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 178) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 181) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 184) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 187) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 190) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 193) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 196) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 199) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 202) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 205) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 208) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 211) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 214) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 217) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 220) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 223) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 226) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 229) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 231) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 234) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 237) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 240) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 243) {
         this.explode1();
      }

      if (this.fuse == TooMuchTNT.ReactionTNTfuse - 246) {
         this.explode1();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         if (this.fuse <= TooMuchTNT.ReactionTNTfuse && this.fuse >= TooMuchTNT.ReactionTNTfuse - 5) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 5 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 10) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.1, this.posZ + 0.2, 0.5, 2.0, 2.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 10 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 15) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 15 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 20) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.3, this.posZ - 0.2, 0.5, 2.0, 2.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 20 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 25) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.0, this.posZ - 0.2, 1.0, 5.0, 0.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 25 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 30) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.3, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 30 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 35) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX, this.posY + 1.1, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 35 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 40) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX + 0.2, this.posY + 1.1, this.posZ + 0.2, 0.5, 2.0, 2.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 40 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 45) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 45 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 50) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.3, this.posZ - 0.4, 0.2, 0.5, 0.2, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 50 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 55) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.1, this.posZ - 0.2, 1.0, 5.0, 0.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 55 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 60) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.1, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 60 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 65) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX + 0.2, this.posY + 1.0, this.posZ, 0.2, 0.5, 0.2, new int[0]);
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 65 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 70) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.1, this.posZ + 0.4, 1.0, 5.0, 0.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 70 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 75) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.0, this.posZ - 0.1, 0.5, 2.0, 2.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 75 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 80) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX + 0.4, this.posY + 1.1, this.posZ - 0.4, 0.2, 0.5, 0.2, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 80 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 85) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX - 0.4, this.posY + 1.0, this.posZ - 0.2, 0.5, 2.0, 2.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 85 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 90) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.3, this.posZ + 0.2, 1.0, 5.0, 0.0, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 90 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 95) {
            this.world
               .spawnParticle(
                  EnumParticleTypes.REDSTONE, this.posX - 0.2, this.posY + 1.1, this.posZ - 0.2, 0.2, 0.5, 0.2, new int[0]
               );
         }

         if (this.fuse <= TooMuchTNT.ReactionTNTfuse - 95 && this.fuse >= TooMuchTNT.ReactionTNTfuse - 100) {
            this.world
               .spawnParticle(EnumParticleTypes.REDSTONE, this.posX - 0.3, this.posY + 1.3, this.posZ, 0.5, 2.0, 2.0, new int[0]);
         }
      }
   }

   private void explode() {
      double x = 30.0 * (-((float)Math.sin((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double y = 30.0 * (-((float)Math.tan((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double z = 30.0 * (-((float)Math.cos((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double x2 = this.posX + x;
      double y2 = this.posY + y;
      double z2 = this.posZ + z;
      float f = TooMuchTNT.ReactionTNTsize;
      if (!this.world.isRemote) {
         this.createExplosion(this, x2, y2, z2, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(this.world, (Entity)null, x2, y2, z2, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   private void explode1() {
      double x = 30.0 * (-((float)Math.sin((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double y = 30.0 * (-((float)Math.tan((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double z = 30.0 * (-((float)Math.cos((float)(Math.random() * Math.PI * 2.0))) * Math.random());
      double x2 = this.posX + x;
      double y2 = this.posY + y;
      double z2 = this.posZ + z;
      float f = TooMuchTNT.ReactionTNTsize;
      if (!this.world.isRemote) {
         this.createExplosion(this, x2, y2, z2, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(this.world, (Entity)null, x2, y2, z2, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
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
