package defpackage;

import android.os.Trace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ao1 implements Iterable, n81 {
    public final WeakReference h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final ArrayList j = new ArrayList();
    public boolean k;

    public ao1(WeakReference weakReference) {
        this.h = weakReference;
    }

    public static ed3 k(xn1 xn1Var, Class cls) {
        Object obj;
        xn1Var.getClass();
        Iterator it = xn1Var.c.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ed3) obj).b.equals(cls)) {
                break;
            }
        }
        return (ed3) obj;
    }

    public final boolean c(af0 af0Var, Object obj, zt1 zt1Var) {
        synchronized (this) {
            if (this.k) {
                return false;
            }
            this.j.add(new zn1(af0Var, obj, zt1Var));
            return true;
        }
    }

    public final xn1 h(String str) {
        str.getClass();
        return (xn1) this.i.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.i.values().iterator();
    }

    public final void l(af0 af0Var) {
        if (c(af0Var, null, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((xn1) it.next()).d(af0Var);
        }
    }

    public final void m() {
        Object obj;
        Iterator it = iterator();
        while (it.hasNext()) {
            ((xn1) it.next()).d(af0.h);
        }
        p();
        synchronized (this) {
            this.k = true;
        }
        synchronized (this) {
            try {
                Iterator it2 = this.j.iterator();
                while (it2.hasNext()) {
                    zn1 zn1Var = (zn1) it2.next();
                    Iterator it3 = iterator();
                    while (it3.hasNext()) {
                        xn1 xn1Var = (xn1) it3.next();
                        af0 af0Var = zn1Var.a;
                        xn1Var.getClass();
                        Object obj2 = zn1Var.b;
                        if (obj2 != null && (obj = zn1Var.c) != null) {
                            xn1Var.e(af0Var, obj2, obj);
                        } else if (obj2 != null) {
                        } else {
                            xn1Var.d(af0Var);
                        }
                    }
                }
                this.j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(qn1 qn1Var, String str) {
        WeakReference weakReference = this.h;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat("ModuleRegistry.register(" + qn1Var.getClass() + ")")));
        try {
            if (weakReference.get() == null) {
                throw new IllegalArgumentException("Cannot register a module to an invalid app context.");
            }
            qn1Var.a = weakReference;
            xn1 xn1Var = new xn1(qn1Var, str);
            this.i.put(xn1Var.c(), xn1Var);
        } finally {
            Trace.endSection();
        }
    }

    public final void o(fo1 fo1Var) {
        for (Map.Entry entry : fo1Var.getModulesMap().entrySet()) {
            Class cls = (Class) entry.getKey();
            String str = (String) entry.getValue();
            qn1 qn1Var = (qn1) cls.getDeclaredConstructor(null).newInstance(null);
            qn1Var.getClass();
            n(qn1Var, str);
        }
    }

    public final void p() {
        Iterator it = iterator();
        while (it.hasNext()) {
            xn1 xn1Var = (xn1) it.next();
            Function2 function2 = xn1Var.c.e;
            if (function2 != null) {
                wa2.G(xn1Var.a.b().h, null, null, new he(function2, xn1Var, null, 2), 3);
            }
        }
    }
}
