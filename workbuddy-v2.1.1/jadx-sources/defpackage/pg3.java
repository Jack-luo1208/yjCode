package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pg3 extends ir0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ rg3 g;

    public /* synthetic */ pg3(rg3 rg3Var, int i) {
        this.f = i;
        this.g = rg3Var;
    }

    @Override // defpackage.ie3
    public final void a() {
        View view;
        int i = this.f;
        rg3 rg3Var = this.g;
        switch (i) {
            case 0:
                if (rg3Var.t && (view = rg3Var.l) != null) {
                    view.setTranslationY(0.0f);
                    rg3Var.i.setTranslationY(0.0f);
                }
                rg3Var.i.setVisibility(8);
                rg3Var.i.setTransitioning(false);
                rg3Var.x = null;
                m9 m9Var = rg3Var.p;
                if (m9Var != null) {
                    m9Var.D(rg3Var.o);
                    rg3Var.o = null;
                    rg3Var.p = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = rg3Var.h;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = tc3.a;
                    actionBarOverlayLayout.requestApplyInsets();
                    break;
                }
                break;
            default:
                rg3Var.x = null;
                rg3Var.i.requestLayout();
                break;
        }
    }
}
