package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class bv {
    public final Object a;

    public bv(Object obj) {
        this.a = obj;
    }

    public abstract ed1 a(vn1 vn1Var);

    public Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object b = b();
        bv bvVar = obj instanceof bv ? (bv) obj : null;
        return a21.h(b, bvVar != null ? bvVar.b() : null);
    }

    public final int hashCode() {
        Object b = b();
        if (b != null) {
            return b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
