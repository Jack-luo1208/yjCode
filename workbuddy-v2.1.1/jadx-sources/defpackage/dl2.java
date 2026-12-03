package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dl2 {
    public final cl2 a;
    public final cl2 b;
    public final cl2 c;
    public final cl2 d;

    public dl2(cl2 cl2Var, cl2 cl2Var2, cl2 cl2Var3, cl2 cl2Var4) {
        this.a = cl2Var;
        this.b = cl2Var2;
        this.c = cl2Var3;
        this.d = cl2Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl2)) {
            return false;
        }
        dl2 dl2Var = (dl2) obj;
        return this.a == dl2Var.a && this.b == dl2Var.b && this.c == dl2Var.c && this.d == dl2Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewEdges(top=" + this.a + ", right=" + this.b + ", bottom=" + this.c + ", left=" + this.d + ")";
    }
}
