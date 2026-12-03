package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sq1 implements rq1 {
    public final uq1 h;
    public final yb2 i;
    public Float j;

    public sq1(uq1 uq1Var, yb2 yb2Var) {
        yb2Var.getClass();
        this.h = uq1Var;
        this.i = yb2Var;
    }

    @Override // defpackage.rq1
    public final boolean a() {
        return false;
    }

    @Override // defpackage.rq1
    public final void b(MotionEvent motionEvent) {
        ArrayList<ut0> g;
        View childAt = this.i.getChildAt(0);
        ut0 ut0Var = null;
        ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
        if (scrollView == null) {
            return;
        }
        uq1 uq1Var = this.h;
        wt0 wt0Var = uq1Var.F;
        if (wt0Var != null && (g = wt0Var.b.g(scrollView)) != null) {
            for (ut0 ut0Var2 : g) {
                if (ut0Var2 instanceof uq1) {
                    ut0Var = ut0Var2;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Float f = this.j;
        mq1 mq1Var = mq1.j;
        mq1 mq1Var2 = mq1.i;
        if (f != null) {
            float floatValue = f.floatValue() - motionEvent.getY();
            if (floatValue < 0.0f) {
                mq1Var = mq1.h;
            } else if (floatValue > 0.0f) {
                mq1Var = mq1Var2;
            }
        }
        if (ut0Var != null && ut0Var.h == 4 && (mq1Var == mq1Var2 || scrollView.canScrollVertically(-1))) {
            uq1Var.m();
        }
        this.j = Float.valueOf(motionEvent.getY());
    }

    @Override // defpackage.rq1
    public final Boolean c(ut0 ut0Var) {
        ut0Var.getClass();
        return null;
    }

    @Override // defpackage.rq1
    public final boolean d() {
        return false;
    }

    @Override // defpackage.rq1
    public final boolean e(List list, uq1 uq1Var) {
        return true;
    }

    @Override // defpackage.rq1
    public final boolean f(boolean z) {
        return false;
    }

    @Override // defpackage.rq1
    public final boolean g(MotionEvent motionEvent) {
        return true;
    }

    @Override // defpackage.rq1
    public final Boolean h(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    @Override // defpackage.rq1
    public final boolean i() {
        return true;
    }

    @Override // defpackage.rq1
    public final void j(MotionEvent motionEvent) {
    }

    @Override // defpackage.rq1
    public final void k(uq1 uq1Var, int i) {
    }

    @Override // defpackage.rq1
    public final void l(uq1 uq1Var) {
    }

    @Override // defpackage.rq1
    public final boolean m() {
        return false;
    }
}
