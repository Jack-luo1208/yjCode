package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w83 implements Comparable {
    public final long h;

    public static String a(long j) {
        if (j >= 0) {
            pa3.d(10);
            String l = Long.toString(j, 10);
            l.getClass();
            return l;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        pa3.d(10);
        String l2 = Long.toString(j2, 10);
        l2.getClass();
        pa3.d(10);
        String l3 = Long.toString(j3, 10);
        l3.getClass();
        return l2.concat(l3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a21.p(this.h ^ Long.MIN_VALUE, ((w83) obj).h ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w83) {
            return this.h == ((w83) obj).h;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.h);
    }

    public final String toString() {
        return a(this.h);
    }
}
