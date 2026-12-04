package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ac1 extends tx2 {
    public final String o;

    public ac1(String str) {
        str.getClass();
        this.o = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ac1) && a21.h(this.o, ((ac1) obj).o);
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    public final String toString() {
        return st2.n(new StringBuilder("TypeAlias(name="), this.o, ')');
    }
}
