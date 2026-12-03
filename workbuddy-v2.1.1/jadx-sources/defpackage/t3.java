package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t3 extends p30 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3(lf lfVar, int i) {
        super(lfVar);
        this.c = i;
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        int i2 = this.c;
        j10 j10Var = null;
        lf lfVar = this.b;
        switch (i2) {
            case 0:
                ed0 ed0Var = (ed0) obj;
                if (ed0Var == null) {
                    lfVar.e(i, null);
                    return;
                }
                if (!ed0.D(ed0Var)) {
                    ed0Var.y();
                }
                lfVar.e(i, ed0Var);
                return;
            case 1:
                j10 j10Var2 = (j10) obj;
                if ((i & 1) == 1) {
                    lfVar.e(i, j10Var2);
                    return;
                }
                return;
            case 2:
                ed0 ed0Var2 = (ed0) obj;
                try {
                    if (ed0.K(ed0Var2) && ed0Var2 != null) {
                        j10Var = j10.m(ed0Var2.h);
                    }
                    lfVar.e(i, j10Var);
                    return;
                } finally {
                    j10.n(j10Var);
                }
            default:
                if ((i & 1) == 1) {
                    lfVar.e(i, null);
                    return;
                }
                return;
        }
    }
}
