package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fl2 {
    public final kb0 a;
    public final il2 b;
    public final dl2 c;

    public fl2(kb0 kb0Var, il2 il2Var, dl2 dl2Var) {
        kb0Var.getClass();
        il2Var.getClass();
        this.a = kb0Var;
        this.b = il2Var;
        this.c = dl2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fl2)) {
            return false;
        }
        fl2 fl2Var = (fl2) obj;
        return a21.h(this.a, fl2Var.a) && this.b == fl2Var.b && this.c.equals(fl2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewLocalData(insets=" + this.a + ", mode=" + this.b + ", edges=" + this.c + ")";
    }
}
