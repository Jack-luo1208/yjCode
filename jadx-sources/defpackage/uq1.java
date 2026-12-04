package defpackage;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uq1 extends ut0 {
    public static final qz2 Z = new qz2(new s5(12));
    public static final nq1 a0 = new nq1(0);
    public boolean S;
    public boolean T;
    public boolean U;
    public Boolean V;
    public View W;
    public lq1 Y;
    public final boolean R = true;
    public rq1 X = a0;

    public uq1() {
        this.E = true;
    }

    @Override // defpackage.ut0
    public final void A() {
        this.X = a0;
        this.Y = null;
        View view = this.W;
        if (view != null) {
            h10.x0(view, null);
        }
        this.W = null;
    }

    @Override // defpackage.ut0
    public final void C() {
        super.C();
        this.S = false;
        this.T = false;
        this.U = false;
        this.E = true;
        this.V = Boolean.TRUE;
    }

    @Override // defpackage.ut0
    public final boolean G(ut0 ut0Var) {
        ut0Var.getClass();
        return M(ut0Var);
    }

    @Override // defpackage.ut0
    public final boolean H(List list) {
        return this.X.e(list, this);
    }

    @Override // defpackage.ut0
    public final boolean I(ut0 ut0Var) {
        ut0Var.getClass();
        Boolean c = this.X.c(ut0Var);
        if (c != null) {
            return c.booleanValue();
        }
        if (super.I(ut0Var)) {
            return true;
        }
        if ((ut0Var instanceof uq1) && ut0Var.h == 4) {
            uq1 uq1Var = (uq1) ut0Var;
            if (uq1Var.T && !uq1Var.U) {
                return false;
            }
        }
        boolean M = M(ut0Var);
        int i = ut0Var.h;
        int i2 = this.h;
        if (!(i2 == 4 && i == 4 && M) && i2 == 4 && M) {
            return !this.X.a() || ut0Var.d > 0;
        }
        return false;
    }

    public final boolean M(ut0 ut0Var) {
        ut0Var.getClass();
        if (this.T) {
            return this.U && ut0Var.r();
        }
        return true;
    }

    public final void N() {
        View view;
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        obtain.setAction(3);
        this.X.h(this.f, obtain);
        if (this.h == 4 && this.X.m() && (view = this.f) != null) {
            view.stopNestedScroll();
        }
        obtain.recycle();
    }

    @Override // defpackage.ut0
    public final void g(MotionEvent motionEvent) {
        lq1 lq1Var = new lq1(this.D, this.I, this.k);
        if (lq1Var.equals(this.Y)) {
            return;
        }
        this.Y = lq1Var;
        super.g(motionEvent);
        this.X.l(this);
    }

    @Override // defpackage.ut0
    public final void h(int i, int i2) {
        this.Y = null;
        super.h(i, i2);
        this.X.k(this, i);
    }

    @Override // defpackage.ut0
    public final boolean r() {
        return this.R;
    }

    @Override // defpackage.ut0
    public final void v() {
        N();
    }

    @Override // defpackage.ut0
    public final void w() {
        N();
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        View view = this.f;
        view.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int i = this.h;
        if (actionMasked == 1) {
            if (i != 0 || this.X.g(motionEvent)) {
                this.X.h(view, motionEvent);
                if (this.h == 4 && this.X.m()) {
                    view.stopNestedScroll();
                }
                if (this.h == 4 && this.X.d()) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    viewGroup.requestDisallowInterceptTouchEvent(true);
                    viewGroup.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                int i2 = this.h;
                if ((i2 == 0 || i2 == 2) && this.X.n(view)) {
                    a(false);
                }
                if (this.h == 0) {
                    e();
                } else {
                    k();
                }
            } else {
                e();
            }
            this.X.j(motionEvent);
            return;
        }
        if (i != 0 && i != 2) {
            if (i == 4) {
                this.X.h(view, motionEvent);
                return;
            }
            return;
        }
        if (i != 2 && this.X.g(motionEvent)) {
            d();
        }
        if (this.S) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
            }
            this.X.h(view, motionEvent);
            a(false);
            return;
        }
        boolean z = (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
        rq1 rq1Var = this.X;
        if (z) {
            rq1Var.h(view, motionEvent);
            a(false);
        } else if (rq1Var.i()) {
            this.X.b(motionEvent);
        }
    }

    @Override // defpackage.ut0
    public final void z() {
        View view;
        KeyEvent.Callback callback = this.f;
        if (callback instanceof rq1) {
            this.X = (rq1) callback;
        } else if (callback instanceof q72) {
            this.X = new pq1(this, (q72) callback);
        } else if (callback instanceof yb2) {
            this.X = new sq1(this, (yb2) callback);
        } else {
            int i = 2;
            if (callback instanceof ab2) {
                this.X = new nq1(i);
            } else if (callback instanceof b82) {
                this.X = new nq1(i);
            } else if (callback instanceof pc2) {
                this.X = new tq1();
            } else if (callback instanceof ad2) {
                this.X = new nq1(1);
            }
        }
        Boolean bool = this.V;
        if (bool == null || (view = this.f) == null || !h10.x0(view, bool)) {
            return;
        }
        this.W = view;
    }
}
