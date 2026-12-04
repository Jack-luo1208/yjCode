package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.fz2;
import defpackage.tc3;
import defpackage.u1;
import defpackage.uz1;
import defpackage.xc3;
import defpackage.yw;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends yw {
    public xc3 a;
    public boolean b;
    public boolean c;
    public int d = 2;
    public float e = 0.0f;
    public float f = 0.5f;
    public final fz2 g = new fz2(this);

    @Override // defpackage.yw
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z = this.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.b = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.b = false;
        }
        if (z) {
            if (this.a == null) {
                this.a = new xc3(coordinatorLayout.getContext(), coordinatorLayout, this.g);
            }
            if (!this.c && this.a.r(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.yw
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            tc3.m(view, 1048576);
            tc3.j(view, 0);
            if (w(view)) {
                tc3.n(view, u1.m, null, new uz1(18, this));
            }
        }
        return false;
    }

    @Override // defpackage.yw
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (this.c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.a.k(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
