package defpackage;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class sk2 {
    public static final lq a;

    static {
        xo0 xo0Var = new xo0("java.lang.Void");
        a = new lq(xo0Var.b(), xo0Var.a.f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d61 a(ms0 ms0Var) {
        String x = ir0.x(ms0Var);
        if (x == null) {
            if (ms0Var instanceof u02) {
                String b = t40.i(ms0Var).getName().b();
                b.getClass();
                x = h51.a(b);
            } else if (ms0Var instanceof x02) {
                String b2 = t40.i(ms0Var).getName().b();
                b2.getClass();
                x = "set".concat(h51.b(b2) ? b2.substring(2) : wu1.g(b2));
            } else {
                x = ((l00) ms0Var).getName().b();
                x.getClass();
            }
        }
        return new d61(new f61(x, m83.l(ms0Var, 1)));
    }

    public static n20 b(r02 r02Var) {
        r02Var.getClass();
        r02 a2 = ((r02) r40.s(r02Var)).a();
        a2.getClass();
        if (a2 instanceof s50) {
            s50 s50Var = (s50) a2;
            g22 g22Var = s50Var.H;
            it0 it0Var = b71.d;
            it0Var.getClass();
            v61 v61Var = (v61) zk2.m(g22Var, it0Var);
            if (v61Var != null) {
                return new o61(a2, g22Var, v61Var, s50Var.I, s50Var.J);
            }
        } else if (a2 instanceof u31) {
            u31 u31Var = (u31) a2;
            xt2 d = u31Var.d();
            rk2 rk2Var = d instanceof rk2 ? (rk2) d : null;
            jg2 jg2Var = rk2Var != null ? rk2Var.h : null;
            if (jg2Var instanceof lg2) {
                return new m61(((lg2) jg2Var).a);
            }
            if (!(jg2Var instanceof og2)) {
                w82.p("Incorrect resolution sequence for Java field ", a2, " (source = ", jg2Var);
                return null;
            }
            Method method = ((og2) jg2Var).a;
            x02 x02Var = u31Var.E;
            xt2 d2 = x02Var != null ? x02Var.d() : null;
            rk2 rk2Var2 = d2 instanceof rk2 ? (rk2) d2 : null;
            jg2 jg2Var2 = rk2Var2 != null ? rk2Var2.h : null;
            og2 og2Var = jg2Var2 instanceof og2 ? (og2) jg2Var2 : null;
            return new n61(method, og2Var != null ? og2Var.a : null);
        }
        u02 b = a2.b();
        b.getClass();
        d61 a3 = a(b);
        x02 e = a2.e();
        return new p61(a3, e != null ? a(e) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ij c(ms0 ms0Var) {
        Method method;
        ms0Var.getClass();
        ms0 a2 = ((ms0) r40.s(ms0Var)).a();
        a2.getClass();
        if (!(a2 instanceof y40)) {
            if (a2 instanceof r31) {
                xt2 d = ((r31) a2).d();
                rk2 rk2Var = d instanceof rk2 ? (rk2) d : null;
                jg2 jg2Var = rk2Var != null ? rk2Var.h : null;
                og2 og2Var = jg2Var instanceof og2 ? (og2) jg2Var : null;
                if (og2Var != null && (method = og2Var.a) != null) {
                    return new b61(method);
                }
                ka1.e("Incorrect resolution sequence for Java method ", a2);
                return null;
            }
            if (a2 instanceof h31) {
                xt2 d2 = ((h31) a2).d();
                rk2 rk2Var2 = d2 instanceof rk2 ? (rk2) d2 : null;
                jg2 jg2Var2 = rk2Var2 != null ? rk2Var2.h : null;
                if (jg2Var2 instanceof ig2) {
                    return new a61(((ig2) jg2Var2).a);
                }
                if (jg2Var2 instanceof eg2) {
                    Class cls = ((eg2) jg2Var2).a;
                    if (cls.isAnnotation()) {
                        return new z51(cls);
                    }
                }
                w82.p("Incorrect resolution sequence for Java constructor ", a2, " (", jg2Var2);
                return null;
            }
            l00 l00Var = (l00) a2;
            if ((l00Var.getName().equals(ax2.c) && n20.L(a2)) || ((l00Var.getName().equals(ax2.a) && n20.L(a2)) || (a21.h(l00Var.getName(), es.e) && a2.f0().isEmpty()))) {
                return a(a2);
            }
            StringBuilder sb = new StringBuilder("Unknown origin of ");
            sb.append(a2);
            Object obj = a2.getClass();
            sb.append(" (");
            sb.append(obj);
            sb.append(')');
            throw new iy(sb.toString());
        }
        l50 l50Var = (l50) a2;
        j0 C = l50Var.C();
        if (C instanceof y12) {
            pg0 pg0Var = c71.a;
            f61 c = c71.c((y12) C, l50Var.i0(), l50Var.X());
            if (c != null) {
                return new d61(c);
            }
        }
        if (C instanceof l12) {
            pg0 pg0Var2 = c71.a;
            f61 a3 = c71.a((l12) C, l50Var.i0(), l50Var.X());
            if (a3 != null) {
                String str = a3.p;
                String str2 = a3.q;
                k00 i = ms0Var.i();
                i.getClass();
                if (d01.b(i)) {
                    return new d61(a3);
                }
                k00 i2 = ms0Var.i();
                i2.getClass();
                if (!d01.c(i2)) {
                    return new c61(a3);
                }
                wv wvVar = (wv) ms0Var;
                if (wvVar.x()) {
                    if (!a21.h(str, "constructor-impl") || !gy2.w0(str2, ")V")) {
                        ka1.j("Invalid signature: ", a3);
                        return null;
                    }
                } else {
                    if (!a21.h(str, "constructor-impl")) {
                        ka1.j("Invalid signature: ", a3);
                        return null;
                    }
                    rn1 y = wvVar.y();
                    y.getClass();
                    lq f = t40.f(y);
                    f.getClass();
                    String b = pq.b(f.b());
                    if (gy2.w0(str2, ")V")) {
                        String concat = yx2.T0(str2, "V").concat(b);
                        str.getClass();
                        a3 = new f61(str, concat);
                    } else if (!str2.endsWith(b)) {
                        ka1.j("Invalid signature: ", a3);
                        return null;
                    }
                }
                return new d61(a3);
            }
        }
        return a(a2);
    }
}
