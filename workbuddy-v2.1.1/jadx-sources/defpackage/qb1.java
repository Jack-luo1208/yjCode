package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qb1 extends pb1 {
    public final long a;

    public qb1(long j) {
        this.a = j;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return Long.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qb1) && this.a == ((qb1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }
}
