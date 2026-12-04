package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q7 extends j1 {
    public final /* synthetic */ u7 d;
    public final /* synthetic */ CoordinatorLayout e;
    public final /* synthetic */ AppBarLayout$BaseBehavior f;

    public q7(u7 u7Var, CoordinatorLayout coordinatorLayout, AppBarLayout$BaseBehavior appBarLayout$BaseBehavior) {
        this.f = appBarLayout$BaseBehavior;
        this.d = u7Var;
        this.e = coordinatorLayout;
    }

    @Override // defpackage.j1
    public final void d(View view, b2 b2Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, b2Var.a);
        b2Var.k(ScrollView.class.getName());
        u7 u7Var = this.d;
        if (u7Var.getTotalScrollRange() == 0) {
            return;
        }
        CoordinatorLayout coordinatorLayout = this.e;
        AppBarLayout$BaseBehavior appBarLayout$BaseBehavior = this.f;
        View y = AppBarLayout$BaseBehavior.y(appBarLayout$BaseBehavior, coordinatorLayout);
        if (y == null) {
            return;
        }
        int childCount = u7Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((s7) u7Var.getChildAt(i).getLayoutParams()).a != 0) {
                if (appBarLayout$BaseBehavior.B() != (-u7Var.getTotalScrollRange())) {
                    b2Var.b(u1.i);
                    b2Var.p(true);
                }
                if (appBarLayout$BaseBehavior.B() != 0) {
                    if (!y.canScrollVertically(-1)) {
                        b2Var.b(u1.j);
                        b2Var.p(true);
                        return;
                    } else {
                        if ((-u7Var.getDownNestedPreScrollRange()) != 0) {
                            b2Var.b(u1.j);
                            b2Var.p(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // defpackage.j1
    public final boolean g(View view, int i, Bundle bundle) {
        u7 u7Var = this.d;
        if (i == 4096) {
            u7Var.setExpanded(false);
            return true;
        }
        if (i != 8192) {
            return super.g(view, i, bundle);
        }
        AppBarLayout$BaseBehavior appBarLayout$BaseBehavior = this.f;
        if (appBarLayout$BaseBehavior.B() != 0) {
            CoordinatorLayout coordinatorLayout = this.e;
            View y = AppBarLayout$BaseBehavior.y(appBarLayout$BaseBehavior, coordinatorLayout);
            if (!y.canScrollVertically(-1)) {
                u7Var.setExpanded(true);
                return true;
            }
            int i2 = -u7Var.getDownNestedPreScrollRange();
            if (i2 != 0) {
                appBarLayout$BaseBehavior.o(coordinatorLayout, this.d, y, 0, i2, new int[]{0, 0}, 1);
                return true;
            }
        }
        return false;
    }
}
