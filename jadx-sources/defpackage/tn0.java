package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tn0 extends ad2 {
    public rn0 D;
    public int E;

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        if (i5 != this.E) {
            this.E = i5;
            rn0 rn0Var = this.D;
            if (rn0Var != null) {
                yb ybVar = (yb) rn0Var;
                if (ybVar.f != i5) {
                    ybVar.f = i5;
                    ybVar.i();
                }
            }
        }
    }

    public void setContentSizeChangeDelegate(rn0 rn0Var) {
        this.D = rn0Var;
    }
}
