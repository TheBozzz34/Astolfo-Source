package net.minecraft.util;

public class Vec4b {
   private byte type;
   private byte x;
   private byte y;
   private byte rotation;

   public Vec4b(byte b, byte b2, byte b3, byte b4) {
      this.type = b;
      this.x = b2;
      this.y = b3;
      this.rotation = b4;
   }

   public Vec4b(Vec4b vec4b) {
      this.type = vec4b.type;
      this.x = vec4b.x;
      this.y = vec4b.y;
      this.rotation = vec4b.rotation;
   }

   public byte getImage() {
      return this.type;
   }

   public byte getX() {
      return this.x;
   }

   public byte getY() {
      return this.y;
   }

   public byte getRotation() {
      return this.rotation;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof Vec4b)) {
         return false;
      }

      Vec4b vec4b = (Vec4b)object;
      return this.type != vec4b.type ? false : (this.rotation != vec4b.rotation ? false : (this.x != vec4b.x ? false : this.y == vec4b.y));
   }

   @Override
   public int hashCode() {
      int i = this.type;
      i = 31 * i + this.x;
      i = 31 * i + this.y;
      return 31 * i + this.rotation;
   }
}
