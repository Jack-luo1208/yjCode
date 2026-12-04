package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i61 implements i50 {
    public final v51 h;
    public final v51 i;
    public final wg2 j;

    public i61(wg2 wg2Var, c22 c22Var, h61 h61Var, boolean z, h50 h50Var) {
        wg2Var.getClass();
        c22Var.getClass();
        h61Var.getClass();
        v51 v51Var = new v51(v51.e(tf2.a(wg2Var.a)));
        xv0 xv0Var = wg2Var.b;
        v51 v51Var2 = null;
        String str = ((wc1) xv0Var.c) != wc1.MULTIFILE_CLASS_PART ? null : (String) xv0Var.h;
        if (str != null && str.length() > 0) {
            v51Var2 = v51.c(str);
        }
        this.h = v51Var;
        this.i = v51Var2;
        this.j = wg2Var;
        it0 it0Var = b71.m;
        it0Var.getClass();
        Integer num = (Integer) zk2.m(c22Var, it0Var);
        if (num != null) {
            h61Var.getString(num.intValue());
        }
    }

    public final lq a() {
        xo0 xo0Var;
        v51 v51Var = this.h;
        String str = v51Var.a;
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == -1) {
            xo0Var = xo0.c;
            if (xo0Var == null) {
                v51.a(9);
                throw null;
            }
        } else {
            xo0Var = new xo0(str.substring(0, lastIndexOf).replace('/', '.'));
        }
        String d = v51Var.d();
        d.getClass();
        return new lq(xo0Var, gp1.e(yx2.b1(d, '/')));
    }

    @Override // defpackage.i50
    public final String l() {
        return st2.n(new StringBuilder("Class '"), a().a().a.a, '\'');
    }

    public final String toString() {
        return i61.class.getSimpleName() + ": " + this.h;
    }
}
