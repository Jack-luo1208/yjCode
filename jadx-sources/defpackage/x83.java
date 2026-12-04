package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x83 implements Comparable {
    public final short h;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return a21.o(this.h & 65535, ((x83) obj).h & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x83) {
            return this.h == ((x83) obj).h;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.h);
    }

    public final String toString() {
        return String.valueOf(this.h & 65535);
    }
}
