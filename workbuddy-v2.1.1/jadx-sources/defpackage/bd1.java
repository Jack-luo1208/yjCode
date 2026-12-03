package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bd1 implements i50 {
    public final wg2 h;

    public bd1(wg2 wg2Var, ry1 ry1Var, h50 h50Var) {
        this.h = wg2Var;
    }

    @Override // defpackage.i50
    public final String l() {
        return st2.n(new StringBuilder("Class '"), tf2.a(this.h.a).a().a.a, '\'');
    }

    public final String toString() {
        return bd1.class.getSimpleName() + ": " + this.h;
    }
}
