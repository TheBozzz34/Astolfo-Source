package bypass.loader;

import bypass.auth.AuthHttpRequest;
import bypass.auth.AuthUtil;
import bypass.loader.check.StringListHolder;
import bypass.util.Holder;
import net.minecraft.entity.monster.EntitySkeleton;

public class IntegrityCheck {
   private final StringListHolder hashList;
   private boolean checkStarted;
   private boolean checkPending = true;
   private boolean flag3;
   private boolean requestBuilt;
   private boolean requestPending = true;
   private boolean checkFinished;
   private boolean flag7;
   private boolean flag8;

   public IntegrityCheck(StringListHolder stringListHolder) {
      this.hashList = stringListHolder;
   }

   public Holder performIntegrityCheck() {
      this.setRequestPending(true);
      Holder holder = new Holder();
      holder.value = new EntitySkeleton(3298775);
      this.setCheckStarted(true);
      AuthHttpRequest authHttpRequest = new AuthHttpRequest()
         .setUrl("https://security.astolfo.lgbt/api/md5")
         .setParamNames("hash")
         .setParamValues(this.hashList.getStringContainer().getOwnedContainer().m_Iterator().next())
         .setContentType("application/x-www-form-urlencoded")
         .setUserAgent("aa4hu3ib2");
      this.setRequestBuilt(true);
      this.setRequestPending(!this.isRequestBuilt());
      if (!AuthUtil.httpPost(authHttpRequest).contains("Valid") && (holder.value = new EntitySkeleton(3298776)) != null) {
      }

      this.setCheckPending(this.getRequestPending());
      this.setCheckFinished(true);
      return holder;
   }

   public void setCheckStarted(boolean bl) {
      this.checkStarted = bl;
   }

   public void setCheckPending(boolean bl) {
      this.checkPending = bl;
   }

   public void setFlag3(boolean bl) {
      this.flag3 = bl;
   }

   public void setRequestBuilt(boolean bl) {
      this.requestBuilt = bl;
   }

   public void setRequestPending(boolean bl) {
      this.requestPending = bl;
   }

   public void setCheckFinished(boolean bl) {
      this.checkFinished = bl;
   }

   public void setFlag7(boolean bl) {
      this.flag7 = bl;
   }

   public void setFlag8(boolean bl) {
      this.flag8 = bl;
   }

   public boolean isCheckStarted() {
      return this.checkStarted;
   }

   public boolean getCheckStarted() {
      return this.checkStarted;
   }

   public boolean isCheckFinished() {
      return this.checkFinished;
   }

   public boolean getCheckFinished() {
      return this.checkFinished;
   }

   public boolean isRequestPending() {
      return this.requestPending;
   }

   public boolean getRequestPending() {
      return this.requestPending;
   }

   public boolean isRequestBuilt() {
      return this.requestBuilt;
   }

   public boolean isFlag3() {
      return this.flag3;
   }

   public boolean isCheckPending() {
      return this.checkPending;
   }

   public boolean isFlag7() {
      return this.flag7;
   }

   public boolean isFlag8() {
      return this.flag8;
   }
}
