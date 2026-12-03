package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class h32 {
    public final hp1 a;
    public final vn0 b;
    public final xt2 c;

    public h32(hp1 hp1Var, vn0 vn0Var, xt2 xt2Var) {
        this.a = hp1Var;
        this.b = vn0Var;
        this.c = xt2Var;
    }

    public abstract xo0 a();

    public final String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
