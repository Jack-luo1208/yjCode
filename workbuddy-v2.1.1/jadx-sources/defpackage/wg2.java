package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wg2 {
    public final Class a;
    public final xv0 b;

    public wg2(Class cls, xv0 xv0Var) {
        this.a = cls;
        this.b = xv0Var;
    }

    public final String a() {
        String replace = this.a.getName().replace('.', '/');
        replace.getClass();
        return replace.concat(".class");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wg2) {
            return a21.h(this.a, ((wg2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return wg2.class.getName() + ": " + this.a;
    }
}
