package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vb1 extends pb1 {
    public final long a;

    public vb1(long j) {
        this.a = j;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return new w83(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vb1) && this.a == ((vb1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }
}
