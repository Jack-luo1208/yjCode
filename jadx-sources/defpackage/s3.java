package defpackage;

import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s3 extends zp0 {
    public final StackScreenFragment a;
    public final int b;
    public final boolean c;

    public s3(StackScreenFragment stackScreenFragment, int i, boolean z) {
        this.a = stackScreenFragment;
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.zp0
    public final void a(up0 up0Var, js1 js1Var) {
        js1Var.getClass();
        pe peVar = new pe(up0Var);
        peVar.p = true;
        boolean z = this.c;
        StackScreenFragment stackScreenFragment = this.a;
        if (z) {
            String screenKey = stackScreenFragment.e0.getScreenKey();
            if (!peVar.h) {
                w82.r("This FragmentTransaction is not allowed to be added to the back stack.");
                return;
            } else {
                peVar.g = true;
                peVar.i = screenKey;
            }
        }
        peVar.h(this.b, stackScreenFragment, null, 1);
        up0 up0Var2 = stackScreenFragment.A;
        if (up0Var2 != null && up0Var2 != peVar.r) {
            ya.e(stackScreenFragment, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        } else {
            peVar.b(new gq0(8, stackScreenFragment));
            peVar.e(true, true);
        }
    }
}
