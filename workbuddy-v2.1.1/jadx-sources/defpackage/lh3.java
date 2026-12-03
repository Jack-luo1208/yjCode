package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class lh3 extends kh3 {
    public m01 r;

    public lh3(wh3 wh3Var, WindowInsets windowInsets) {
        super(wh3Var, windowInsets);
        this.r = null;
    }

    @Override // defpackage.sh3
    public wh3 b() {
        return wh3.g(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.sh3
    public wh3 c() {
        return wh3.g(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.sh3
    public final m01 j() {
        if (this.r == null) {
            WindowInsets windowInsets = this.c;
            this.r = m01.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.r;
    }

    @Override // defpackage.sh3
    public boolean q() {
        return this.c.isConsumed();
    }

    @Override // defpackage.sh3
    public void w(m01 m01Var) {
        this.r = m01Var;
    }
}
