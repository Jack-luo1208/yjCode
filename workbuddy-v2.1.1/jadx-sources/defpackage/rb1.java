package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rb1 extends pb1 {
    public final short a;

    public rb1(short s) {
        this.a = s;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return Short.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rb1) && this.a == ((rb1) obj).a;
    }

    public final int hashCode() {
        return Short.hashCode(this.a);
    }
}
