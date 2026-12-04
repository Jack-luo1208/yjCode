package defpackage;

import android.os.Bundle;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JavaScriptModuleObject;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o81 extends j81 {
    public final xn1 c;

    public o81(xn1 xn1Var, pe0 pe0Var, WeakReference weakReference) {
        super(pe0Var, weakReference);
        this.c = xn1Var;
    }

    public final void a(String str) {
        String[] strArr;
        tm tmVar = this.c.c.h;
        if (tmVar == null || (strArr = tmVar.a) == null || !mc.b0(str, strArr)) {
            ya.f(jv1.g("Unsupported event: ", str, "."));
        }
    }

    public final void b(String str, Map map) {
        xn1 xn1Var = this.c;
        xa xaVar = (xa) xn1Var.a.a.get();
        dj1 dj1Var = xaVar != null ? xaVar.b : null;
        if (dj1Var == null) {
            ya.i("The module wasn't created! You can't access the hosting runtime.");
            return;
        }
        JavaScriptModuleObject javaScriptModuleObject = xn1Var.d ? (JavaScriptModuleObject) xn1Var.e.getValue() : null;
        if (javaScriptModuleObject == null) {
            return;
        }
        try {
            JNIUtils.emitEvent(javaScriptModuleObject, dj1Var.d(), str, (Map<String, ? extends Object>) map);
        } catch (Exception e) {
            if (javaScriptModuleObject.a()) {
                throw e;
            }
        }
    }

    @Override // defpackage.j81, defpackage.oe0
    public final void c(Map map) {
        a("downloadProgress");
        b("downloadProgress", aq1.y0(map));
    }

    @Override // defpackage.j81, defpackage.pe0
    public final void d(String str, Bundle bundle) {
        a(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : bundle.keySet()) {
            linkedHashMap.put(str2, is1.f(2, bundle.get(str2)));
        }
        b(str, linkedHashMap);
    }
}
