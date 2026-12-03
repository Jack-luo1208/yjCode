package defpackage;

import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x42 {
    public static RNGestureHandlerModule a(int i) {
        Map map;
        Map map2;
        Map map3;
        map = RNGestureHandlerModule.modules;
        WeakReference weakReference = (WeakReference) map.get(Integer.valueOf(i));
        RNGestureHandlerModule rNGestureHandlerModule = weakReference != null ? (RNGestureHandlerModule) weakReference.get() : null;
        if (rNGestureHandlerModule == null) {
            map2 = RNGestureHandlerModule.modules;
            map2.remove(Integer.valueOf(i));
            map3 = RNGestureHandlerModule.registries;
            map3.remove(Integer.valueOf(i));
        }
        return rNGestureHandlerModule;
    }
}
