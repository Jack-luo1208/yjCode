package defpackage;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wm2 extends ad2 {
    public vm2 D;

    public final vm2 getDelegate$react_native_screens_release() {
        return this.D;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vm2 vm2Var = this.D;
        if (vm2Var != null) {
            pm2 pm2Var = (pm2) vm2Var;
            int i5 = i4 - i2;
            BottomSheetBehavior<pm2> sheetBehavior = pm2Var.getSheetBehavior();
            if (pa3.D0(pm2Var) && pa3.T(pm2Var) && sheetBehavior != null) {
                int i6 = sheetBehavior.l;
                int i7 = 0;
                int i8 = 1;
                boolean z2 = i6 == 0;
                if (i6 != i5) {
                    if (z2) {
                        sheetBehavior.J = true;
                        sheetBehavior.L(true);
                        sheetBehavior.P(3);
                        sheetBehavior.l = i5;
                        pm2Var.requestLayout();
                        return;
                    }
                    if (!pm2Var.J) {
                        int l0 = pa3.l0(pm2Var, i5, pm2Var.getTranslationY());
                        sheetBehavior.l = l0;
                        pm2Var.layout(pm2Var.getLeft(), pm2Var.getBottom() - l0, pm2Var.getRight(), pm2Var.getBottom());
                        pm2Var.getParent().requestLayout();
                        pm2Var.f(pm2Var.getWidth(), l0, pm2Var.getTop() + ((int) pm2Var.getTranslationY()));
                        return;
                    }
                    rr2 sheetAnimationCoordinator$react_native_screens_release = pm2Var.getSheetAnimationCoordinator$react_native_screens_release();
                    sheetAnimationCoordinator$react_native_screens_release.getClass();
                    float translationY = sheetAnimationCoordinator$react_native_screens_release.b().getTranslationY();
                    int l02 = pa3.l0(sheetAnimationCoordinator$react_native_screens_release.b(), i6, translationY);
                    int l03 = pa3.l0(sheetAnimationCoordinator$react_native_screens_release.b(), i5, translationY);
                    if (sheetAnimationCoordinator$react_native_screens_release.c || sheetAnimationCoordinator$react_native_screens_release.b > 0) {
                        sheetBehavior.l = l03;
                        rr2.c(sheetAnimationCoordinator$react_native_screens_release.b(), l03);
                        pm2 b = sheetAnimationCoordinator$react_native_screens_release.b();
                        b.getParent().requestLayout();
                        b.d();
                        return;
                    }
                    float f = l03 - l02;
                    if (f == 0.0f) {
                        return;
                    }
                    if (f <= 0.0f) {
                        float f2 = translationY - f;
                        ValueAnimator valueAnimator = sheetAnimationCoordinator$react_native_screens_release.d;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                        }
                        ValueAnimator valueAnimator2 = sheetAnimationCoordinator$react_native_screens_release.d;
                        if (valueAnimator2 != null) {
                            valueAnimator2.removeAllUpdateListeners();
                        }
                        ValueAnimator valueAnimator3 = sheetAnimationCoordinator$react_native_screens_release.d;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        sheetAnimationCoordinator$react_native_screens_release.d = null;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, f2);
                        ofFloat.addListener(new qr2(sheetBehavior, l03, sheetAnimationCoordinator$react_native_screens_release, translationY));
                        ofFloat.addUpdateListener(new or2(sheetAnimationCoordinator$react_native_screens_release, i8));
                        ofFloat.start();
                        sheetAnimationCoordinator$react_native_screens_release.d = ofFloat;
                        return;
                    }
                    pm2 b2 = sheetAnimationCoordinator$react_native_screens_release.b();
                    b2.setTranslationY(b2.getTranslationY() + f);
                    ValueAnimator valueAnimator4 = sheetAnimationCoordinator$react_native_screens_release.d;
                    if (valueAnimator4 != null) {
                        valueAnimator4.removeAllListeners();
                    }
                    ValueAnimator valueAnimator5 = sheetAnimationCoordinator$react_native_screens_release.d;
                    if (valueAnimator5 != null) {
                        valueAnimator5.removeAllUpdateListeners();
                    }
                    ValueAnimator valueAnimator6 = sheetAnimationCoordinator$react_native_screens_release.d;
                    if (valueAnimator6 != null) {
                        valueAnimator6.cancel();
                    }
                    sheetAnimationCoordinator$react_native_screens_release.d = null;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sheetAnimationCoordinator$react_native_screens_release.b().getTranslationY(), translationY);
                    ofFloat2.addListener(new pr2(sheetBehavior, l03, sheetAnimationCoordinator$react_native_screens_release));
                    ofFloat2.addUpdateListener(new or2(sheetAnimationCoordinator$react_native_screens_release, i7));
                    ofFloat2.start();
                    sheetAnimationCoordinator$react_native_screens_release.d = ofFloat2;
                }
            }
        }
    }

    public final void setDelegate$react_native_screens_release(vm2 vm2Var) {
        this.D = vm2Var;
    }
}
