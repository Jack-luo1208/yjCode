package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ub1 extends pb1 {
    public final int a;

    public ub1(int i) {
        this.a = i;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return new v83(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ub1) && this.a == ((ub1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }
}
