package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.renderer.GlStateManager;

public class ItemCameraTransforms {
   public static final ItemCameraTransforms DEFAULT = new ItemCameraTransforms();
   public static float offsetTranslateX = 0.0F;
   public static float offsetTranslateY = 0.0F;
   public static float offsetTranslateZ = 0.0F;
   public static float offsetRotationX = 0.0F;
   public static float offsetRotationY = 0.0F;
   public static float offsetRotationZ = 0.0F;
   public static float offsetScaleX = 0.0F;
   public static float offsetScaleY = 0.0F;
   public static float offsetScaleZ = 0.0F;
   public final ItemTransformVec3f thirdPerson;
   public final ItemTransformVec3f firstPerson;
   public final ItemTransformVec3f head;
   public final ItemTransformVec3f gui;
   public final ItemTransformVec3f ground;
   public final ItemTransformVec3f fixed;

   private ItemCameraTransforms() {
      this(
         ItemTransformVec3f.DEFAULT,
         ItemTransformVec3f.DEFAULT,
         ItemTransformVec3f.DEFAULT,
         ItemTransformVec3f.DEFAULT,
         ItemTransformVec3f.DEFAULT,
         ItemTransformVec3f.DEFAULT
      );
   }

   public ItemCameraTransforms(ItemCameraTransforms transforms) {
      this.thirdPerson = transforms.thirdPerson;
      this.firstPerson = transforms.firstPerson;
      this.head = transforms.head;
      this.gui = transforms.gui;
      this.ground = transforms.ground;
      this.fixed = transforms.fixed;
   }

   public ItemCameraTransforms(
      ItemTransformVec3f thirdPersonIn,
      ItemTransformVec3f firstPersonIn,
      ItemTransformVec3f headIn,
      ItemTransformVec3f guiIn,
      ItemTransformVec3f groundIn,
      ItemTransformVec3f fixedIn
   ) {
      this.thirdPerson = thirdPersonIn;
      this.firstPerson = firstPersonIn;
      this.head = headIn;
      this.gui = guiIn;
      this.ground = groundIn;
      this.fixed = fixedIn;
   }

   public void applyTransform(ItemCameraTransforms.TransformType typeIn) {
      ItemTransformVec3f itemTransformVec3f = this.getTransform(typeIn);
      if (itemTransformVec3f != ItemTransformVec3f.DEFAULT) {
         GlStateManager.translate(itemTransformVec3f.translation.x + offsetTranslateX, itemTransformVec3f.translation.y + offsetTranslateY, itemTransformVec3f.translation.z + offsetTranslateZ);
         GlStateManager.rotate(itemTransformVec3f.rotation.y + offsetRotationY, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(itemTransformVec3f.rotation.x + offsetRotationX, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(itemTransformVec3f.rotation.z + offsetRotationZ, 0.0F, 0.0F, 1.0F);
         GlStateManager.scale(itemTransformVec3f.scale.x + offsetScaleX, itemTransformVec3f.scale.y + offsetScaleY, itemTransformVec3f.scale.z + offsetScaleZ);
      }
   }

   public ItemTransformVec3f getTransform(ItemCameraTransforms.TransformType typeIn) {
      switch (typeIn) {
         case THIRD_PERSON:
            return this.thirdPerson;
         case FIRST_PERSON:
            return this.firstPerson;
         case HEAD:
            return this.head;
         case GUI:
            return this.gui;
         case GROUND:
            return this.ground;
         case FIXED:
            return this.fixed;
         default:
            return ItemTransformVec3f.DEFAULT;
      }
   }

   public boolean hasCustomTransform(ItemCameraTransforms.TransformType typeIn) {
      return !this.getTransform(typeIn).equals(ItemTransformVec3f.DEFAULT);
   }

   public static class Deserializer implements JsonDeserializer<ItemCameraTransforms> {
      public ItemCameraTransforms deserialize(JsonElement jsonElement, Type type2, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
         JsonObject jsonObject = jsonElement.getAsJsonObject();
         ItemTransformVec3f itemTransformVec3f = this.getTransform(jsonDeserializationContext, jsonObject, "thirdperson");
         ItemTransformVec3f itemTransformVec3f2 = this.getTransform(jsonDeserializationContext, jsonObject, "firstperson");
         ItemTransformVec3f itemTransformVec3f3 = this.getTransform(jsonDeserializationContext, jsonObject, "head");
         ItemTransformVec3f itemTransformVec3f4 = this.getTransform(jsonDeserializationContext, jsonObject, "gui");
         ItemTransformVec3f itemTransformVec3f5 = this.getTransform(jsonDeserializationContext, jsonObject, "ground");
         ItemTransformVec3f itemTransformVec3f6 = this.getTransform(jsonDeserializationContext, jsonObject, "fixed");
         return new ItemCameraTransforms(itemTransformVec3f, itemTransformVec3f2, itemTransformVec3f3, itemTransformVec3f4, itemTransformVec3f5, itemTransformVec3f6);
      }

      private ItemTransformVec3f getTransform(JsonDeserializationContext jsonDeserializationContext, JsonObject jsonObject, String string) {
         return jsonObject.has(string) ? jsonDeserializationContext.deserialize(jsonObject.get(string), ItemTransformVec3f.class) : ItemTransformVec3f.DEFAULT;
      }
   }

   public enum TransformType {
      NONE,
      THIRD_PERSON,
      FIRST_PERSON,
      HEAD,
      GUI,
      GROUND,
      FIXED;
   }
}
