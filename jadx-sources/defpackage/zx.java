package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zx extends s {
    public static final ks1 i = new ks1(15);
    public final String h;

    public zx(String str) {
        super(i);
        this.h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zx) && a21.h(this.h, ((zx) obj).h);
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return st2.n(new StringBuilder("CoroutineName("), this.h, ')');
    }
}
