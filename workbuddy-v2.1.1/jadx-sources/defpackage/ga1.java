package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ga1 implements c81, b81 {
    public static final /* synthetic */ v91[] k = {ah2.a.f(new v02(ga1.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};
    public final h73 h;
    public final zg2 i = a21.L(null, new y0(24, this));
    public final ha1 j;

    public ga1(ha1 ha1Var, h73 h73Var) {
        Class cls;
        w71 w71Var;
        Object q;
        this.h = h73Var;
        if (ha1Var == null) {
            k00 i = h73Var.i();
            i.getClass();
            if (i instanceof rn1) {
                q = b((rn1) i);
            } else {
                if (!(i instanceof om)) {
                    ka1.e("Unknown type parameter container: ", i);
                    throw null;
                }
                k00 i2 = ((om) i).i();
                i2.getClass();
                if (i2 instanceof rn1) {
                    w71Var = b((rn1) i2);
                } else {
                    l50 l50Var = i instanceof l50 ? (l50) i : null;
                    if (l50Var == null) {
                        ka1.e("Non-class callable descriptor must be deserialized: ", i);
                        throw null;
                    }
                    i50 n = l50Var.n();
                    i61 i61Var = n instanceof i61 ? (i61) n : null;
                    wg2 wg2Var = i61Var != null ? i61Var.j : null;
                    wg2Var = wg2Var == null ? null : wg2Var;
                    if (wg2Var == null || (cls = wg2Var.a) == null) {
                        ka1.e("Container of deserialized member is not resolved: ", l50Var);
                        throw null;
                    }
                    w71Var = (w71) ah2.a.b(cls);
                }
                q = i.q(new tw2(20, w71Var), Unit.INSTANCE);
            }
            ha1Var = (ha1) q;
        }
        this.j = ha1Var;
    }

    public static w71 b(rn1 rn1Var) {
        Class j = ma3.j(rn1Var);
        w71 w71Var = (w71) (j != null ? ah2.a.b(j) : null);
        if (w71Var != null) {
            return w71Var;
        }
        ya.x("Type parameter container is not resolved: ", rn1Var.i());
        return null;
    }

    public final String a() {
        String b = this.h.getName().b();
        b.getClass();
        return b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ga1)) {
            return false;
        }
        ga1 ga1Var = (ga1) obj;
        return a21.h(this.j, ga1Var.j) && a().equals(ga1Var.a());
    }

    @Override // defpackage.c81
    public final cr f() {
        return this.h;
    }

    public final int hashCode() {
        return a().hashCode() + (this.j.hashCode() * 31);
    }

    public final String toString() {
        la1 la1Var;
        StringBuilder sb = new StringBuilder();
        int ordinal = this.h.R().ordinal();
        if (ordinal == 0) {
            la1Var = la1.h;
        } else if (ordinal == 1) {
            la1Var = la1.i;
        } else {
            if (ordinal != 2) {
                ka1.a();
                return null;
            }
            la1Var = la1.j;
        }
        int ordinal2 = la1Var.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                sb.append("in ");
            } else {
                if (ordinal2 != 2) {
                    ka1.a();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(a());
        return sb.toString();
    }
}
