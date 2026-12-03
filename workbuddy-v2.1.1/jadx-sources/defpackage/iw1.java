package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iw1 extends bg1 {
    public final /* synthetic */ jw1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw1(jw1 jw1Var, Context context) {
        super(context);
        this.q = jw1Var;
    }

    @Override // defpackage.bg1
    public final float d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // defpackage.bg1
    public final int e(int i) {
        return Math.min(100, super.e(i));
    }

    @Override // defpackage.bg1
    public final void h(View view, ef2 ef2Var) {
        jw1 jw1Var = this.q;
        int[] a = jw1Var.a(jw1Var.a.getLayoutManager(), view);
        int i = a[0];
        int i2 = a[1];
        int ceil = (int) Math.ceil(e(Math.max(Math.abs(i), Math.abs(i2))) / 0.3356d);
        if (ceil > 0) {
            ef2Var.a = i;
            ef2Var.b = i2;
            ef2Var.c = ceil;
            ef2Var.e = this.j;
            ef2Var.f = true;
        }
    }
}
