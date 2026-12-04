package defpackage;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ed3 {
    public final wk0 a;
    public final Class b;
    public final Map c;
    public final String d;
    public final Function1 e;
    public final tm f;
    public final Function1 g;
    public final List h;
    public final List i;

    public ed3(wk0 wk0Var, Class cls, LinkedHashMap linkedHashMap, String str, y63 y63Var, tm tmVar, y63 y63Var2, List list) {
        linkedHashMap.getClass();
        str.getClass();
        this.a = wk0Var;
        this.b = cls;
        this.c = linkedHashMap;
        this.d = str;
        this.e = y63Var;
        this.f = tmVar;
        this.g = y63Var2;
        this.h = list;
        this.i = us.G0(linkedHashMap.keySet());
    }

    public static void a(View view, CodedException codedException) {
        NativeModulesProxy B;
        di1 di1Var;
        view.getClass();
        Context context = view.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (B = wu1.B(reactContext)) == null || (di1Var = (di1) B.getKotlinInteropModuleRegistry().a.n.getValue()) == null) {
            return;
        }
        di1Var.a(bi1.Error, String.valueOf(codedException.getMessage()), codedException);
    }
}
