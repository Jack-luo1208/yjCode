package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hb1 extends pb1 {
    public final boolean a;

    public hb1(boolean z) {
        this.a = z;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return Boolean.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hb1) && this.a == ((hb1) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }
}
