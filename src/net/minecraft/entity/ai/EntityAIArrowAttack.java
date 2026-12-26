package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.util.MathHelper;

public class EntityAIArrowAttack extends EntityAIBase {
   private final EntityLiving entityHost;
   private final IRangedAttackMob rangedAttackEntityHost;
   private EntityLivingBase attackTarget;
   private int rangedAttackTime = -1;
   private double entityMoveSpeed;
   private int seeTime;
   private int attackIntervalMin;
   private int maxRangedAttackTime;
   private float attackRadius;
   private float maxAttackDistance;

   public EntityAIArrowAttack(IRangedAttackMob attacker, double movespeed, int i, float f) {
      this(attacker, movespeed, i, i, f);
   }

   public EntityAIArrowAttack(IRangedAttackMob attacker, double movespeed, int i, int maxAttackTime, float maxAttackDistanceIn) {
      if (!(attacker instanceof EntityLivingBase)) {
         throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
      }

      this.rangedAttackEntityHost = attacker;
      this.entityHost = (EntityLiving)attacker;
      this.entityMoveSpeed = movespeed;
      this.attackIntervalMin = i;
      this.maxRangedAttackTime = maxAttackTime;
      this.attackRadius = maxAttackDistanceIn;
      this.maxAttackDistance = maxAttackDistanceIn * maxAttackDistanceIn;
      this.setMutexBits(3);
   }

   @Override
   public boolean shouldExecute() {
      EntityLivingBase entityLivingBase = this.entityHost.getAttackTarget();
      if (entityLivingBase == null) {
         return false;
      }

      this.attackTarget = entityLivingBase;
      return true;
   }

   @Override
   public boolean continueExecuting() {
      return this.shouldExecute() || !this.entityHost.getNavigator().noPath();
   }

   @Override
   public void resetTask() {
      this.attackTarget = null;
      this.seeTime = 0;
      this.rangedAttackTime = -1;
   }

   @Override
   public void updateTask() {
      double d = this.entityHost.getDistanceSq(this.attackTarget.posX, this.attackTarget.getEntityBoundingBox().minY, this.attackTarget.posZ);
      boolean bl = this.entityHost.getEntitySenses().canSee(this.attackTarget);
      if (bl) {
         this.seeTime++;
      } else {
         this.seeTime = 0;
      }

      if (d <= this.maxAttackDistance && this.seeTime >= 20) {
         this.entityHost.getNavigator().clearPathEntity();
      } else {
         this.entityHost.getNavigator().tryMoveToEntityLiving(this.attackTarget, this.entityMoveSpeed);
      }

      this.entityHost.getLookHelper().setLookPositionWithEntity(this.attackTarget, 30.0F, 30.0F);
      if (--this.rangedAttackTime == 0) {
         if (d > this.maxAttackDistance || !bl) {
            return;
         }

         float f = MathHelper.sqrt_double(d) / this.attackRadius;
         float g = MathHelper.clamp_float(f, 0.1F, 1.0F);
         this.rangedAttackEntityHost.attackEntityWithRangedAttack(this.attackTarget, g);
         this.rangedAttackTime = MathHelper.floor_float(f * (this.maxRangedAttackTime - this.attackIntervalMin) + this.attackIntervalMin);
      } else if (this.rangedAttackTime < 0) {
         float h = MathHelper.sqrt_double(d) / this.attackRadius;
         this.rangedAttackTime = MathHelper.floor_float(h * (this.maxRangedAttackTime - this.attackIntervalMin) + this.attackIntervalMin);
      }
   }
}
