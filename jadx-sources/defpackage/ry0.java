package defpackage;

import android.net.Uri;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ry0 {
    public static final CancellationException k = new CancellationException("Prefetching is not enabled");
    public final sz1 a;
    public final sy2 b;
    public final sy2 c;
    public final so0 d;
    public final ro0 e;
    public final vl1 f;
    public final vl1 g;
    public final h10 h;
    public final AtomicLong i;
    public final ty0 j;

    static {
        new CancellationException("ImageRequest is null");
        new CancellationException("Modified URL is null");
    }

    public ry0(sz1 sz1Var, Set set, dd0 dd0Var, tz tzVar, vl1 vl1Var, jp0 jp0Var, u70 u70Var, h10 h10Var, qs2 qs2Var, e10 e10Var, ty0 ty0Var) {
        sz1Var.getClass();
        set.getClass();
        dd0Var.getClass();
        tzVar.getClass();
        vl1Var.getClass();
        jp0Var.getClass();
        u70Var.getClass();
        h10Var.getClass();
        qs2Var.getClass();
        e10Var.getClass();
        ty0Var.getClass();
        this.a = sz1Var;
        this.b = tzVar;
        this.c = u70Var;
        this.d = new so0(set);
        this.e = new ro0(dd0Var);
        this.i = new AtomicLong();
        this.f = vl1Var;
        this.g = jp0Var;
        this.h = h10Var;
        this.j = ty0Var;
    }

    public final v a(xy0 xy0Var, Object obj, wy0 wy0Var, so0 so0Var, String str) {
        if (xy0Var == null) {
            return m83.G(new NullPointerException());
        }
        try {
            sz1 sz1Var = this.a;
            sz1Var.getClass();
            ir0.d0();
            oz1 a = sz1Var.a(xy0Var);
            if (xy0Var.p != null) {
                a = sz1Var.d(a);
            }
            if (wy0Var == null) {
                wy0Var = wy0.FULL_FETCH;
            }
            return e(a, xy0Var, wy0Var, obj, so0Var, str);
        } catch (Exception e) {
            return m83.G(e);
        }
    }

    public final v b(xy0 xy0Var, Object obj) {
        if (xy0Var.b == null) {
            w82.r("Required value was null.");
            return null;
        }
        try {
            oz1 c = this.a.c(xy0Var);
            if (xy0Var.h != null) {
                yy0 b = yy0.b(xy0Var);
                b.d = null;
                xy0Var = b.a();
            }
            return e(c, xy0Var, wy0.FULL_FETCH, obj, null, null);
        } catch (Exception e) {
            return m83.G(e);
        }
    }

    public final boolean c(Uri uri, vy0 vy0Var) {
        boolean b;
        yy0 d = yy0.d(uri);
        d.g = vy0Var;
        xy0 a = d.a();
        Object obj = this.c.get();
        obj.getClass();
        t70 t70Var = (t70) obj;
        this.h.getClass();
        ds2 F0 = h10.F0(a, a.b);
        vy0 vy0Var2 = a.a;
        vy0Var2.getClass();
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int ordinal = vy0Var2.ordinal();
            if (ordinal == 0) {
                b = t70Var.c().b(F0);
            } else if (ordinal == 1) {
                b = t70Var.b().b(F0);
            } else {
                if (ordinal != 2) {
                    throw new qf();
                }
                b = d(a);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return b;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    public final boolean d(xy0 xy0Var) {
        Object obj = this.c.get();
        obj.getClass();
        this.h.getClass();
        ds2 F0 = h10.F0(xy0Var, xy0Var.b);
        Iterator it = ((t70) obj).a().entrySet().iterator();
        while (it.hasNext()) {
            if (((sk) ((Map.Entry) it.next()).getValue()).b(F0)) {
                return true;
            }
        }
        return false;
    }

    public final v e(oz1 oz1Var, xy0 xy0Var, wy0 wy0Var, Object obj, fi2 fi2Var, String str) {
        so0 so0Var;
        boolean z;
        ir0.d0();
        if (xy0Var != null) {
            so0Var = this.d;
            if (fi2Var != null) {
                so0Var = new so0(so0Var, fi2Var);
            }
        } else {
            w82.r("Required value was null.");
            so0Var = null;
        }
        m11 m11Var = new m11(so0Var, this.e);
        try {
            wy0 wy0Var2 = xy0Var.l;
            wy0 wy0Var3 = wy0Var2.h > wy0Var.h ? wy0Var2 : wy0Var;
            String valueOf = String.valueOf(this.i.getAndIncrement());
            if (!xy0Var.e && ha3.c(xy0Var.b)) {
                z = false;
                nq2 nq2Var = new nq2(xy0Var, valueOf, str, null, m11Var, obj, wy0Var3, false, z, xy0Var.k, this.j);
                ir0.d0();
                is isVar = new is(oz1Var, nq2Var, m11Var, 0);
                ir0.d0();
                return isVar;
            }
            z = true;
            nq2 nq2Var2 = new nq2(xy0Var, valueOf, str, null, m11Var, obj, wy0Var3, false, z, xy0Var.k, this.j);
            ir0.d0();
            is isVar2 = new is(oz1Var, nq2Var2, m11Var, 0);
            ir0.d0();
            return isVar2;
        } catch (Exception e) {
            return m83.G(e);
        }
    }

    public final v f(oz1 oz1Var, xy0 xy0Var, Object obj) {
        hz1 hz1Var = hz1.j;
        m11 m11Var = new m11(this.d, this.e);
        Uri uri = xy0Var.b;
        uri.getClass();
        if (!uri.equals(uri)) {
            yy0 b = yy0.b(xy0Var);
            b.a = uri;
            xy0Var = b.a();
        }
        xy0 xy0Var2 = xy0Var;
        try {
            wy0 wy0Var = xy0Var2.l;
            if (wy0Var.h <= 1) {
                wy0Var = wy0.FULL_FETCH;
            }
            wy0 wy0Var2 = wy0Var;
            String valueOf = String.valueOf(this.i.getAndIncrement());
            this.j.t.getClass();
            nq2 nq2Var = new nq2(xy0Var2, valueOf, m11Var, obj, wy0Var2, true, false, hz1Var, this.j);
            oz1Var.getClass();
            return new is(oz1Var, nq2Var, m11Var, 1);
        } catch (Exception e) {
            return m83.G(e);
        }
    }
}
