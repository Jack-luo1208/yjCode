package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class go0 {
    public final wn0 a;
    public final View b;
    public final ie c;
    public final c7 d;
    public bo0 e;
    public ho0 f = ho0.h;
    public boolean g;
    public final oc0 h;
    public AnimatorSet i;
    public final rz j;

    public go0(wn0 wn0Var, FrameLayout frameLayout, ie ieVar, c7 c7Var) {
        this.a = wn0Var;
        this.b = frameLayout;
        this.c = ieVar;
        this.d = c7Var;
        this.h = new oc0(5, ieVar);
        this.j = new rz(wn0Var, ieVar, new c7(13, this), 17);
    }

    public final void a() {
        boolean z = this.g;
        ho0 ho0Var = ho0.h;
        wn0 wn0Var = this.a;
        if (z) {
            if (this.f != ho0Var) {
                return;
            }
            this.f = ho0.k;
            bo0 bo0Var = this.e;
            if (bo0Var != null) {
                bo0Var.b();
            }
            wn0Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: eo0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    go0 go0Var = go0.this;
                    go0Var.a.setOnShowListener(null);
                    ie ieVar = go0Var.c;
                    c70 c70Var = (c70) ieVar.k;
                    wn0 wn0Var2 = (wn0) ieVar.j;
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) wn0Var2.findViewById(R.id.coordinator);
                    View findViewById = wn0Var2.findViewById(R.id.design_bottom_sheet);
                    if (coordinatorLayout != null && c70Var.getParent() == null && findViewById != null) {
                        int indexOfChild = coordinatorLayout.indexOfChild(findViewById);
                        if (indexOfChild >= 0) {
                            coordinatorLayout.addView(c70Var, indexOfChild);
                        } else {
                            Log.e("DimmingViewManager", "[RNScreens] BottomSheetView not found! Falling back to bottom index.");
                            coordinatorLayout.addView(c70Var, 0);
                        }
                    }
                    View view = go0Var.b;
                    if (view == null) {
                        if (go0Var.f == ho0.k) {
                            go0Var.f = ho0.j;
                            bo0 bo0Var2 = go0Var.e;
                            if (bo0Var2 != null) {
                                bo0Var2.d();
                            }
                            go0Var.a();
                            return;
                        }
                        return;
                    }
                    AnimatorSet animatorSet = go0Var.i;
                    boolean z2 = animatorSet != null && animatorSet.isRunning();
                    AnimatorSet animatorSet2 = go0Var.i;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                    }
                    AnimatorSet animatorSet3 = go0Var.i;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                    }
                    ieVar.i = true;
                    oc0 oc0Var = go0Var.h;
                    ie ieVar2 = (ie) oc0Var.i;
                    float translationY = z2 ? view.getTranslationY() : view.getHeight();
                    float alpha = z2 ? ((c70) ieVar2.k).getAlpha() : 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, 0.0f);
                    ofFloat.addUpdateListener(new kn0(view, 0));
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(alpha, 0.3f);
                    ofFloat2.addUpdateListener(new ln0(oc0Var, 0));
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ofFloat, ofFloat2);
                    animatorSet4.setDuration(250L);
                    animatorSet4.addListener(new mn0(view, translationY));
                    animatorSet4.addListener(new fo0(go0Var, animatorSet4, 0));
                    animatorSet4.start();
                    go0Var.i = animatorSet4;
                }
            });
            wn0Var.show();
            return;
        }
        if (this.f != ho0.j) {
            return;
        }
        ho0 ho0Var2 = ho0.i;
        this.f = ho0Var2;
        bo0 bo0Var2 = this.e;
        if (bo0Var2 != null) {
            bo0Var2.c();
        }
        View view = this.b;
        if (view == null || BottomSheetBehavior.D(view).N == 5) {
            wn0Var.dismiss();
            if (this.f == ho0Var2) {
                this.f = ho0Var;
                bo0 bo0Var3 = this.e;
                if (bo0Var3 != null) {
                    bo0Var3.a();
                }
                a();
                return;
            }
            return;
        }
        AnimatorSet animatorSet = this.i;
        int i = 1;
        boolean z2 = animatorSet != null && animatorSet.isRunning();
        AnimatorSet animatorSet2 = this.i;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = this.i;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        this.c.i = true;
        oc0 oc0Var = this.h;
        oc0Var.getClass();
        float translationY = z2 ? view.getTranslationY() : 0.0f;
        float alpha = z2 ? ((c70) ((ie) oc0Var.i).k).getAlpha() : 0.3f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, view.getHeight());
        ofFloat.addUpdateListener(new kn0(view, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(alpha, 0.0f);
        ofFloat2.addUpdateListener(new ln0(oc0Var, i));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(ofFloat, ofFloat2);
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new fo0(this, animatorSet4, i));
        animatorSet4.start();
        this.i = animatorSet4;
    }
}
