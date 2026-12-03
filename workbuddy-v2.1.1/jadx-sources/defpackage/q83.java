package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q83 {
    public static LinkedHashMap a(List list, Map map, Map map2) {
        list.getClass();
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        Trace.beginSection(f00.p0("CreateUIManagerConstants"));
        try {
            if (!f73.L(map)) {
                map = null;
            }
            if (!f73.L(map2)) {
                map2 = null;
            }
            return aq1.J(list, map, map2);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public static WritableNativeMap b(ViewManager viewManager, Map map) {
        viewManager.getClass();
        map.getClass();
        ArrayList arrayList = new ArrayList();
        String name = viewManager.getName();
        name.getClass();
        arrayList.add("ViewManager: " + name.toString());
        arrayList.add("Lazy: " + Boolean.TRUE.toString());
        Trace.beginSection(f00.p0("UIManagerModule.getConstantsForViewManager".concat("")));
        try {
            if (!f73.L(map)) {
                map = null;
            }
            return Arguments.makeNativeMap(aq1.K(viewManager, null, map));
        } finally {
            Trace.endSection();
        }
    }
}
