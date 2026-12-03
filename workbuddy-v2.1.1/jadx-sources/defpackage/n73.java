package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n73 implements da1 {
    public final b81 h;
    public final List i;
    public final int j;

    public n73(b81 b81Var, List list, boolean z) {
        b81Var.getClass();
        list.getClass();
        this.h = b81Var;
        this.i = list;
        this.j = z ? 1 : 0;
    }

    public final String a(boolean z) {
        String name;
        b81 b81Var = this.h;
        p71 p71Var = b81Var instanceof p71 ? (p71) b81Var : null;
        Class F = p71Var != null ? pa3.F(p71Var) : null;
        if (F == null) {
            name = b81Var.toString();
        } else if (F.isArray()) {
            name = F.equals(boolean[].class) ? "kotlin.BooleanArray" : F.equals(char[].class) ? "kotlin.CharArray" : F.equals(byte[].class) ? "kotlin.ByteArray" : F.equals(short[].class) ? "kotlin.ShortArray" : F.equals(int[].class) ? "kotlin.IntArray" : F.equals(float[].class) ? "kotlin.FloatArray" : F.equals(long[].class) ? "kotlin.LongArray" : F.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        } else if (z && F.isPrimitive()) {
            b81Var.getClass();
            name = pa3.G((p71) b81Var).getName();
        } else {
            name = F.getName();
        }
        return st2.k(name, this.i.isEmpty() ? "" : us.o0(this.i, ", ", "<", ">", new kr2(this), 24), h() ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n73)) {
            return false;
        }
        n73 n73Var = (n73) obj;
        return a21.h(this.h, n73Var.h) && a21.h(this.i, n73Var.i) && this.j == n73Var.j;
    }

    @Override // defpackage.da1
    public final List g() {
        return this.i;
    }

    @Override // defpackage.j71
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.da1
    public final boolean h() {
        return (this.j & 1) != 0;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + ((this.i.hashCode() + (this.h.hashCode() * 31)) * 31);
    }

    @Override // defpackage.da1
    public final b81 i() {
        return this.h;
    }

    public final String toString() {
        return a(false).concat(" (Kotlin reflection is not available)");
    }
}
