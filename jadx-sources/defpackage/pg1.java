package defpackage;

import android.widget.AbsListView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pg1 implements AbsListView.OnScrollListener {
    public final /* synthetic */ rg1 a;

    public pg1(rg1 rg1Var) {
        this.a = rg1Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        rg1 rg1Var = this.a;
        og1 og1Var = rg1Var.y;
        l9 l9Var = rg1Var.G;
        if (i != 1 || l9Var.getInputMethodMode() == 2 || l9Var.getContentView() == null) {
            return;
        }
        rg1Var.C.removeCallbacks(og1Var);
        og1Var.run();
    }
}
