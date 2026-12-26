package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class S27PacketExplosion implements Packet<INetHandlerPlayClient> {
   private double posX;
   private double posY;
   private double posZ;
   private float strength;
   private List<BlockPos> affectedBlockPositions;
   public float motionX;
   public float motionY;
   public float motionZ;

   public S27PacketExplosion() {
   }

   public S27PacketExplosion(double d, double y, double z, float strengthIn, List<BlockPos> affectedBlocksIn, Vec3 vec3) {
      this.posX = d;
      this.posY = y;
      this.posZ = z;
      this.strength = strengthIn;
      this.affectedBlockPositions = Lists.newArrayList(affectedBlocksIn);
      if (vec3 != null) {
         this.motionX = (float)vec3.xCoord;
         this.motionY = (float)vec3.yCoord;
         this.motionZ = (float)vec3.zCoord;
      }
   }

   @Override
   public void readPacketData(PacketBuffer buf) throws IOException {
      this.posX = buf.readFloat();
      this.posY = buf.readFloat();
      this.posZ = buf.readFloat();
      this.strength = buf.readFloat();
      int i = buf.readInt();
      this.affectedBlockPositions = Lists.newArrayListWithCapacity(i);
      int j = (int)this.posX;
      int k = (int)this.posY;
      int l = (int)this.posZ;

      for (int m = 0; m < i; m++) {
         int n = buf.readByte() + j;
         int i2 = buf.readByte() + k;
         int i3 = buf.readByte() + l;
         this.affectedBlockPositions.add(new BlockPos(n, i2, i3));
      }

      this.motionX = buf.readFloat();
      this.motionY = buf.readFloat();
      this.motionZ = buf.readFloat();
   }

   @Override
   public void writePacketData(PacketBuffer buf) throws IOException {
      buf.writeFloat((float)this.posX);
      buf.writeFloat((float)this.posY);
      buf.writeFloat((float)this.posZ);
      buf.writeFloat(this.strength);
      buf.writeInt(this.affectedBlockPositions.size());
      int i = (int)this.posX;
      int j = (int)this.posY;
      int k = (int)this.posZ;

      for (BlockPos blockPos : this.affectedBlockPositions) {
         int l = blockPos.getX() - i;
         int m = blockPos.getY() - j;
         int n = blockPos.getZ() - k;
         buf.writeByte(l);
         buf.writeByte(m);
         buf.writeByte(n);
      }

      buf.writeFloat(this.motionX);
      buf.writeFloat(this.motionY);
      buf.writeFloat(this.motionZ);
   }

   public void processPacket(INetHandlerPlayClient handler) {
      handler.handleExplosion(this);
   }

   public float getMotionX() {
      return this.motionX;
   }

   public float getMotionY() {
      return this.motionY;
   }

   public float getMotionZ() {
      return this.motionZ;
   }

   public double getX() {
      return this.posX;
   }

   public double getY() {
      return this.posY;
   }

   public double getZ() {
      return this.posZ;
   }

   public float getStrength() {
      return this.strength;
   }

   public List<BlockPos> getAffectedBlockPositions() {
      return this.affectedBlockPositions;
   }
}
