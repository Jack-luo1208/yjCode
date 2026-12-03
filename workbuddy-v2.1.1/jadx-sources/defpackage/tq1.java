package defpackage;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tq1 implements rq1 {
    @Override // defpackage.rq1
    public final boolean a() {
        return false;
    }

    @Override // defpackage.rq1
    public final void b(MotionEvent motionEvent) {
    }

    @Override // defpackage.rq1
    public final Boolean c(ut0 ut0Var) {
        ut0Var.getClass();
        return Boolean.FALSE;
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
        return false;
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

    @Override // defpackage.rq1
    public final boolean n(View view) {
        view.getClass();
        return view instanceof pc2;
    }
}
