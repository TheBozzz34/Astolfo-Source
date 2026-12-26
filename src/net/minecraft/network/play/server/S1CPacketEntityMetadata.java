package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.entity.DataWatcher;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S1CPacketEntityMetadata implements Packet<INetHandlerPlayClient> {
   private int entityId;
   private List<DataWatcher.WatchableObject> dataManagerEntries;

   public S1CPacketEntityMetadata() {
   }

   public S1CPacketEntityMetadata(int entityIdIn, DataWatcher dataWatcher, boolean bl) {
      this.entityId = entityIdIn;
      if (bl) {
         this.dataManagerEntries = dataWatcher.getAllWatched();
      } else {
         this.dataManagerEntries = dataWatcher.getChanged();
      }
   }

   @Override
   public void readPacketData(PacketBuffer buf) throws IOException {
      this.entityId = buf.readVarIntFromBuffer();
      this.dataManagerEntries = DataWatcher.readWatchedListFromPacketBuffer(buf);
   }

   @Override
   public void writePacketData(PacketBuffer buf) throws IOException {
      buf.writeVarIntToBuffer(this.entityId);
      DataWatcher.writeWatchedListToPacketBuffer(this.dataManagerEntries, buf);
   }

   public void processPacket(INetHandlerPlayClient handler) {
      handler.handleEntityMetadata(this);
   }

   public List<DataWatcher.WatchableObject> getDataManagerEntries() {
      return this.dataManagerEntries;
   }

   public int getEntityId() {
      return this.entityId;
   }
}
