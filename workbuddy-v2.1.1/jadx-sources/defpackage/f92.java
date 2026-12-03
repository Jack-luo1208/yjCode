package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class f92 implements UIConstantsProviderBinding.ConstantsForViewManagerProvider, UIConstantsProviderBinding.ConstantsProvider {
    public final /* synthetic */ ReactInstance a;
    public final /* synthetic */ HashMap b;

    public /* synthetic */ f92(ReactInstance reactInstance, HashMap hashMap) {
        this.a = reactInstance;
        this.b = hashMap;
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsProvider
    public NativeMap getConstants() {
        HashMap hashMap = this.b;
        int i = ReactInstance.h;
        l lVar = this.a.d;
        ArrayList arrayList = new ArrayList(((HashMap) lVar.s()).values());
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        Trace.beginSection(f00.p0("CreateUIManagerConstants"));
        try {
            LinkedHashMap J = aq1.J(arrayList, null, hashMap);
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            HashSet v = lVar.v();
            if (!v.isEmpty()) {
                J.put("ViewManagerNames", new ArrayList(v));
                J.put("LazyViewManagersEnabled", Boolean.TRUE);
            }
            return Arguments.makeNativeMap(J);
        } catch (Throwable th) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            throw th;
        }
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsForViewManagerProvider
    public NativeMap getConstantsForViewManager(String str) {
        HashMap hashMap = this.b;
        int i = ReactInstance.h;
        str.getClass();
        ViewManager w = this.a.d.w(str);
        if (w == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String name = w.getName();
        name.getClass();
        arrayList.add("ViewManager: " + name.toString());
        arrayList.add("Lazy: " + Boolean.TRUE.toString());
        Trace.beginSection(f00.p0("ReactInstance.getConstantsForViewManager".concat("")));
        try {
            return Arguments.makeNativeMap(aq1.K(w, null, hashMap));
        } finally {
            Trace.endSection();
        }
    }
}
