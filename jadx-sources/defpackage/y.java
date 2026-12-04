package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class y implements u90 {
    public static final Map q = gz0.a("component_tag", "drawee");
    public static final Map r = gz0.b("origin", "memory_bitmap", "origin_sub", "shortcut");
    public static final Class s = y.class;
    public final w90 a;
    public final i30 b;
    public final Executor c;
    public tw d;
    public final ko0 e;
    public nt0 f;
    public b00 g;
    public String h;
    public Object i;
    public boolean j;
    public boolean k;
    public boolean l;
    public sz m;
    public Object n;
    public boolean o;
    public Drawable p;

    public y(i30 i30Var, Executor executor) {
        this.a = w90.c ? new w90() : w90.b;
        this.e = new ko0();
        this.o = true;
        this.b = i30Var;
        this.c = executor;
        f(null, null);
    }

    public final void a(tw twVar) {
        aq1.o("Controller listener cannot be null", twVar);
        tw twVar2 = this.d;
        if (twVar2 instanceof x) {
            ((x) twVar2).a(twVar);
            return;
        }
        if (twVar2 == null) {
            this.d = twVar;
            return;
        }
        ir0.d0();
        x xVar = new x();
        xVar.a(twVar2);
        xVar.a(twVar);
        ir0.d0();
        this.d = xVar;
    }

    public abstract Drawable b(Object obj);

    public final tw c() {
        tw twVar = this.d;
        return twVar == null ? nf.h : twVar;
    }

    public abstract jy0 d(Object obj);

    public final nt0 e() {
        nt0 nt0Var = this.f;
        if (nt0Var != null) {
            return nt0Var;
        }
        ka1.h("mSettableDraweeHierarchy is null; Caller context: ", this.i);
        return null;
    }

    public final synchronized void f(String str, Object obj) {
        i30 i30Var;
        try {
            ir0.d0();
            this.a.a(v90.m);
            if (!this.o && (i30Var = this.b) != null) {
                i30Var.d(this);
            }
            this.j = false;
            n();
            tw twVar = this.d;
            if (twVar instanceof x) {
                x xVar = (x) twVar;
                synchronized (xVar) {
                    xVar.h.clear();
                }
            } else {
                this.d = null;
            }
            nt0 nt0Var = this.f;
            if (nt0Var != null) {
                nt0Var.f.u(nt0Var.a);
                nt0Var.g();
                sj2 sj2Var = this.f.d;
                sj2Var.k = null;
                sj2Var.invalidateSelf();
                this.f = null;
            }
            this.g = null;
            wg0.a.getClass();
            if (js1.k(2)) {
                wg0.m(s, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.h, str);
            }
            this.h = str;
            this.i = obj;
            ir0.d0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean g(String str, sz szVar) {
        if (szVar == null && this.m == null) {
            return true;
        }
        return str.equals(this.h) && szVar == this.m && this.k;
    }

    public final void h(String str, Throwable th) {
        boolean k = js1.k(2);
        wg0.a.getClass();
        if (k) {
            Integer valueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.h;
            if (k) {
                Class cls = s;
                cls.getClass();
                js1.n(cls.getSimpleName(), 2, wg0.k("controller %x %s: %s: failure: %s", valueOf, str2, str, th));
            }
        }
    }

    public final void i(String str, Object obj) {
        boolean k = js1.k(2);
        wg0.a.getClass();
        if (k) {
            Integer valueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.h;
            String simpleName = obj != null ? obj.getClass().getSimpleName() : "<null>";
            j10 j10Var = (j10) obj;
            Object[] objArr = {valueOf, str2, str, simpleName, Integer.valueOf((j10Var == null || !j10Var.y()) ? 0 : System.identityHashCode(j10Var.i.a()))};
            if (k) {
                Class cls = s;
                cls.getClass();
                js1.n(cls.getSimpleName(), 2, wg0.k("controller %x %s: %s: image: %s %x", Arrays.copyOf(objArr, 5)));
            }
        }
    }

    public final a2 j() {
        nt0 nt0Var = this.f;
        if (nt0Var != null) {
            if (nt0Var.e(2) instanceof em2) {
                nt0Var.f(2);
            }
            if (nt0Var.e(2) instanceof em2) {
                nt0Var.f(2);
            }
        }
        nt0 nt0Var2 = this.f;
        Rect bounds = nt0Var2 == null ? null : nt0Var2.d.getBounds();
        Object obj = this.i;
        q.getClass();
        r.getClass();
        a2 a2Var = new a2();
        if (bounds != null) {
            bounds.width();
            bounds.height();
        }
        a2Var.a = obj;
        return a2Var;
    }

    public final void k(String str, sz szVar, Throwable th, boolean z) {
        ir0.d0();
        if (!g(str, szVar)) {
            h("ignore_old_datasource @ onFailure", th);
            szVar.close();
            ir0.d0();
            return;
        }
        this.a.a(z ? v90.t : v90.u);
        ko0 ko0Var = this.e;
        if (z) {
            h("final_failed @ onFailure", th);
            this.m = null;
            this.l = true;
            nt0 nt0Var = this.f;
            if (nt0Var != null) {
                fh0 fh0Var = nt0Var.e;
                fh0Var.y++;
                nt0Var.c();
                if (fh0Var.c(5) != null) {
                    nt0Var.b(5);
                } else {
                    nt0Var.b(1);
                }
                fh0Var.a();
            }
            a2 j = j();
            c().r(this.h, th);
            ko0Var.a(this.h, th, j);
        } else {
            h("intermediate_failed @ onFailure", th);
            c().k(this.h, th);
            ko0Var.c(this.h);
        }
        ir0.d0();
    }

    public final void l(String str, sz szVar, Object obj, float f, boolean z, boolean z2, boolean z3) {
        try {
            ir0.d0();
            if (!g(str, szVar)) {
                i("ignore_old_datasource @ onNewResult", obj);
                j10.n((j10) obj);
                szVar.close();
                ir0.d0();
                return;
            }
            this.a.a(z ? v90.r : v90.s);
            try {
                jy0 d = d(obj);
                Drawable b = b(obj);
                Object obj2 = this.n;
                Drawable drawable = this.p;
                this.n = obj;
                this.p = b;
                ko0 ko0Var = this.e;
                try {
                    if (z) {
                        i("set_final_result @ onNewResult", obj);
                        this.m = null;
                        e().h(b, 1.0f, z2);
                        tw c = c();
                        Object obj3 = this.p;
                        c.j(str, d, obj3 instanceof Animatable ? (Animatable) obj3 : null);
                        ko0Var.b(str, d, j());
                    } else if (z3) {
                        i("set_temporary_result @ onNewResult", obj);
                        e().h(b, 1.0f, z2);
                        tw c2 = c();
                        Object obj4 = this.p;
                        c2.j(str, d, obj4 instanceof Animatable ? (Animatable) obj4 : null);
                        ko0Var.b(str, d, j());
                    } else {
                        i("set_intermediate_result @ onNewResult", obj);
                        e().h(b, f, z2);
                        jy0 d2 = d(obj);
                        c().d(str, d2);
                        ko0Var.d(str, d2);
                    }
                    if (drawable != null && drawable != b && (drawable instanceof b5)) {
                        ((b5) drawable).a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        i("release_previous_result @ onNewResult", obj2);
                        j10.n((j10) obj2);
                    }
                    ir0.d0();
                } catch (Throwable th) {
                    if (drawable != null && drawable != b && (drawable instanceof b5)) {
                        ((b5) drawable).a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        i("release_previous_result @ onNewResult", obj2);
                        j10.n((j10) obj2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                i("drawable_failed @ onNewResult", obj);
                j10.n((j10) obj);
                k(str, szVar, e, z);
                ir0.d0();
            }
        } catch (Throwable th2) {
            ir0.d0();
            throw th2;
        }
    }

    public final void m() {
        this.a.a(v90.p);
        nt0 nt0Var = this.f;
        if (nt0Var != null) {
            nt0Var.f.u(nt0Var.a);
            nt0Var.g();
        }
        n();
    }

    public final void n() {
        boolean z = this.k;
        this.k = false;
        this.l = false;
        sz szVar = this.m;
        if (szVar != null) {
            szVar.close();
            this.m = null;
        }
        Drawable drawable = this.p;
        if (drawable != null && (drawable instanceof b5)) {
            ((b5) drawable).a();
        }
        this.p = null;
        Object obj = this.n;
        if (obj != null) {
            d(obj);
            i("release", this.n);
            j10.n((j10) this.n);
            this.n = null;
        }
        if (z) {
            c().b(this.h);
            this.e.e(this.h, j());
        }
    }

    public final void o(sz szVar, jy0 jy0Var) {
        c().i(this.h, this.i);
        this.e.f(this.h, this.i, j());
    }

    public String toString() {
        rz Q = wu1.Q(this);
        Q.n("isAttached", this.j);
        Q.n("isRequestSubmitted", this.k);
        Q.n("hasFetchFailed", this.l);
        j10 j10Var = (j10) this.n;
        Q.m((j10Var == null || !j10Var.y()) ? 0 : System.identityHashCode(j10Var.i.a()), "fetchedImage");
        Q.o("events", this.a.a.toString());
        return Q.toString();
    }
}
