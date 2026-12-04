package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClockFaceView h;

    public b(ClockFaceView clockFaceView) {
        this.h = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.h;
        ClockHandView clockHandView = clockFaceView.C;
        if (clockFaceView.isShown()) {
            clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = ((clockFaceView.getHeight() / 2) - clockHandView.k) - clockFaceView.K;
            if (height != clockFaceView.A) {
                clockFaceView.A = height;
                clockFaceView.k();
                clockHandView.s = clockFaceView.A;
                clockHandView.invalidate();
            }
        }
        return true;
    }
}
