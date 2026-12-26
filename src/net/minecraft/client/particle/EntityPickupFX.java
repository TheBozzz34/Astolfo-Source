package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityPickupFX extends EntityFX {
   private Entity item;
   private Entity target;
   private int age;
   private int maxAge;
   private float yOffset;
   private RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();

   public EntityPickupFX(World worldIn, Entity entity, Entity entity2, float f) {
      super(worldIn, entity.posX, entity.posY, entity.posZ, entity.motionX, entity.motionY, entity.motionZ);
      this.item = entity;
      this.target = entity2;
      this.maxAge = 3;
      this.yOffset = f;
   }

   @Override
   public void renderParticle(
      WorldRenderer worldRendererIn,
      Entity entityIn,
      float partialTicks,
      float rotationX,
      float rotationZ,
      float rotationYZ,
      float rotationXY,
      float rotationXZ
   ) {
      float f = (this.age + partialTicks) / this.maxAge;
      f *= f;
      double d = this.item.posX;
      double e = this.item.posY;
      double d2 = this.item.posZ;
      double d3 = this.target.lastTickPosX + (this.target.posX - this.target.lastTickPosX) * partialTicks;
      double d4 = this.target.lastTickPosY + (this.target.posY - this.target.lastTickPosY) * partialTicks + this.yOffset;
      double d5 = this.target.lastTickPosZ + (this.target.posZ - this.target.lastTickPosZ) * partialTicks;
      double d6 = d + (d3 - d) * f;
      double d7 = e + (d4 - e) * f;
      double d8 = d2 + (d5 - d2) * f;
      int i = this.getBrightnessForRender(partialTicks);
      int j = i % 65536;
      int k = i / 65536;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j / 1.0F, k / 1.0F);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      d6 -= interpPosX;
      d7 -= interpPosY;
      d8 -= interpPosZ;
      this.renderManager.renderEntityWithPosYaw(this.item, (float)d6, (float)d7, (float)d8, this.item.rotationYaw, partialTicks);
   }

   @Override
   public void onUpdate() {
      this.age++;
      if (this.age == this.maxAge) {
         this.setDead();
      }
   }

   @Override
   public int getFXLayer() {
      return 3;
   }
}
