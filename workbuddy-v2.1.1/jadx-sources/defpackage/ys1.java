package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ys1 extends r30 {
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys1(ks2 ks2Var, int i) {
        super(ks2Var);
        this.j = i;
    }

    @Override // defpackage.q30, defpackage.ed1
    public final boolean k0() {
        switch (this.j) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // defpackage.q30
    public final q30 u0(ks2 ks2Var) {
        switch (this.j) {
            case 0:
                return new ys1(ks2Var, 0);
            default:
                return new ys1(ks2Var, 1);
        }
    }
}
