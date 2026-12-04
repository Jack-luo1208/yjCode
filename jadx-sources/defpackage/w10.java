package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w10 implements ey0 {
    public final /* synthetic */ x10 a;

    public w10(x10 x10Var) {
        this.a = x10Var;
    }

    @Override // defpackage.ey0
    public final hs a(ed0 ed0Var, int i, hz0 hz0Var, dy0 dy0Var) {
        ed0Var.L();
        gy0 gy0Var = ed0Var.i;
        Boolean bool = Boolean.FALSE;
        dy0Var.getClass();
        gy0 gy0Var2 = z10.a;
        x10 x10Var = this.a;
        if (gy0Var == gy0Var2) {
            j10 d = x10Var.b.d(ed0Var, dy0Var.a, i, null);
            try {
                d.getClass();
                ed0Var.L();
                int i2 = ed0Var.j;
                ed0Var.L();
                int i3 = ed0Var.k;
                int i4 = k10.p;
                k10 k10Var = new k10(d, hz0Var, i2, i3);
                if (kf.j.contains("is_rounded")) {
                    k10Var.h.put("is_rounded", bool);
                }
                d.close();
                return k10Var;
            } catch (Throwable th) {
                j10.n(d);
                throw th;
            }
        }
        if (gy0Var == z10.c || gy0Var == z10.j) {
            ed0Var.L();
            if (ed0Var.l != -1) {
                ed0Var.L();
                if (ed0Var.m != -1) {
                    ey0 ey0Var = (ey0) x10Var.d.get(gy0Var);
                    dy0Var.getClass();
                    return ey0Var != null ? ey0Var.a(ed0Var, i, hz0Var, dy0Var) : x10Var.b(ed0Var, dy0Var);
                }
            }
            throw new s00(gy0Var.a.concat(" image width or height is incorrect"), ed0Var);
        }
        if (gy0Var != z10.m) {
            if (gy0Var != gy0.c) {
                return x10Var.b(ed0Var, dy0Var);
            }
            throw new s00("unknown image format", ed0Var);
        }
        ey0 ey0Var2 = x10Var.a;
        if (ey0Var2 != null) {
            return ey0Var2.a(ed0Var, i, hz0Var, dy0Var);
        }
        return null;
    }
}
