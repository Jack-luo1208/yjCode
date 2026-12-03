package defpackage;

import android.content.Context;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ex1 implements l11 {
    public final Context a;

    public ex1(Context context) {
        context.getClass();
        this.a = context;
        new LinkedList();
    }

    @Override // defpackage.l11
    public final List a() {
        return zk2.w(ex1.class);
    }

    @Override // defpackage.l11
    public final void b(bo1 bo1Var) {
        HashMap hashMap = bo1Var.a;
        if (((u83) hashMap.get(u83.class)) == null) {
            w82.r("Couldn't find implementation for ActivityProvider.");
            return;
        }
        u83 u83Var = (u83) hashMap.get(u83.class);
        u83Var.getClass();
        WeakReference weakReference = new WeakReference(this);
        WeakHashMap weakHashMap = u83Var.b;
        weakHashMap.put(this, new g11(1, weakReference));
        u83Var.a.addLifecycleEventListener((LifecycleEventListener) weakHashMap.get(this));
        this.a.getApplicationContext().getSharedPreferences("expo.modules.permissions.asked", 0).getClass();
    }
}
