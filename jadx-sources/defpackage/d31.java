package defpackage;

import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class d31 {
    public static final gp1 a = gp1.e("message");
    public static final gp1 b = gp1.e("allowedTargets");
    public static final gp1 c = gp1.e("value");
    public static final Map d = tj1.n0(new Pair(zw2.t, i51.c), new Pair(zw2.w, i51.d), new Pair(zw2.x, i51.f));

    public static oy1 a(xo0 xo0Var, e31 e31Var, l lVar) {
        uf2 a2;
        xo0Var.getClass();
        e31Var.getClass();
        lVar.getClass();
        if (xo0Var.equals(zw2.m)) {
            xo0 xo0Var2 = i51.e;
            xo0Var2.getClass();
            uf2 a3 = e31Var.a(xo0Var2);
            if (a3 != null) {
                return new l31(a3, lVar);
            }
        }
        xo0 xo0Var3 = (xo0) d.get(xo0Var);
        if (xo0Var3 == null || (a2 = e31Var.a(xo0Var3)) == null) {
            return null;
        }
        return b(lVar, a2, false);
    }

    public static oy1 b(l lVar, uf2 uf2Var, boolean z) {
        uf2Var.getClass();
        lVar.getClass();
        lq a2 = tf2.a(pa3.F(pa3.A(uf2Var.a)));
        xo0 xo0Var = i51.c;
        xo0Var.getClass();
        if (a2.equals(new lq(xo0Var.b(), xo0Var.a.f()))) {
            return new z31(uf2Var, lVar);
        }
        xo0 xo0Var2 = i51.d;
        xo0Var2.getClass();
        if (a2.equals(new lq(xo0Var2.b(), xo0Var2.a.f()))) {
            return new w31(uf2Var, lVar);
        }
        xo0 xo0Var3 = i51.f;
        xo0Var3.getClass();
        if (a2.equals(new lq(xo0Var3.b(), xo0Var3.a.f()))) {
            return new c31(lVar, uf2Var, zw2.x);
        }
        xo0 xo0Var4 = i51.e;
        xo0Var4.getClass();
        if (a2.equals(new lq(xo0Var4.b(), xo0Var4.a.f()))) {
            return null;
        }
        return new rd1(lVar, uf2Var, z);
    }
}
