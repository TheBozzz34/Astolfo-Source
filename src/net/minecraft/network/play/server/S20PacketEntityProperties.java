package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S20PacketEntityProperties implements Packet<INetHandlerPlayClient> {
   private int entityId;
   private final List<S20PacketEntityProperties.Snapshot> snapshots = Lists.newArrayList();

   public S20PacketEntityProperties() {
   }

   public S20PacketEntityProperties(int entityIdIn, Collection<IAttributeInstance> collection) {
      this.entityId = entityIdIn;

      for (IAttributeInstance iAttributeInstance : collection) {
         this.snapshots
            .add(new S20PacketEntityProperties.Snapshot(iAttributeInstance.getAttribute().getAttributeUnlocalizedName(), iAttributeInstance.getBaseValue(), iAttributeInstance.getModifiers()));
      }
   }

   @Override
   public void readPacketData(PacketBuffer buf) throws IOException {
      this.entityId = buf.readVarIntFromBuffer();
      int i = buf.readInt();

      for (int j = 0; j < i; j++) {
         String string = buf.readStringFromBuffer(64);
         double d = buf.readDouble();
         ArrayList arrayList = Lists.newArrayList();
         int k = buf.readVarIntFromBuffer();

         for (int l = 0; l < k; l++) {
            UUID uuid = buf.readUuid();
            arrayList.add(new AttributeModifier(uuid, "Unknown synced attribute modifier", buf.readDouble(), buf.readByte()));
         }

         this.snapshots.add(new S20PacketEntityProperties.Snapshot(string, d, arrayList));
      }
   }

   @Override
   public void writePacketData(PacketBuffer buf) throws IOException {
      buf.writeVarIntToBuffer(this.entityId);
      buf.writeInt(this.snapshots.size());

      for (S20PacketEntityProperties.Snapshot snapshot : this.snapshots) {
         buf.writeString(snapshot.getName());
         buf.writeDouble(snapshot.getBaseValue());
         buf.writeVarIntToBuffer(snapshot.getModifiers().size());

         for (AttributeModifier attributeModifier : snapshot.getModifiers()) {
            buf.writeUuid(attributeModifier.getID());
            buf.writeDouble(attributeModifier.getAmount());
            buf.writeByte(attributeModifier.getOperation());
         }
      }
   }

   public void processPacket(INetHandlerPlayClient handler) {
      handler.handleEntityProperties(this);
   }

   public int getEntityId() {
      return this.entityId;
   }

   public List<S20PacketEntityProperties.Snapshot> getSnapshots() {
      return this.snapshots;
   }

   public class Snapshot {
      private final String name;
      private final double baseValue;
      private final Collection<AttributeModifier> modifiers;

      public Snapshot(String string, double d, Collection<AttributeModifier> collection) {
         this.name = string;
         this.baseValue = d;
         this.modifiers = collection;
      }

      public String getName() {
         return this.name;
      }

      public double getBaseValue() {
         return this.baseValue;
      }

      public Collection<AttributeModifier> getModifiers() {
         return this.modifiers;
      }
   }
}
