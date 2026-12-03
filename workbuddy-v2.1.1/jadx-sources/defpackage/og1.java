package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class og1 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ rg1 i;

    public /* synthetic */ og1(rg1 rg1Var, int i) {
        this.h = i;
        this.i = rg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        rg1 rg1Var = this.i;
        switch (i) {
            case 0:
                oa0 oa0Var = rg1Var.j;
                if (oa0Var != null) {
                    oa0Var.setListSelectionHidden(true);
                    oa0Var.requestLayout();
                    break;
                }
                break;
            default:
                oa0 oa0Var2 = rg1Var.j;
                if (oa0Var2 != null && oa0Var2.isAttachedToWindow() && rg1Var.j.getCount() > rg1Var.j.getChildCount() && rg1Var.j.getChildCount() <= rg1Var.t) {
                    rg1Var.G.setInputMethodMode(2);
                    rg1Var.a();
                    break;
                }
                break;
        }
    }
}
