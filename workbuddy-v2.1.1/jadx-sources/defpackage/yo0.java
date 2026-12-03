package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yo0 {
    public static final gp1 e = gp1.g("<root>");
    public final String a;
    public transient xo0 b;
    public transient yo0 c;
    public transient gp1 d;

    static {
        Pattern.compile("\\.").getClass();
    }

    public yo0(String str) {
        this.a = str;
    }

    public yo0(String str, yo0 yo0Var, gp1 gp1Var) {
        this.a = str;
        this.c = yo0Var;
        this.d = gp1Var;
    }

    public yo0(xo0 xo0Var, String str) {
        str.getClass();
        this.a = str;
        this.b = xo0Var;
    }

    public static final List e(yo0 yo0Var) {
        if (yo0Var.c()) {
            return new ArrayList();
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
        List e2 = e(yo0Var2);
        e2.add(yo0Var.f());
        return e2;
    }

    public final yo0 a(gp1 gp1Var) {
        String str;
        gp1Var.getClass();
        if (c()) {
            str = gp1Var.b();
        } else {
            str = this.a + '.' + gp1Var.b();
        }
        str.getClass();
        return new yo0(str, this, gp1Var);
    }

    public final void b() {
        String str = this.a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char charAt = str.charAt(length);
            if (charAt == '.' && !z) {
                break;
            }
            if (charAt == '`') {
                z = !z;
            } else if (charAt == '\\') {
                length--;
            }
            length--;
        }
        if (length >= 0) {
            this.d = gp1.d(str.substring(length + 1));
            this.c = new yo0(str.substring(0, length));
        } else {
            this.d = gp1.d(str);
            this.c = xo0.c.a;
        }
    }

    public final boolean c() {
        return this.a.length() == 0;
    }

    public final boolean d() {
        return this.b != null || yx2.J0(this.a, '<', 0, 6) < 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yo0) {
            return a21.h(this.a, ((yo0) obj).a);
        }
        return false;
    }

    public final gp1 f() {
        gp1 gp1Var = this.d;
        if (gp1Var != null) {
            return gp1Var;
        }
        if (c()) {
            w82.r("root");
            return null;
        }
        b();
        gp1 gp1Var2 = this.d;
        gp1Var2.getClass();
        return gp1Var2;
    }

    public final xo0 g() {
        xo0 xo0Var = this.b;
        if (xo0Var != null) {
            return xo0Var;
        }
        xo0 xo0Var2 = new xo0(this);
        this.b = xo0Var2;
        return xo0Var2;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (!c()) {
            return this.a;
        }
        String b = e.b();
        b.getClass();
        return b;
    }
}
