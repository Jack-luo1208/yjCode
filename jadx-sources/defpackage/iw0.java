package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iw0 implements gf0 {
    public static final List g = ka3.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = ka3.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public volatile ow0 a;
    public final k32 b;
    public volatile boolean c;
    public final yd2 d;
    public final zd2 e;
    public final hw0 f;

    public iw0(vt1 vt1Var, yd2 yd2Var, zd2 zd2Var, hw0 hw0Var) {
        vt1Var.getClass();
        hw0Var.getClass();
        this.d = yd2Var;
        this.e = zd2Var;
        this.f = hw0Var;
        List list = vt1Var.z;
        k32 k32Var = k32.H2_PRIOR_KNOWLEDGE;
        this.b = list.contains(k32Var) ? k32Var : k32.HTTP_2;
    }

    @Override // defpackage.gf0
    public final void a(c9 c9Var) {
        int i;
        ow0 ow0Var;
        boolean z;
        if (this.a != null) {
            return;
        }
        boolean z2 = ((zh2) c9Var.m) != null;
        xu0 xu0Var = (xu0) c9Var.l;
        ArrayList arrayList = new ArrayList(xu0Var.size() + 4);
        arrayList.add(new tu0((String) c9Var.k, tu0.f));
        nl nlVar = tu0.g;
        sw0 sw0Var = (sw0) c9Var.j;
        sw0Var.getClass();
        String b = sw0Var.b();
        String d = sw0Var.d();
        if (d != null) {
            b = b + '?' + d;
        }
        arrayList.add(new tu0(b, nlVar));
        String c = xu0Var.c("Host");
        if (c != null) {
            arrayList.add(new tu0(c, tu0.i));
        }
        arrayList.add(new tu0(sw0Var.b, tu0.h));
        int size = xu0Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String h2 = xu0Var.h(i2);
            Locale locale = Locale.US;
            locale.getClass();
            if (h2 == null) {
                ya.v("null cannot be cast to non-null type java.lang.String");
                return;
            }
            String lowerCase = h2.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && a21.h(xu0Var.m(i2), "trailers"))) {
                arrayList.add(new tu0(lowerCase, xu0Var.m(i2)));
            }
        }
        hw0 hw0Var = this.f;
        hw0Var.getClass();
        boolean z3 = !z2;
        synchronized (hw0Var.D) {
            synchronized (hw0Var) {
                try {
                    if (hw0Var.l > 1073741823) {
                        hw0Var.n(8);
                    }
                    if (hw0Var.m) {
                        throw new qu();
                    }
                    i = hw0Var.l;
                    hw0Var.l = i + 2;
                    ow0Var = new ow0(i, hw0Var, z3, false, null);
                    z = !z2 || hw0Var.A >= hw0Var.B || ow0Var.c >= ow0Var.d;
                    if (ow0Var.i()) {
                        hw0Var.i.put(Integer.valueOf(i), ow0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hw0Var.D.r(z3, i, arrayList);
        }
        if (z) {
            hw0Var.D.flush();
        }
        this.a = ow0Var;
        boolean z4 = this.c;
        ow0 ow0Var2 = this.a;
        if (z4) {
            ow0Var2.getClass();
            ow0Var2.e(9);
            ya.t("Canceled");
            return;
        }
        ow0Var2.getClass();
        nw0 nw0Var = ow0Var2.i;
        long j = this.e.h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        nw0Var.g(j, timeUnit);
        ow0 ow0Var3 = this.a;
        ow0Var3.getClass();
        ow0Var3.j.g(this.e.i, timeUnit);
    }

    @Override // defpackage.gf0
    public final vt2 b(xi2 xi2Var) {
        ow0 ow0Var = this.a;
        ow0Var.getClass();
        return ow0Var.g;
    }

    @Override // defpackage.gf0
    public final void c() {
        ow0 ow0Var = this.a;
        ow0Var.getClass();
        ow0Var.g().close();
    }

    @Override // defpackage.gf0
    public final void cancel() {
        this.c = true;
        ow0 ow0Var = this.a;
        if (ow0Var != null) {
            ow0Var.e(9);
        }
    }

    @Override // defpackage.gf0
    public final void d() {
        this.f.flush();
    }

    @Override // defpackage.gf0
    public final long e(xi2 xi2Var) {
        if (qw0.a(xi2Var)) {
            return ka3.j(xi2Var);
        }
        return 0L;
    }

    @Override // defpackage.gf0
    public final rs2 f(c9 c9Var, long j) {
        ow0 ow0Var = this.a;
        ow0Var.getClass();
        return ow0Var.g();
    }

    @Override // defpackage.gf0
    public final wi2 g(boolean z) {
        xu0 xu0Var;
        ow0 ow0Var = this.a;
        ow0Var.getClass();
        synchronized (ow0Var) {
            ow0Var.i.i();
            while (ow0Var.e.isEmpty() && ow0Var.k == 0) {
                try {
                    try {
                        ow0Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    ow0Var.i.l();
                    throw th;
                }
            }
            ow0Var.i.l();
            if (ow0Var.e.isEmpty()) {
                IOException iOException = ow0Var.l;
                if (iOException != null) {
                    throw iOException;
                }
                int i = ow0Var.k;
                if (i != 0) {
                    throw new vx2(i);
                }
                throw null;
            }
            Object removeFirst = ow0Var.e.removeFirst();
            removeFirst.getClass();
            xu0Var = (xu0) removeFirst;
        }
        k32 k32Var = this.b;
        k32Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = xu0Var.size();
        i9 i9Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            String h2 = xu0Var.h(i2);
            String m = xu0Var.m(i2);
            if (a21.h(h2, ":status")) {
                i9Var = m83.P("HTTP/1.1 " + m);
            } else if (!h.contains(h2)) {
                h2.getClass();
                m.getClass();
                arrayList.add(h2);
                arrayList.add(yx2.f1(m).toString());
            }
        }
        if (i9Var == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        wi2 wi2Var = new wi2();
        wi2Var.b = k32Var;
        wi2Var.c = i9Var.b;
        wi2Var.d = (String) i9Var.d;
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            ya.v("null cannot be cast to non-null type kotlin.Array<T>");
            return null;
        }
        wu0 wu0Var = new wu0();
        at.V(wu0Var.a, (String[]) array);
        wi2Var.f = wu0Var;
        if (z && wi2Var.c == 100) {
            return null;
        }
        return wi2Var;
    }

    @Override // defpackage.gf0
    public final yd2 h() {
        return this.d;
    }
}
