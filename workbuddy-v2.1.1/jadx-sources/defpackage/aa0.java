package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class aa0 implements View.OnApplyWindowInsetsListener {
    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ga0 ga0Var = (ga0) view;
        boolean z = false;
        boolean z2 = windowInsets.getSystemWindowInsetTop() > 0;
        ga0Var.D = windowInsets;
        ga0Var.E = z2;
        if (!z2 && ga0Var.getBackground() == null) {
            z = true;
        }
        ga0Var.setWillNotDraw(z);
        ga0Var.requestLayout();
        return windowInsets.consumeSystemWindowInsets();
    }
}
