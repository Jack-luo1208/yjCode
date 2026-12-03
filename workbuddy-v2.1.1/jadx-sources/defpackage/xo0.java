package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xo0 {
    public static final xo0 c = new xo0("");
    public final yo0 a;
    public transient xo0 b;

    public xo0(String str) {
        str.getClass();
        this.a = new yo0(this, str);
    }

    public xo0(yo0 yo0Var) {
        this.a = yo0Var;
    }

    public xo0(yo0 yo0Var, xo0 xo0Var) {
        this.a = yo0Var;
        this.b = xo0Var;
    }

    public final xo0 a(gp1 gp1Var) {
        gp1Var.getClass();
        return new xo0(this.a.a(gp1Var), this);
    }

    public final xo0 b() {
        xo0 xo0Var = this.b;
        if (xo0Var != null) {
            return xo0Var;
        }
        yo0 yo0Var = this.a;
        if (yo0Var.c()) {
            w82.r("root");
            return null;
        }
        yo0 yo0Var2 = yo0Var.c;
        if (yo0Var2 == null) {
            if (yo0Var.c()) {
                w82.r("root");
                return null;
            }
            yo0Var.b();
            yo0Var2 = yo0Var.c;
            yo0Var2.getClass();
        }
        xo0 xo0Var2 = new xo0(yo0Var2);
        this.b = xo0Var2;
        return xo0Var2;
    }

    public final boolean c(gp1 gp1Var) {
        gp1Var.getClass();
        yo0 yo0Var = this.a;
        yo0Var.getClass();
        String str = yo0Var.a;
        if (!yo0Var.c()) {
            int J0 = yx2.J0(str, '.', 0, 6);
            if (J0 == -1) {
                J0 = str.length();
            }
            int i = J0;
            String b = gp1Var.b();
            b.getClass();
            if (i == b.length() && gy2.y0(0, 0, i, yo0Var.a, b, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xo0) {
            return a21.h(this.a, ((xo0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
