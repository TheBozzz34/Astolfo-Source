package net.minecraft.stats;

import net.minecraft.item.Item;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.util.IChatComponent;

public class StatCrafting extends StatBase {
   private final Item item;

   public StatCrafting(String string, String string2, IChatComponent statNameIn, Item item) {
      super(string + string2, statNameIn);
      this.item = item;
      int i = Item.getIdFromItem(item);
      if (i != 0) {
         IScoreObjectiveCriteria.INSTANCES.put(string + i, this.getCriteria());
      }
   }

   public Item getItem() {
      return this.item;
   }
}
