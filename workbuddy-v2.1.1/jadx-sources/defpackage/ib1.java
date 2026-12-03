package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ib1 extends pb1 {
    public final byte a;

    public ib1(byte b) {
        this.a = b;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return Byte.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ib1) && this.a == ((ib1) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
