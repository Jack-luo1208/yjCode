package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class qh3 extends ph3 {
    public static final wh3 w;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        w = wh3.g(null, windowInsets);
    }

    public qh3(wh3 wh3Var, WindowInsets windowInsets) {
        super(wh3Var, windowInsets);
    }

    @Override // defpackage.oh3, defpackage.kh3
    public m01 F(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(vh3.a(i));
        return m01.c(insetsIgnoringVisibility);
    }

    @Override // defpackage.oh3, defpackage.kh3, defpackage.sh3
    public m01 h(int i) {
        Insets insets;
        insets = this.c.getInsets(vh3.a(i));
        return m01.c(insets);
    }

    @Override // defpackage.kh3, defpackage.sh3
    public void n(View view) {
    }

    @Override // defpackage.oh3, defpackage.kh3, defpackage.sh3
    public boolean s(int i) {
        boolean isVisible;
        isVisible = this.c.isVisible(vh3.a(i));
        return isVisible;
    }
}
