package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.D = null;
                actionBarOverlayLayout.q = false;
                break;
            case BinaryTag.MAP /* 7 */:
                animator.getClass();
                ((rr2) obj).c = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.D = null;
                actionBarOverlayLayout.q = false;
                break;
            case 1:
                p5 p5Var = (p5) obj;
                ArrayList arrayList = new ArrayList(p5Var.l);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((pk1) arrayList.get(i2)).b.v;
                    if (colorStateList != null) {
                        p5Var.setTintList(colorStateList);
                    }
                }
                break;
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.Q(5);
                WeakReference weakReference = bottomSheetBehavior.W;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.W.get()).requestLayout();
                    break;
                }
                break;
            case 3:
                xa0 xa0Var = (xa0) obj;
                xa0Var.p();
                xa0Var.r.start();
                break;
            case 4:
                ((HideBottomViewOnScrollBehavior) obj).k = null;
                break;
            case BinaryTag.DOUBLE /* 5 */:
                ((HideViewOnScrollBehavior) obj).k = null;
                break;
            case BinaryTag.LIST /* 6 */:
                dk1 dk1Var = (dk1) obj;
                dk1Var.b.setTranslationY(0.0f);
                dk1Var.b(0.0f);
                break;
            case BinaryTag.MAP /* 7 */:
                animator.getClass();
                rr2 rr2Var = (rr2) obj;
                rr2Var.c = false;
                rr2Var.b().d();
                break;
            case 8:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.p.get()).requestLayout();
                    break;
                }
                break;
            default:
                ((l53) obj).n();
                animator.removeListener(this);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                p5 p5Var = (p5) obj;
                ArrayList arrayList = new ArrayList(p5Var.l);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    rk1 rk1Var = ((pk1) arrayList.get(i2)).b;
                    ColorStateList colorStateList = rk1Var.v;
                    if (colorStateList != null) {
                        p5Var.setTint(colorStateList.getColorForState(rk1Var.z, colorStateList.getDefaultColor()));
                    }
                }
                break;
            case BinaryTag.MAP /* 7 */:
                animator.getClass();
                rr2 rr2Var = (rr2) obj;
                rr2Var.c = true;
                rr2Var.d();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
