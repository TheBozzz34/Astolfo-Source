package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;

public class S3BPacketScoreboardObjective implements Packet<INetHandlerPlayClient> {
   private String objectiveName;
   private String objectiveValue;
   private IScoreObjectiveCriteria.EnumRenderType type;
   private int action;

   public S3BPacketScoreboardObjective() {
   }

   public S3BPacketScoreboardObjective(ScoreObjective scoreObjective, int i) {
      this.objectiveName = scoreObjective.getName();
      this.objectiveValue = scoreObjective.getDisplayName();
      this.type = scoreObjective.getCriteria().getRenderType();
      this.action = i;
   }

   @Override
   public void readPacketData(PacketBuffer buf) throws IOException {
      this.objectiveName = buf.readStringFromBuffer(16);
      this.action = buf.readByte();
      if (this.action == 0 || this.action == 2) {
         this.objectiveValue = buf.readStringFromBuffer(32);
         this.type = IScoreObjectiveCriteria.EnumRenderType.getByName(buf.readStringFromBuffer(16));
      }
   }

   @Override
   public void writePacketData(PacketBuffer buf) throws IOException {
      buf.writeString(this.objectiveName);
      buf.writeByte(this.action);
      if (this.action == 0 || this.action == 2) {
         buf.writeString(this.objectiveValue);
         buf.writeString(this.type.getRenderType());
      }
   }

   public void processPacket(INetHandlerPlayClient handler) {
      handler.handleScoreboardObjective(this);
   }

   public String getObjectiveName() {
      return this.objectiveName;
   }

   public String getObjectiveValue() {
      return this.objectiveValue;
   }

   public int getAction() {
      return this.action;
   }

   public IScoreObjectiveCriteria.EnumRenderType getRenderType() {
      return this.type;
   }
}
