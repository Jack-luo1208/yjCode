package defpackage;

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rs implements t7 {
    public final /* synthetic */ ts a;

    public rs(ts tsVar) {
        this.a = tsVar;
    }

    @Override // defpackage.t7
    public final void a(int i) {
        ts tsVar = this.a;
        ps psVar = tsVar.t;
        ps psVar2 = tsVar.s;
        tsVar.I = i;
        wh3 wh3Var = tsVar.L;
        int d = wh3Var != null ? wh3Var.d() : 0;
        int childCount = tsVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = tsVar.getChildAt(i2);
            qs qsVar = (qs) childAt.getLayoutParams();
            ge3 b = ts.b(childAt);
            int i3 = qsVar.a;
            if (i3 == 1) {
                b.b(fr0.c(-i, 0, ((tsVar.getHeight() - ts.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((qs) childAt.getLayoutParams())).bottomMargin));
            } else if (i3 == 2) {
                b.b(Math.round((-i) * qsVar.b));
            }
        }
        tsVar.d();
        if (tsVar.z != null && d > 0) {
            tsVar.postInvalidateOnAnimation();
        }
        int height = tsVar.getHeight();
        int minimumHeight = (height - tsVar.getMinimumHeight()) - d;
        int scrimVisibleHeightTrigger = height - tsVar.getScrimVisibleHeightTrigger();
        int i4 = tsVar.I + minimumHeight;
        float f = minimumHeight;
        float abs = Math.abs(i) / f;
        float f2 = scrimVisibleHeightTrigger / f;
        float min = Math.min(1.0f, f2);
        psVar2.d = min;
        psVar2.e = ((1.0f - min) * 0.5f) + min;
        psVar2.f = i4;
        psVar2.A(abs);
        float min2 = Math.min(1.0f, f2);
        psVar.d = min2;
        psVar.e = ((1.0f - min2) * 0.5f) + min2;
        psVar.f = i4;
        psVar.A(abs);
    }
}
