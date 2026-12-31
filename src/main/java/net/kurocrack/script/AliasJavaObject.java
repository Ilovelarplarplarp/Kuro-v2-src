package net.kurocrack.script;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.mozilla.javascript.NativeJavaMethod;
import org.mozilla.javascript.NativeJavaObject;
import org.mozilla.javascript.Scriptable;

public final class AliasJavaObject extends NativeJavaObject {
   public AliasJavaObject(Scriptable scriptable, Object object, Class<?> class_) {
      super(scriptable, object, class_);
   }

   public Object get(String string, Scriptable scriptable) {
      Object obj = ScriptAliases.resolve(this.javaObject == null ? null : this.javaObject.getClass(), string);
      if (obj instanceof String str) {
         return super.get(str, scriptable);
      } else {
         if (obj instanceof String[] strArr) {
            Object obj2 = this.buildOverload(strArr, string);
            if (obj2 != null) {
               return obj2;
            }
         }

         return super.get(string, scriptable);
      }
   }

   public boolean has(String string, Scriptable scriptable) {
      Object obj = ScriptAliases.resolve(this.javaObject == null ? null : this.javaObject.getClass(), string);
      if (obj instanceof String str) {
         return super.has(str, scriptable);
      } else {
         return obj instanceof String[] strArr && strArr.length > 0 ? true : super.has(string, scriptable);
      }
   }

   public Object buildOverload(String[] strings, String string) {
      try {
         Class cls = Class.forName("org.mozilla.javascript.MemberBox");
         Constructor constructor = cls.getDeclaredConstructor(Method.class);
         constructor.setAccessible(true);
         ArrayList list = new ArrayList();

         for (Method method : this.javaObject.getClass().getMethods()) {
            for (String str : strings) {
               if (method.getName().equals(str)) {
                  list.add(constructor.newInstance(method));
                  break;
               }
            }
         }

         if (list.isEmpty()) {
            return null;
         }

         Object obj = Array.newInstance(cls, list.size());

         for (int num = 0; num < list.size(); num++) {
            Array.set(obj, num, list.get(num));
         }

         Constructor constructor2 = NativeJavaMethod.class.getDeclaredConstructor(obj.getClass(), String.class);
         constructor2.setAccessible(true);
         return constructor2.newInstance(obj, string);
      } catch (Throwable err) {
         return null;
      }
   }
}
