package androidx.lifecycle;

import android.os.Looper;
import defpackage.dt0;
import defpackage.ff1;
import defpackage.hf1;
import defpackage.i20;
import defpackage.if1;
import defpackage.jv1;
import defpackage.ka1;
import defpackage.kh0;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.ml2;
import defpackage.nf1;
import defpackage.of1;
import defpackage.pf1;
import defpackage.sb;
import defpackage.w82;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a {
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final AtomicReference a = new AtomicReference();
    public final boolean b = true;
    public kh0 c = new kh0();
    public if1 d = if1.i;
    public final ArrayList i = new ArrayList();

    public a(nf1 nf1Var) {
        this.e = new WeakReference(nf1Var);
    }

    public final void a(mf1 mf1Var) {
        lf1 reflectiveGenericLifecycleObserver;
        Object obj;
        nf1 nf1Var;
        c("addObserver");
        if1 if1Var = this.d;
        if1 if1Var2 = if1.h;
        if (if1Var != if1Var2) {
            if1Var2 = if1.i;
        }
        of1 of1Var = new of1();
        HashMap hashMap = pf1.a;
        boolean z = mf1Var instanceof lf1;
        boolean z2 = mf1Var instanceof i20;
        if (z && z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((i20) mf1Var, (lf1) mf1Var);
        } else if (z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((i20) mf1Var, null);
        } else if (z) {
            reflectiveGenericLifecycleObserver = (lf1) mf1Var;
        } else {
            Class<?> cls = mf1Var.getClass();
            if (pf1.b(cls) == 2) {
                Object obj2 = pf1.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    pf1.a((Constructor) list.get(0), mf1Var);
                    throw null;
                }
                int size = list.size();
                dt0[] dt0VarArr = new dt0[size];
                if (size > 0) {
                    pf1.a((Constructor) list.get(0), mf1Var);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(dt0VarArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(mf1Var);
            }
        }
        of1Var.b = reflectiveGenericLifecycleObserver;
        of1Var.a = if1Var2;
        kh0 kh0Var = this.c;
        ml2 c = kh0Var.c(mf1Var);
        if (c != null) {
            obj = c.i;
        } else {
            HashMap hashMap2 = kh0Var.l;
            ml2 ml2Var = new ml2(mf1Var, of1Var);
            kh0Var.k++;
            ml2 ml2Var2 = kh0Var.i;
            if (ml2Var2 == null) {
                kh0Var.h = ml2Var;
                kh0Var.i = ml2Var;
            } else {
                ml2Var2.j = ml2Var;
                ml2Var.k = ml2Var2;
                kh0Var.i = ml2Var;
            }
            hashMap2.put(mf1Var, ml2Var);
            obj = null;
        }
        if (((of1) obj) == null && (nf1Var = (nf1) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            if1 b = b(mf1Var);
            this.f++;
            while (of1Var.a.compareTo(b) < 0 && this.c.l.containsKey(mf1Var)) {
                if1 if1Var3 = of1Var.a;
                ArrayList arrayList = this.i;
                arrayList.add(if1Var3);
                ff1 ff1Var = hf1.Companion;
                if1 if1Var4 = of1Var.a;
                ff1Var.getClass();
                if1Var4.getClass();
                int ordinal = if1Var4.ordinal();
                hf1 hf1Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : hf1.ON_RESUME : hf1.ON_START : hf1.ON_CREATE;
                if (hf1Var == null) {
                    ka1.h("no event up from ", of1Var.a);
                    return;
                } else {
                    of1Var.a(nf1Var, hf1Var);
                    arrayList.remove(arrayList.size() - 1);
                    b = b(mf1Var);
                }
            }
            if (!z3) {
                g();
            }
            this.f--;
        }
    }

    public final if1 b(mf1 mf1Var) {
        of1 of1Var;
        HashMap hashMap = this.c.l;
        ml2 ml2Var = hashMap.containsKey(mf1Var) ? ((ml2) hashMap.get(mf1Var)).k : null;
        if1 if1Var = (ml2Var == null || (of1Var = (of1) ml2Var.i) == null) ? null : of1Var.a;
        ArrayList arrayList = this.i;
        if1 if1Var2 = arrayList.isEmpty() ? null : (if1) arrayList.get(arrayList.size() - 1);
        if1 if1Var3 = this.d;
        if1Var3.getClass();
        if (if1Var == null || if1Var.compareTo(if1Var3) >= 0) {
            if1Var = if1Var3;
        }
        return (if1Var2 == null || if1Var2.compareTo(if1Var) >= 0) ? if1Var : if1Var2;
    }

    public final void c(String str) {
        if (this.b) {
            sb.M0().f.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            w82.d(jv1.g("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(hf1 hf1Var) {
        hf1Var.getClass();
        c("handleLifecycleEvent");
        e(hf1Var.a());
    }

    public final void e(if1 if1Var) {
        if1 if1Var2 = this.d;
        if (if1Var2 == if1Var) {
            return;
        }
        if1 if1Var3 = if1.i;
        if1 if1Var4 = if1.h;
        if (if1Var2 == if1Var3 && if1Var == if1Var4) {
            StringBuilder sb = new StringBuilder("no event down from ");
            sb.append(this.d);
            Object obj = this.e.get();
            sb.append(" in component ");
            sb.append(obj);
            throw new IllegalStateException(sb.toString().toString());
        }
        this.d = if1Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        g();
        this.g = false;
        if (this.d == if1Var4) {
            this.c = new kh0();
        }
    }

    public final void f(mf1 mf1Var) {
        mf1Var.getClass();
        c("removeObserver");
        this.c.h(mf1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.h = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.a.g():void");
    }
}
