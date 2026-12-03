package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tk1 implements au1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ View i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;

    public tk1(View view, int i, int i2, int i3, int i4) {
        this.h = i;
        this.i = view;
        this.j = i2;
        this.k = i3;
        this.l = i4;
    }

    @Override // defpackage.au1
    public final wh3 c(View view, wh3 wh3Var) {
        m01 h = wh3Var.a.h(519);
        View view2 = this.i;
        int i = this.h;
        if (i >= 0) {
            view2.getLayoutParams().height = i + h.b;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(this.j + h.a, this.k + h.b, this.l + h.c, view2.getPaddingBottom());
        return wh3Var;
    }
}
