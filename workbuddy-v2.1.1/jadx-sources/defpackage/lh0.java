package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lh0 extends ye2 {
    public final /* synthetic */ nh0 a;

    public lh0(nh0 nh0Var) {
        this.a = nh0Var;
    }

    @Override // defpackage.ye2
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        nh0 nh0Var = this.a;
        int i3 = nh0Var.a;
        int computeVerticalScrollRange = nh0Var.s.computeVerticalScrollRange();
        int i4 = nh0Var.r;
        nh0Var.t = computeVerticalScrollRange - i4 > 0 && i4 >= i3;
        int computeHorizontalScrollRange = nh0Var.s.computeHorizontalScrollRange();
        int i5 = nh0Var.q;
        boolean z = computeHorizontalScrollRange - i5 > 0 && i5 >= i3;
        nh0Var.u = z;
        boolean z2 = nh0Var.t;
        if (!z2 && !z) {
            if (nh0Var.v != 0) {
                nh0Var.f(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i4;
            nh0Var.l = (int) ((((f / 2.0f) + computeVerticalScrollOffset) * f) / computeVerticalScrollRange);
            nh0Var.k = Math.min(i4, (i4 * i4) / computeVerticalScrollRange);
        }
        if (nh0Var.u) {
            float f2 = computeHorizontalScrollOffset;
            float f3 = i5;
            nh0Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / computeHorizontalScrollRange);
            nh0Var.n = Math.min(i5, (i5 * i5) / computeHorizontalScrollRange);
        }
        int i6 = nh0Var.v;
        if (i6 == 0 || i6 == 1) {
            nh0Var.f(1);
        }
    }
}
