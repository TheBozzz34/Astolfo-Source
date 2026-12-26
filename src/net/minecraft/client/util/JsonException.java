package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class JsonException extends IOException {
   private final List<JsonException.Entry> entries = Lists.newArrayList();
   private final String exceptionMessage;

   public JsonException(String message) {
      this.entries.add(new JsonException.Entry());
      this.exceptionMessage = message;
   }

   public JsonException(String message, Throwable cause) {
      super(cause);
      this.entries.add(new JsonException.Entry());
      this.exceptionMessage = message;
   }

   public void prependJsonKey(String string) {
      this.entries.get(0).addJsonKey(string);
   }

   public void setFilenameAndFlush(String string) {
      this.entries.get(0).filename = string;
      this.entries.add(0, new JsonException.Entry());
   }

   @Override
   public String getMessage() {
      return "Invalid " + this.entries.get(this.entries.size() - 1).toString() + ": " + this.exceptionMessage;
   }

   public static JsonException forException(Exception exception) {
      if (exception instanceof JsonException) {
         return (JsonException)exception;
      }

      String string = exception.getMessage();
      if (exception instanceof FileNotFoundException) {
         string = "File not found";
      }

      return new JsonException(string, exception);
   }

   public static class Entry {
      private String filename = null;
      private final List<String> jsonKeys = Lists.newArrayList();

      public Entry() {
      }

      private void addJsonKey(String string) {
         this.jsonKeys.add(0, string);
      }

      public String getJsonKeys() {
         return StringUtils.join(this.jsonKeys, "->");
      }

      @Override
      public String toString() {
         return this.filename != null
            ? (!this.jsonKeys.isEmpty() ? this.filename + " " + this.getJsonKeys() : this.filename)
            : (!this.jsonKeys.isEmpty() ? "(Unknown file) " + this.getJsonKeys() : "(Unknown file)");
      }
   }
}
