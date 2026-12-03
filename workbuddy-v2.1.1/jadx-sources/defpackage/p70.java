package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p70 implements oz1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public /* synthetic */ p70(Object obj, ri2 ri2Var, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = ri2Var;
        this.d = obj2;
    }

    public p70(oz1 oz1Var, px1 px1Var, Executor executor) {
        this.a = 4;
        oz1Var.getClass();
        px1Var.getClass();
        this.b = px1Var;
        this.c = oz1Var;
        executor.getClass();
        this.d = executor;
    }

    public p70(sy2 sy2Var, h10 h10Var, oz1 oz1Var) {
        this.a = 1;
        sy2Var.getClass();
        h10Var.getClass();
        this.b = sy2Var;
        this.c = h10Var;
        this.d = oz1Var;
    }

    public static Map c(qz1 qz1Var, tf tfVar, boolean z, int i) {
        if (qz1Var.j(tfVar, "DiskCacheProducer")) {
            return z ? gz0.b("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : gz0.a("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    public static void f(am1 am1Var, int i, ql qlVar, lf lfVar, tf tfVar, String str) {
        j10 J = j10.J(am1Var.j());
        ed0 ed0Var = null;
        try {
            ed0 ed0Var2 = new ed0(J);
            try {
                ed0Var2.p = qlVar;
                ed0Var2.s.put("smart_query", str);
                ed0Var2.y();
                tfVar.h("encoded_size", Integer.valueOf(ed0Var2.u()));
                ed0Var2.L();
                tfVar.h("encoded_width", Integer.valueOf(ed0Var2.l));
                ed0Var2.L();
                tfVar.h("encoded_height", Integer.valueOf(ed0Var2.m));
                tfVar.h("smart_query", str);
                lfVar.e(i, ed0Var2);
                ed0Var2.close();
                J.close();
            } catch (Throwable th) {
                th = th;
                ed0Var = ed0Var2;
                ed0.j(ed0Var);
                j10.n(J);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        j13 b;
        boolean z;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                p70 p70Var = (p70) this.d;
                xy0 xy0Var = tfVar.a;
                wy0 wy0Var = tfVar.e;
                qz1 qz1Var = tfVar.c;
                boolean c = xy0Var.c(16);
                vy0 vy0Var = xy0Var.a;
                if (!c) {
                    if (wy0Var.h < 2) {
                        p70Var.b(lfVar, tfVar);
                        return;
                    } else {
                        tfVar.j("disk", "nil-result_read");
                        lfVar.e(1, null);
                        return;
                    }
                }
                qz1Var.f(tfVar, "DiskCacheProducer");
                ((h10) this.c).getClass();
                ds2 F0 = h10.F0(xy0Var, xy0Var.b);
                t70 t70Var = (t70) ((sy2) this.b).get();
                sk g = wa2.g(xy0Var, t70Var.c(), t70Var.b(), t70Var.a());
                if (g == null) {
                    qz1Var.i(tfVar, "DiskCacheProducer", new n70("Got no disk cache for CacheChoice: " + Integer.valueOf(vy0Var.ordinal()).toString(), 0), null);
                    if (wy0Var.h < 2) {
                        p70Var.b(lfVar, tfVar);
                        return;
                    } else {
                        tfVar.j("disk", "nil-result_read");
                        lfVar.e(1, null);
                        return;
                    }
                }
                String str = null;
                int ordinal = vy0Var.ordinal();
                if (ordinal == 0) {
                    str = "small";
                } else if (ordinal == 1) {
                    str = "default";
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                String str2 = F0.a;
                ir0.d0();
                ed0 y = g.g.y(F0);
                if (y != null) {
                    wg0.n("Found image for %s in staging area", str2, sk.class);
                    g.f.getClass();
                    b = new j13();
                    if (!b.g(y)) {
                        w82.r("Cannot set the result of a completed task.");
                        return;
                    }
                } else {
                    try {
                        b = j13.a(new ok(atomicBoolean, g, F0, 0), g.d);
                        b.getClass();
                    } catch (Exception e) {
                        wg0.s(e, "Failed to schedule disk-cache read for %s", str2);
                        b = j13.b(e);
                    }
                }
                j13 j13Var = b;
                o70 o70Var = new o70(this, t70Var, str, F0, tfVar, tfVar.c, lfVar);
                ch chVar = j13.g;
                uz1 uz1Var = new uz1(21);
                synchronized (j13Var.a) {
                    try {
                        synchronized (j13Var.a) {
                            z = j13Var.b;
                        }
                        if (!z) {
                            j13Var.f.add(new d13(uz1Var, o70Var, chVar));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    try {
                        chVar.execute(new uu0(uz1Var, o70Var, j13Var));
                    } catch (Exception e2) {
                        uz1Var.o(new qf(e2));
                    }
                }
                tfVar.a(new w00(1, atomicBoolean));
                return;
            case 1:
                lfVar.getClass();
                tfVar.getClass();
                if (tfVar.e.h < 2) {
                    ((oz1) this.d).b(tfVar.a.c(32) ? new q70(lfVar, tfVar, (sy2) this.b, (h10) this.c) : lfVar, tfVar);
                    return;
                } else {
                    tfVar.j("disk", "nil-result_write");
                    lfVar.e(1, null);
                    return;
                }
            case 2:
                tfVar.c.f(tfVar, "NetworkFetchProducer");
                n20 n20Var = (n20) this.d;
                ph0 v = n20Var.v(lfVar, tfVar);
                n20Var.C(v, new jp0(this, v, 19, z2));
                return;
            case 3:
                vl1 vl1Var = (vl1) this.b;
                p70 p70Var2 = (p70) this.d;
                qz1 qz1Var2 = tfVar.c;
                xy0 xy0Var2 = tfVar.a;
                py1 py1Var = xy0Var2.p;
                if (py1Var == null || py1Var.b() == null) {
                    p70Var2.b(lfVar, tfVar);
                    return;
                }
                qz1Var2.f(tfVar, "PostprocessedBitmapMemoryCacheProducer");
                ((h10) this.c).getClass();
                th G0 = h10.G0(xy0Var2);
                j10 j10Var = xy0Var2.c(1) ? vl1Var.get(G0) : null;
                if (j10Var == null) {
                    vh vhVar = new vh(lfVar, G0, vl1Var, xy0Var2.c(2));
                    qz1Var2.b(tfVar, "PostprocessedBitmapMemoryCacheProducer", qz1Var2.j(tfVar, "PostprocessedBitmapMemoryCacheProducer") ? gz0.a("cached_value_found", "false") : null);
                    p70Var2.b(vhVar, tfVar);
                    return;
                } else {
                    qz1Var2.b(tfVar, "PostprocessedBitmapMemoryCacheProducer", qz1Var2.j(tfVar, "PostprocessedBitmapMemoryCacheProducer") ? gz0.a("cached_value_found", "true") : null);
                    qz1Var2.c(tfVar, "PostprocessedBitmapMemoryCacheProducer", true);
                    tfVar.j("memory_bitmap", "postprocessed");
                    lfVar.g(1.0f);
                    lfVar.e(1, j10Var);
                    j10Var.close();
                    return;
                }
            default:
                lfVar.getClass();
                tfVar.getClass();
                qz1 qz1Var3 = tfVar.c;
                py1 py1Var2 = tfVar.a.p;
                py1Var2.getClass();
                ((oz1) this.c).b(new t3(new qy1(this, lfVar, qz1Var3, py1Var2, tfVar), 1), tfVar);
                return;
        }
    }

    public void d(am1 am1Var, ph0 ph0Var) {
        int i = am1Var.j;
        tf tfVar = ph0Var.b;
        Map F = !tfVar.c.j(tfVar, "NetworkFetchProducer") ? null : ((n20) this.d).F(ph0Var, i);
        qz1 qz1Var = tfVar.c;
        qz1Var.b(tfVar, "NetworkFetchProducer", F);
        qz1Var.c(tfVar, "NetworkFetchProducer", true);
        tfVar.j("network", "default");
        int i2 = ph0Var.d | 1;
        ql qlVar = ph0Var.e;
        lf lfVar = ph0Var.a;
        tf tfVar2 = ph0Var.b;
        Uri uri = tfVar2.a.b;
        uri.getClass();
        f(am1Var, i2, qlVar, lfVar, tfVar2, uri.getQuery());
    }

    public void e(am1 am1Var, ph0 ph0Var) {
        tf tfVar = ph0Var.b;
        if (tfVar.l.n == null || !tfVar.f()) {
            return;
        }
        ((n20) this.d).getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - ph0Var.c;
        uz1 uz1Var = tfVar.l.n;
        if (j >= 100) {
            ph0Var.c = uptimeMillis;
            tfVar.j("network", "default");
            tfVar.c.k(tfVar);
            int i = ph0Var.d;
            ql qlVar = ph0Var.e;
            lf lfVar = ph0Var.a;
            tf tfVar2 = ph0Var.b;
            Uri uri = tfVar2.a.b;
            uri.getClass();
            f(am1Var, i, qlVar, lfVar, tfVar2, uri.getQuery());
        }
    }
}
