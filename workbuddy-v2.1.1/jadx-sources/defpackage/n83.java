package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n83 implements Comparable {
    public final byte h;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return a21.o(this.h & 255, ((n83) obj).h & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n83) {
            return this.h == ((n83) obj).h;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.h);
    }

    public final String toString() {
        return String.valueOf(this.h & 255);
    }
}
