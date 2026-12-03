package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sb1 extends pb1 {
    public final String a;

    public sb1(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sb1) && a21.h(this.a, ((sb1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
