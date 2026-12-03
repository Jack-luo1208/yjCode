package defpackage;

import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class s33 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Toolbar i;

    public /* synthetic */ s33(Toolbar toolbar, int i) {
        this.h = i;
        this.i = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Toolbar toolbar = this.i;
        switch (i) {
            case 0:
                v33 v33Var = toolbar.T;
                lm1 lm1Var = v33Var == null ? null : v33Var.i;
                if (lm1Var != null) {
                    lm1Var.collapseActionView();
                    break;
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}
