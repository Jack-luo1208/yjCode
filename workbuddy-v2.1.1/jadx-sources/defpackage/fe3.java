package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class fe3 extends yw {
    public ge3 a;
    public int b = 0;

    public fe3() {
    }

    public fe3(int i) {
    }

    @Override // defpackage.yw
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        x(coordinatorLayout, view, i);
        if (this.a == null) {
            this.a = new ge3(view);
        }
        ge3 ge3Var = this.a;
        View view2 = ge3Var.a;
        ge3Var.b = view2.getTop();
        ge3Var.c = view2.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        this.a.b(i2);
        this.b = 0;
        return true;
    }

    public final int w() {
        ge3 ge3Var = this.a;
        if (ge3Var != null) {
            return ge3Var.d;
        }
        return 0;
    }

    public void x(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.q(view, i);
    }
}
