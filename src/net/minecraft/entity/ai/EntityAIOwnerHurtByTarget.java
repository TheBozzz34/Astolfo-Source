package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAIOwnerHurtByTarget extends EntityAITarget {
   public EntityTameable theDefendingTameable;
   public EntityLivingBase theOwnerAttacker;
   private int timestamp;

   public EntityAIOwnerHurtByTarget(EntityTameable theDefendingTameableIn) {
      super(theDefendingTameableIn, false);
      this.theDefendingTameable = theDefendingTameableIn;
      this.setMutexBits(1);
   }

   @Override
   public boolean shouldExecute() {
      if (!this.theDefendingTameable.isTamed()) {
         return false;
      }

      EntityLivingBase entityLivingBase = this.theDefendingTameable.getOwner();
      if (entityLivingBase == null) {
         return false;
      }

      this.theOwnerAttacker = entityLivingBase.getAITarget();
      int i = entityLivingBase.getRevengeTimer();
      return i != this.timestamp
         && this.isSuitableTarget(this.theOwnerAttacker, false)
         && this.theDefendingTameable.shouldAttackEntity(this.theOwnerAttacker, entityLivingBase);
   }

   @Override
   public void startExecuting() {
      this.taskOwner.setAttackTarget(this.theOwnerAttacker);
      EntityLivingBase entityLivingBase = this.theDefendingTameable.getOwner();
      if (entityLivingBase != null) {
         this.timestamp = entityLivingBase.getRevengeTimer();
      }

      super.startExecuting();
   }
}
