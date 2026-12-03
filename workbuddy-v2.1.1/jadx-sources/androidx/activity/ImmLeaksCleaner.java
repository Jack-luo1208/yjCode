package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import defpackage.hf1;
import defpackage.lf1;
import defpackage.nf1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements lf1 {
    public static int h;

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        if (hf1Var != hf1.ON_DESTROY) {
            return;
        }
        if (h == 0) {
            try {
                h = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                h = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (h == 1) {
            throw null;
        }
    }
}
