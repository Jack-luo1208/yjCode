package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class mc3 {
    public static wh3 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        wh3 g = wh3.g(null, rootWindowInsets);
        sh3 sh3Var = g.a;
        sh3Var.v(g);
        View rootView = view.getRootView();
        sh3Var.d(rootView);
        sh3Var.n(rootView);
        sh3Var.o();
        return g;
    }
}
