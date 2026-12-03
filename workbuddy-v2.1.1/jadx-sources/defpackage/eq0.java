package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class eq0 {
    public static final dq0 a = dq0.a;

    public static dq0 a(dp0 dp0Var) {
        while (dp0Var != null) {
            if (dp0Var.t()) {
                dp0Var.p();
            }
            dp0Var = dp0Var.D;
        }
        return a;
    }

    public static void b(xe3 xe3Var) {
        if (up0.L(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(xe3Var.h.getClass().getName()), xe3Var);
        }
    }

    public static final void c(dp0 dp0Var, String str) {
        dp0Var.getClass();
        str.getClass();
        b(new bq0(dp0Var, "Attempting to reuse fragment " + dp0Var + " with previous ID " + str));
        a(dp0Var).getClass();
    }
}
