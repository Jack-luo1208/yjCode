package defpackage;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f21 {
    public final String a;
    public final r63 b;
    public final Function2 c;
    public final n63 d;
    public final boolean e;

    public f21(String str, r63 r63Var, Function2 function2, n63 n63Var, boolean z) {
        str.getClass();
        n63Var.getClass();
        this.a = str;
        this.b = r63Var;
        this.c = function2;
        this.d = n63Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f21) {
            f21 f21Var = (f21) obj;
            if (a21.h(this.a, f21Var.a) && this.b == f21Var.b && this.c.equals(f21Var.c) && a21.h(this.d, f21Var.d) && this.e == f21Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PropertyDescriptor(key=" + this.a + ", typeDescriptor=" + this.b + ", setter=" + this.c + ", typeConverter=" + this.d + ", isRequired=" + this.e + ")";
    }
}
