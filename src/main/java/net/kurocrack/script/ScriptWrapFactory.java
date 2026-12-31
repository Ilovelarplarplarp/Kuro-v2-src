package net.kurocrack.script;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.WrapFactory;

public final class ScriptWrapFactory extends WrapFactory {
   public Scriptable wrapAsJavaObject(Context context, Scriptable scriptable, Object object, Class<?> class_) {
      return (Scriptable)(object != null && object.getClass().getName().startsWith("kp.da.")
         ? new AliasJavaObject(scriptable, object, class_)
         : super.wrapAsJavaObject(context, scriptable, object, class_));
   }
}
