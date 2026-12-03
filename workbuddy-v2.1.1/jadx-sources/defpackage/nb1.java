package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nb1 extends pb1 {
    public final int a;

    public nb1(int i) {
        this.a = i;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return Integer.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nb1) && this.a == ((nb1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }
}
