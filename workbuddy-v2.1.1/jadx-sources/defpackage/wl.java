package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wl {
    public static final String k;
    public static final String l;
    public final String a;
    public final xu0 b;
    public final String c;
    public final k32 d;
    public final int e;
    public final String f;
    public final xu0 g;
    public final ru0 h;
    public final long i;
    public final long j;

    static {
        ox1 ox1Var = ox1.a;
        ox1.a.getClass();
        k = "OkHttp-Sent-Millis";
        ox1.a.getClass();
        l = "OkHttp-Received-Millis";
    }

    public wl(vt2 vt2Var) {
        vt2Var.getClass();
        try {
            rd2 rd2Var = new rd2(vt2Var);
            this.a = rd2Var.v(Long.MAX_VALUE);
            this.c = rd2Var.v(Long.MAX_VALUE);
            wu0 wu0Var = new wu0();
            int c0 = n20.c0(rd2Var);
            for (int i = 0; i < c0; i++) {
                wu0Var.c(rd2Var.v(Long.MAX_VALUE));
            }
            this.b = wu0Var.f();
            i9 P = m83.P(rd2Var.v(Long.MAX_VALUE));
            this.d = (k32) P.c;
            this.e = P.b;
            this.f = (String) P.d;
            wu0 wu0Var2 = new wu0();
            int c02 = n20.c0(rd2Var);
            for (int i2 = 0; i2 < c02; i2++) {
                wu0Var2.c(rd2Var.v(Long.MAX_VALUE));
            }
            String str = k;
            String g = wu0Var2.g(str);
            String str2 = l;
            String g2 = wu0Var2.g(str2);
            wu0Var2.h(str);
            wu0Var2.h(str2);
            this.i = g != null ? Long.parseLong(g) : 0L;
            this.j = g2 != null ? Long.parseLong(g2) : 0L;
            this.g = wu0Var2.f();
            if (gy2.D0(this.a, "https://", false)) {
                String v = rd2Var.v(Long.MAX_VALUE);
                if (v.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + v + '\"');
                }
                this.h = new ru0(!rd2Var.q() ? f73.z(rd2Var.v(Long.MAX_VALUE)) : p33.SSL_3_0, pp.t.q(rd2Var.v(Long.MAX_VALUE)), ka3.w(a(rd2Var)), new pu0(0, ka3.w(a(rd2Var))));
            } else {
                this.h = null;
            }
            vt2Var.close();
        } catch (Throwable th) {
            vt2Var.close();
            throw th;
        }
    }

    public wl(xi2 xi2Var) {
        xu0 xu0Var;
        c9 c9Var = xi2Var.i;
        this.a = ((sw0) c9Var.j).i;
        xi2 xi2Var2 = xi2Var.p;
        xi2Var2.getClass();
        xu0 xu0Var2 = (xu0) xi2Var2.i.l;
        xu0 xu0Var3 = xi2Var.n;
        Set n0 = n20.n0(xu0Var3);
        if (n0.isEmpty()) {
            xu0Var = ka3.b;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = xu0Var2.size();
            for (int i = 0; i < size; i++) {
                String h = xu0Var2.h(i);
                if (n0.contains(h)) {
                    String m = xu0Var2.m(i);
                    h.getClass();
                    m.getClass();
                    f00.l(h);
                    f00.n(m, h);
                    arrayList.add(h);
                    arrayList.add(yx2.f1(m).toString());
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                ya.v("null cannot be cast to non-null type kotlin.Array<T>");
                throw null;
            }
            xu0Var = new xu0((String[]) array);
        }
        this.b = xu0Var;
        this.c = (String) c9Var.k;
        this.d = xi2Var.j;
        this.e = xi2Var.l;
        this.f = xi2Var.k;
        this.g = xu0Var3;
        this.h = xi2Var.m;
        this.i = xi2Var.s;
        this.j = xi2Var.t;
    }

    public static List a(rd2 rd2Var) {
        int c0 = n20.c0(rd2Var);
        if (c0 == -1) {
            return zc0.h;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(c0);
            for (int i = 0; i < c0; i++) {
                String v = rd2Var.v(Long.MAX_VALUE);
                ik ikVar = new ik();
                nl nlVar = nl.k;
                nl i2 = nb0.i(v);
                i2.getClass();
                ikVar.N(i2);
                arrayList.add(certificateFactory.generateCertificate(new gk(ikVar, 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            ya.t(e.getMessage());
            return null;
        }
    }

    public static void b(qd2 qd2Var, List list) {
        try {
            qd2Var.C(list.size());
            qd2Var.writeByte(10);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                byte[] encoded = ((Certificate) list.get(i)).getEncoded();
                nl nlVar = nl.k;
                encoded.getClass();
                qd2Var.B(nb0.q(encoded).a());
                qd2Var.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            ya.t(e.getMessage());
        }
    }

    public final void c(gr0 gr0Var) {
        String str = this.a;
        ru0 ru0Var = this.h;
        xu0 xu0Var = this.g;
        xu0 xu0Var2 = this.b;
        qd2 qd2Var = new qd2(gr0Var.l(0));
        try {
            qd2Var.B(str);
            qd2Var.writeByte(10);
            qd2Var.B(this.c);
            qd2Var.writeByte(10);
            qd2Var.C(xu0Var2.size());
            qd2Var.writeByte(10);
            int size = xu0Var2.size();
            for (int i = 0; i < size; i++) {
                qd2Var.B(xu0Var2.h(i));
                qd2Var.B(": ");
                qd2Var.B(xu0Var2.m(i));
                qd2Var.writeByte(10);
            }
            k32 k32Var = this.d;
            int i2 = this.e;
            String str2 = this.f;
            k32Var.getClass();
            str2.getClass();
            StringBuilder sb = new StringBuilder();
            if (k32Var == k32.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(str2);
            qd2Var.B(sb.toString());
            qd2Var.writeByte(10);
            qd2Var.C(xu0Var.size() + 2);
            qd2Var.writeByte(10);
            int size2 = xu0Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qd2Var.B(xu0Var.h(i3));
                qd2Var.B(": ");
                qd2Var.B(xu0Var.m(i3));
                qd2Var.writeByte(10);
            }
            qd2Var.B(k);
            qd2Var.B(": ");
            qd2Var.C(this.i);
            qd2Var.writeByte(10);
            qd2Var.B(l);
            qd2Var.B(": ");
            qd2Var.C(this.j);
            qd2Var.writeByte(10);
            if (gy2.D0(str, "https://", false)) {
                qd2Var.writeByte(10);
                ru0Var.getClass();
                qd2Var.B(ru0Var.c.a);
                qd2Var.writeByte(10);
                b(qd2Var, ru0Var.a());
                b(qd2Var, ru0Var.d);
                qd2Var.B(ru0Var.b.h);
                qd2Var.writeByte(10);
            }
            qd2Var.close();
        } finally {
        }
    }
}
