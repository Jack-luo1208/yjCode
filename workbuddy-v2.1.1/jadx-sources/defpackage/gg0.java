package defpackage;

import expo.modules.ExpoModulesV2ModuleList;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gg0 {
    public static final gg0 a = new gg0();
    public static ReactRuntime b;

    public static List a() {
        Field field;
        Object newInstance;
        try {
            Object newInstance2 = ExpoModulesV2ModuleList.class.getConstructor(null).newInstance(null);
            newInstance2.getClass();
            List<Class> P = vs.P(new Class[0]);
            ArrayList arrayList = new ArrayList(ws.T(P));
            for (Class cls : P) {
                Field[] declaredFields = cls.getDeclaredFields();
                declaredFields.getClass();
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        field = null;
                        break;
                    }
                    field = declaredFields[i];
                    if (a21.h(field.getName(), "INSTANCE") && Modifier.isStatic(field.getModifiers())) {
                        break;
                    }
                    i++;
                }
                if (field != null) {
                    field.setAccessible(true);
                    newInstance = field.get(null);
                    newInstance.getClass();
                } else {
                    Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    newInstance = declaredConstructor.newInstance(null);
                    newInstance.getClass();
                }
                arrayList.add((Module) newInstance);
            }
            return arrayList;
        } catch (ClassNotFoundException unused) {
            return zc0.h;
        }
    }
}
