package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lq {
    public final xo0 a;
    public final xo0 b;
    public final boolean c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lq(xo0 xo0Var, gp1 gp1Var) {
        this(xo0Var, fr0.L(gp1Var), false);
        xo0Var.getClass();
        gp1Var.getClass();
        xo0 xo0Var2 = xo0.c;
    }

    public lq(xo0 xo0Var, xo0 xo0Var2, boolean z) {
        xo0Var.getClass();
        xo0Var2.getClass();
        this.a = xo0Var;
        this.b = xo0Var2;
        this.c = z;
        xo0Var2.a.c();
    }

    public static final String c(xo0 xo0Var) {
        String str = xo0Var.a.a;
        if (!yx2.E0(str, '/')) {
            return str;
        }
        return "`" + str + '`';
    }

    public final xo0 a() {
        xo0 xo0Var = this.a;
        boolean c = xo0Var.a.c();
        xo0 xo0Var2 = this.b;
        if (c) {
            return xo0Var2;
        }
        return new xo0(xo0Var.a.a + '.' + xo0Var2.a.a);
    }

    public final String b() {
        xo0 xo0Var = this.a;
        boolean c = xo0Var.a.c();
        xo0 xo0Var2 = this.b;
        if (c) {
            return c(xo0Var2);
        }
        return gy2.A0(xo0Var.a.a, '.', '/') + "/" + c(xo0Var2);
    }

    public final lq d(gp1 gp1Var) {
        gp1Var.getClass();
        return new lq(this.a, this.b.a(gp1Var), this.c);
    }

    public final lq e() {
        xo0 b = this.b.b();
        if (b.a.c()) {
            return null;
        }
        return new lq(this.a, b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq)) {
            return false;
        }
        lq lqVar = (lq) obj;
        return a21.h(this.a, lqVar.a) && a21.h(this.b, lqVar.b) && this.c == lqVar.c;
    }

    public final gp1 f() {
        return this.b.a.f();
    }

    public final boolean g() {
        return !this.b.b().a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        boolean c = this.a.a.c();
        String b = b();
        return c ? "/".concat(b) : b;
    }
}
