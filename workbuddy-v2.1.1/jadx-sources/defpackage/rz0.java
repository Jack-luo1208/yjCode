package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rz0 extends v {
    public ArrayList h;
    public int i;
    public int j;
    public AtomicInteger k;
    public Throwable l;
    public Map m;
    public final /* synthetic */ sz0 n;

    public rz0(sz0 sz0Var) {
        this.n = sz0Var;
        if (this.k != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new AtomicInteger(0);
                    int size = this.n.a.size();
                    this.j = size;
                    this.i = size;
                    this.h = new ArrayList(size);
                    for (int i = 0; i < size; i++) {
                        sz szVar = (sz) ((sy2) this.n.a.get(i)).get();
                        this.h.add(szVar);
                        v vVar = (v) szVar;
                        vVar.l(new qz0(this, i), ln.h);
                        if (!vVar.b()) {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public static void n(rz0 rz0Var, int i, sz szVar) {
        sz o;
        Throwable th;
        synchronized (rz0Var) {
            o = szVar == rz0Var.q() ? null : szVar == rz0Var.p(i) ? rz0Var.o(i) : szVar;
        }
        if (o != null) {
            o.close();
        }
        if (i == 0) {
            v vVar = (v) szVar;
            rz0Var.l = vVar.d();
            rz0Var.m = vVar.a;
        }
        if (rz0Var.k.incrementAndGet() != rz0Var.j || (th = rz0Var.l) == null) {
            return;
        }
        rz0Var.i(th, rz0Var.m);
    }

    @Override // defpackage.v, defpackage.sz
    public final synchronized Object a() {
        sz q;
        q = q();
        return q != null ? q.a() : null;
    }

    @Override // defpackage.v, defpackage.sz
    public final synchronized boolean b() {
        boolean z;
        sz q = q();
        if (q != null) {
            z = q.b();
        }
        return z;
    }

    @Override // defpackage.v, defpackage.sz
    public final boolean close() {
        synchronized (this) {
            try {
                if (!super.close()) {
                    return false;
                }
                ArrayList arrayList = this.h;
                this.h = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    sz szVar = (sz) arrayList.get(i);
                    if (szVar != null) {
                        szVar.close();
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized sz o(int i) {
        sz szVar;
        ArrayList arrayList = this.h;
        szVar = null;
        if (arrayList != null && i < arrayList.size()) {
            szVar = (sz) this.h.set(i, null);
        }
        return szVar;
    }

    public final synchronized sz p(int i) {
        ArrayList arrayList;
        arrayList = this.h;
        return (arrayList == null || i >= arrayList.size()) ? null : (sz) this.h.get(i);
    }

    public final synchronized sz q() {
        return p(this.i);
    }
}
