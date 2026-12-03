package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pq1 implements rq1 {
    public final uq1 h;
    public final q72 i;
    public float j;
    public float k;
    public final int l;

    public pq1(uq1 uq1Var, q72 q72Var) {
        q72Var.getClass();
        this.h = uq1Var;
        this.i = q72Var;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(q72Var.getContext());
        this.l = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
    }

    @Override // defpackage.rq1
    public final boolean a() {
        return true;
    }

    @Override // defpackage.rq1
    public final void b(MotionEvent motionEvent) {
        this.h.a(false);
        this.i.onTouchEvent(motionEvent);
        this.j = motionEvent.getX();
        this.k = motionEvent.getY();
    }

    @Override // defpackage.rq1
    public final Boolean c(ut0 ut0Var) {
        ut0Var.getClass();
        if (ut0Var instanceof uq1) {
            return null;
        }
        return Boolean.valueOf(!(ut0Var instanceof a52));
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
        if (((motionEvent.getY() - this.k) * (motionEvent.getY() - this.k)) + ((motionEvent.getX() - this.j) * (motionEvent.getX() - this.j)) < this.l) {
            this.i.j();
        }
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
