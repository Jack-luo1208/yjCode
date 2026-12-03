package defpackage;

import android.view.View;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p01 implements au1, LifecycleEventListener {
    public static boolean k;
    public static boolean l;
    public static final p01 h = new p01();
    public static final HashSet i = new HashSet();
    public static WeakReference j = new WeakReference(null);
    public static final boolean m = true;

    @Override // defpackage.au1
    public final wh3 c(View view, wh3 wh3Var) {
        view.getClass();
        wh3 k2 = m ? tc3.k(view, wh3Var) : wh3Var;
        Iterator it = i.iterator();
        while (it.hasNext()) {
            k2 = ((au1) it.next()).c(view, wh3Var);
            k2.getClass();
        }
        return k2;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        View view = (View) j.get();
        if (k && view != null) {
            WeakHashMap weakHashMap = tc3.a;
            lc3.c(view, null);
            k = false;
            j.clear();
        }
        l = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
    }
}
