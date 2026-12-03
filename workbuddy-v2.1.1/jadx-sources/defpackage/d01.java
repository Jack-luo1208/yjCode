package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class d01 {
    public static final /* synthetic */ int a = 0;

    static {
        xo0 xo0Var = new xo0("kotlin.jvm.JvmInline");
        xo0Var.b();
        gp1 f = xo0Var.a.f();
        xo0 xo0Var2 = xo0.c;
        fr0.L(f).a.c();
        new xo0("kotlin.jvm.JvmName");
    }

    public static final boolean a(om omVar) {
        va3 p0;
        omVar.getClass();
        if (!(omVar instanceof u02)) {
            return false;
        }
        r02 I0 = ((u02) omVar).I0();
        I0.getClass();
        if (I0.z() != null) {
            return false;
        }
        k00 i = I0.i();
        rn1 rn1Var = i instanceof rn1 ? (rn1) i : null;
        if (rn1Var == null || (p0 = rn1Var.p0()) == null) {
            return false;
        }
        gp1 name = I0.getName();
        name.getClass();
        return p0.a(name);
    }

    public static final boolean b(k00 k00Var) {
        k00Var.getClass();
        return (k00Var instanceof rn1) && (((rn1) k00Var).p0() instanceof c01);
    }

    public static final boolean c(k00 k00Var) {
        k00Var.getClass();
        return (k00Var instanceof rn1) && (((rn1) k00Var).p0() instanceof qo1);
    }

    public static final boolean d(fb3 fb3Var) {
        if (fb3Var.z() != null) {
            return false;
        }
        k00 i = fb3Var.i();
        gp1 gp1Var = null;
        rn1 rn1Var = i instanceof rn1 ? (rn1) i : null;
        if (rn1Var != null) {
            int i2 = t40.a;
            va3 p0 = rn1Var.p0();
            c01 c01Var = p0 instanceof c01 ? (c01) p0 : null;
            if (c01Var != null) {
                gp1Var = c01Var.a;
            }
        }
        return a21.h(gp1Var, fb3Var.getName());
    }

    public static final boolean e(k00 k00Var) {
        k00Var.getClass();
        return b(k00Var) || c(k00Var);
    }

    public static final boolean f(ed1 ed1Var) {
        ed1Var.getClass();
        cr c = ed1Var.h0().c();
        return (c == null || !c(c) || u73.e(ed1Var)) ? false : true;
    }

    public static final ks2 g(ed1 ed1Var) {
        ed1Var.getClass();
        cr c = ed1Var.h0().c();
        rn1 rn1Var = c instanceof rn1 ? (rn1) c : null;
        if (rn1Var != null) {
            int i = t40.a;
            va3 p0 = rn1Var.p0();
            c01 c01Var = p0 instanceof c01 ? (c01) p0 : null;
            if (c01Var != null) {
                return (ks2) c01Var.b;
            }
        }
        return null;
    }
}
