package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tb1 extends pb1 {
    public final byte a;

    public tb1(byte b) {
        this.a = b;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return new n83(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tb1) && this.a == ((tb1) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
