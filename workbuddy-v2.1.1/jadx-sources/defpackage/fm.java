package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fm {
    public final int a;
    public final boolean b;
    public final boolean c;

    public fm(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm)) {
            return false;
        }
        fm fmVar = (fm) obj;
        return this.a == fmVar.a && this.b == fmVar.b && this.c == fmVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jv1.b(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "CacheKey(fontSize=" + this.a + ", isTitleEmpty=" + this.b + ", applyTopInset=" + this.c + ")";
    }
}
