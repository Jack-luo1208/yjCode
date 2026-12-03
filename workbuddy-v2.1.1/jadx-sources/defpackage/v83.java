package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v83 implements Comparable {
    public final int h;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a21.o(this.h ^ Integer.MIN_VALUE, ((v83) obj).h ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v83) {
            return this.h == ((v83) obj).h;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h);
    }

    public final String toString() {
        return String.valueOf(this.h & 4294967295L);
    }
}
