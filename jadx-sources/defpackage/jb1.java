package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jb1 extends pb1 {
    public final char a;

    public jb1(char c) {
        this.a = c;
    }

    @Override // defpackage.pb1
    public final Object a() {
        return Character.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jb1) && this.a == ((jb1) obj).a;
    }

    public final int hashCode() {
        return Character.hashCode(this.a);
    }
}
