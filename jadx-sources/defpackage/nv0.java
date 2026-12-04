package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nv0 extends ut0 {
    public final boolean R = true;
    public final Handler S = new Handler(Looper.getMainLooper());
    public final x4 T = new x4(25, this);
    public iy2 U = new iy2();

    public static Boolean O(View view, View view2, View view3) {
        if (view3.equals(view2)) {
            return Boolean.TRUE;
        }
        if (view3.equals(view)) {
            return Boolean.FALSE;
        }
        if (!(view3 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view3;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.getClass();
            Boolean O = O(view, view2, childAt);
            if (O != null) {
                return O;
            }
        }
        return null;
    }

    @Override // defpackage.ut0
    public final void A() {
        this.U = new iy2();
        this.S.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final boolean G(ut0 ut0Var) {
        ut0Var.getClass();
        if (!(ut0Var instanceof nv0) || ((nv0) ut0Var).N(this)) {
            return super.G(ut0Var);
        }
        View view = ut0Var.f;
        view.getClass();
        View view2 = this.f;
        view2.getClass();
        View rootView = view.getRootView();
        rootView.getClass();
        Boolean O = O(view, view2, rootView);
        O.getClass();
        return O.booleanValue();
    }

    @Override // defpackage.ut0
    public final boolean I(ut0 ut0Var) {
        ut0Var.getClass();
        if (((ut0Var instanceof nv0) && (N(ut0Var) || ((nv0) ut0Var).N(this))) || (ut0Var instanceof a52)) {
            return true;
        }
        return super.I(ut0Var);
    }

    @Override // defpackage.ut0
    public final boolean J(ut0 ut0Var) {
        ut0Var.getClass();
        if ((ut0Var instanceof nv0) && !N(ut0Var) && !((nv0) ut0Var).N(this)) {
            View view = this.f;
            view.getClass();
            View view2 = ut0Var.f;
            view2.getClass();
            View rootView = view.getRootView();
            rootView.getClass();
            Boolean O = O(view, view2, rootView);
            if (O != null) {
                return O.booleanValue();
            }
        }
        return super.J(ut0Var);
    }

    public final void M() {
        int i = this.h;
        if (i == 0) {
            e();
        } else if (i == 2) {
            m();
        } else {
            if (i != 4) {
                return;
            }
            k();
        }
    }

    public final boolean N(ut0 ut0Var) {
        View view = ut0Var.f;
        while (view != null) {
            if (view.equals(this.f)) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    @Override // defpackage.ut0
    public final boolean r() {
        return this.R;
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (motionEvent.getAction() == 0) {
            this.S.removeCallbacksAndMessages(null);
        } else {
            if (motionEvent.getAction() != 1 || this.k) {
                return;
            }
            M();
        }
    }

    @Override // defpackage.ut0
    public final void y(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (motionEvent.getAction() == 10) {
            this.S.postDelayed(this.T, 4L);
            return;
        }
        if (!this.k) {
            M();
            return;
        }
        if (this.h == 4 && motionEvent.getToolType(0) == 2) {
            this.U = n20.D(motionEvent);
            return;
        }
        if (this.h == 0) {
            if (motionEvent.getAction() == 7 || motionEvent.getAction() == 9) {
                d();
                a(false);
            }
        }
    }
}
