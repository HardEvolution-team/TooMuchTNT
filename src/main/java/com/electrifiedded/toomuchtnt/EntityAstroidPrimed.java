package com.electrifiedded.toomuchtnt;

import net.minecraft.entity.MoverType;
import com.electrifiedded.archaiclib.legacy.sound.LegacySounds;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityAstroidPrimed extends Entity {
   public boolean sand1;
   public boolean sand2;
   public int fuse = TooMuchTNT.SandFirework2fuse;
   private EntityLivingBase tntPlacedBy;

   public EntityAstroidPrimed(World par1World) {
      super(par1World);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      this.fallDistance = this.height / 2.0F;
   }

   public EntityAstroidPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * Math.PI * 2.0);
      this.motionX = -((float)Math.sin(f)) * 2.0F * Math.random();
      this.motionY = Math.abs(1.0 * Math.random()) + Math.abs(Math.random() * 1.5) + 0.3;
      this.motionZ = -((float)Math.cos(f)) * 2.0F * Math.random();
      this.fuse = TooMuchTNT.SandFirework2fuse;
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
      this.motionY -= 0.02;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.98F;
      this.motionY *= 0.98F;
      this.motionZ *= 0.98F;
      if (this.onGround) {
         this.motionX *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY *= -0.5;
      }

      if (!this.world.isRemote) {
         if (this.onGround) {
            this.world
               .setBlockState(new BlockPos(this.posX, this.posY - 1.0, this.posZ), TooMuchTNT.Meteorite.getDefaultState());
            if (this.rand.nextInt(15) == 0) {
               LegacySounds.playSoundEffect(this.world, 
                     this.posX,
                     this.posY,
                     this.posZ,
                     "random.explode",
                     4.0F,
                     (1.0F + (this.world.rand.nextFloat() - this.world.rand.nextFloat()) * 0.2F) * 0.7F
                  );
            }

            this.setDead();
         }

         if (this.collided) {
            this.world
               .setBlockState(new BlockPos(this.posX, this.posY - 1.0, this.posZ), TooMuchTNT.Meteorite.getDefaultState());
            if (this.rand.nextInt(15) == 0) {
               LegacySounds.playSoundEffect(this.world, 
                     this.posX,
                     this.posY,
                     this.posZ,
                     "random.explode",
                     4.0F,
                     (1.0F + (this.world.rand.nextFloat() - this.world.rand.nextFloat()) * 0.2F) * 0.7F
                  );
            }

            this.setDead();
         }
      }

      if (this.fuse-- <= 0) {
         this.setDead();
      } else {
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
