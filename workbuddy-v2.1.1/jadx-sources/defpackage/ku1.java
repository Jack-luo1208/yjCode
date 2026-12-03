package defpackage;

import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ku1 extends zp0 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ku1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.zp0
    public final void a(up0 up0Var, js1 js1Var) {
        int i = this.a;
        Object obj = this.b;
        js1Var.getClass();
        switch (i) {
            case 0:
                pe peVar = new pe(up0Var);
                peVar.p = true;
                peVar.k(false, (ek1) obj);
                peVar.e(true, true);
                break;
            default:
                up0Var.x(new sp0(up0Var, ((StackScreenFragment) obj).e0.getScreenKey(), -1), false);
                break;
        }
    }
}
