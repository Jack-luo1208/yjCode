package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.a;
import defpackage.vh2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class th2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, hf1 hf1Var) {
        a h;
        hf1Var.getClass();
        if (!(activity instanceof nf1) || (h = ((nf1) activity).h()) == null) {
            return;
        }
        h.d(hf1Var);
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            vh2.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new vh2.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new vh2(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
