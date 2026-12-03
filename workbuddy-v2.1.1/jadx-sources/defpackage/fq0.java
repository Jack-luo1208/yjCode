package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fq0 extends xe3 {
    public final ViewGroup i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq0(dp0 dp0Var, ViewGroup viewGroup, int i) {
        super(dp0Var, "Attempting to use <fragment> tag to add fragment " + dp0Var + " to container " + viewGroup);
        switch (i) {
            case 1:
                dp0Var.getClass();
                super(dp0Var, "Attempting to add fragment " + dp0Var + " to container " + viewGroup + " which is not a FragmentContainerView");
                this.i = viewGroup;
                break;
            default:
                this.i = viewGroup;
                break;
        }
    }
}
