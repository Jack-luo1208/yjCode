package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class m73 {
    public abstract ib3 a();

    public abstract ed1 b();

    public abstract boolean c();

    public abstract m73 d(kd1 kd1Var);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m73)) {
            return false;
        }
        m73 m73Var = (m73) obj;
        return c() == m73Var.c() && a() == m73Var.a() && b().equals(m73Var.b());
    }

    public final int hashCode() {
        int hashCode = a().hashCode();
        if (u73.l(b())) {
            return (hashCode * 31) + 19;
        }
        return (hashCode * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == ib3.j) {
            return b().toString();
        }
        return a() + " " + b();
    }
}
