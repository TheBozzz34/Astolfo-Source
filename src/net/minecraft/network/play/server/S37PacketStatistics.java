package net.minecraft.network.play.server;

import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;

public class S37PacketStatistics implements Packet<INetHandlerPlayClient> {
   private Map<StatBase, Integer> statisticMap;

   public S37PacketStatistics() {
   }

   public S37PacketStatistics(Map<StatBase, Integer> map) {
      this.statisticMap = map;
   }

   public void processPacket(INetHandlerPlayClient handler) {
      handler.handleStatistics(this);
   }

   @Override
   public void readPacketData(PacketBuffer buf) throws IOException {
      int i = buf.readVarIntFromBuffer();
      this.statisticMap = Maps.newHashMap();

      for (int j = 0; j < i; j++) {
         StatBase statBase = StatList.getOneShotStat(buf.readStringFromBuffer(32767));
         int k = buf.readVarIntFromBuffer();
         if (statBase != null) {
            this.statisticMap.put(statBase, k);
         }
      }
   }

   @Override
   public void writePacketData(PacketBuffer buf) throws IOException {
      buf.writeVarIntToBuffer(this.statisticMap.size());

      for (Entry entry : this.statisticMap.entrySet()) {
         buf.writeString(((StatBase)entry.getKey()).statId);
         buf.writeVarIntToBuffer((Integer)entry.getValue());
      }
   }

   public Map<StatBase, Integer> getStatisticMap() {
      return this.statisticMap;
   }
}
