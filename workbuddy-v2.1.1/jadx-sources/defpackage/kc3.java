package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kc3 implements View.OnApplyWindowInsetsListener {
    public wh3 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ au1 c;

    public kc3(View view, au1 au1Var) {
        this.b = view;
        this.c = au1Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        wh3 g = wh3.g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        au1 au1Var = this.c;
        if (i < 30) {
            lc3.a(windowInsets, this.b);
            if (g.equals(this.a)) {
                return au1Var.c(view, g).f();
            }
        }
        this.a = g;
        wh3 c = au1Var.c(view, g);
        if (i >= 30) {
            return c.f();
        }
        WeakHashMap weakHashMap = tc3.a;
        view.requestApplyInsets();
        return c.f();
    }
}
