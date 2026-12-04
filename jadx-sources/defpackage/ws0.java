package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ws0 {
    public final xo0 a;
    public final String b;

    public ws0(xo0 xo0Var, String str) {
        xo0Var.getClass();
        this.a = xo0Var;
        this.b = str;
    }

    public final gp1 a(int i) {
        return gp1.e(this.b + i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        return st2.n(sb, this.b, 'N');
    }
}
