package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l73 {
    public final h73 a;
    public final h41 b;

    public l73(h73 h73Var, h41 h41Var) {
        h73Var.getClass();
        h41Var.getClass();
        this.a = h73Var;
        this.b = h41Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l73)) {
            return false;
        }
        l73 l73Var = (l73) obj;
        return a21.h(l73Var.a, this.a) && a21.h(l73Var.b, this.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode();
        return this.b.hashCode() + (hashCode * 31) + hashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.a + ", typeAttr=" + this.b + ')';
    }
}
