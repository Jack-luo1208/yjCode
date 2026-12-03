package defpackage;

import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lm0 {
    public final synchronized Object get(String str) {
        str.getClass();
        if (!gy2.D0(str, "__expo_dynamic_extension__#", false)) {
            throw new hi0(13);
        }
        return FollyDynamicExtensionConverter.b.remove(Integer.valueOf(Integer.parseInt(str.substring(27))));
    }

    public final synchronized String put(Object obj) {
        int i;
        obj.getClass();
        i = FollyDynamicExtensionConverter.c;
        FollyDynamicExtensionConverter.c = i + 1;
        FollyDynamicExtensionConverter.b.put(Integer.valueOf(i), obj);
        return "__expo_dynamic_extension__#" + i;
    }
}
