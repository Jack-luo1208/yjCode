package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class s8 {
    public static OnBackInvokedDispatcher a(Activity activity) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        return onBackInvokedDispatcher;
    }

    public static OnBackInvokedCallback b(Object obj, z8 z8Var) {
        Objects.requireNonNull(z8Var);
        r8 r8Var = new r8(0, z8Var);
        t1.i(obj).registerOnBackInvokedCallback(1000000, r8Var);
        return r8Var;
    }

    public static void c(Object obj, Object obj2) {
        t1.i(obj).unregisterOnBackInvokedCallback(t1.e(obj2));
    }
}
