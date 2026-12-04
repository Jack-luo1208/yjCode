package defpackage;

import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class t6 {
    public static final gp1 a = gp1.e("message");
    public static final gp1 b = gp1.e("replaceWith");
    public static final gp1 c = gp1.e("level");
    public static final gp1 d = gp1.e("expression");
    public static final gp1 e = gp1.e("imports");

    public static final xk a(vc1 vc1Var, String str, String str2, String str3) {
        vc1Var.getClass();
        xk xkVar = new xk(vc1Var, zw2.o, tj1.n0(new Pair(d, new xx2(str2)), new Pair(e, new lc(zc0.h, new s6(vc1Var, 0)))));
        xo0 xo0Var = zw2.m;
        Pair pair = new Pair(a, new xx2(str));
        Pair pair2 = new Pair(b, new u6((Object) xkVar));
        xo0 xo0Var2 = zw2.n;
        xo0Var2.getClass();
        return new xk(vc1Var, xo0Var, tj1.n0(pair, pair2, new Pair(c, new sd0(new lq(xo0Var2.b(), xo0Var2.a.f()), gp1.e(str3)))));
    }
}
