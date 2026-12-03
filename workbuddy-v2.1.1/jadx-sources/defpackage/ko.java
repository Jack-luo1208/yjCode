package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ko implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ko(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 1:
                jd0 jd0Var = (jd0) obj;
                AccessibilityManager accessibilityManager = jd0Var.A;
                if (jd0Var.B != null && accessibilityManager != null && jd0Var.isAttachedToWindow()) {
                    accessibilityManager.addTouchExplorationStateChangeListener(jd0Var.B);
                    break;
                }
                break;
            case 2:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = tc3.a;
                view2.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                no noVar = (no) obj;
                ViewTreeObserver viewTreeObserver = noVar.E;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        noVar.E = view.getViewTreeObserver();
                    }
                    noVar.E.removeGlobalOnLayoutListener(noVar.p);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                jd0 jd0Var = (jd0) obj;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = jd0Var.B;
                if (touchExplorationStateChangeListener != null && (accessibilityManager = jd0Var.A) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                    break;
                }
                break;
            case 2:
                break;
            case 3:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) obj;
                kv0 kv0Var = hideBottomViewOnScrollBehavior.h;
                if (kv0Var != null && (accessibilityManager2 = hideBottomViewOnScrollBehavior.g) != null) {
                    accessibilityManager2.removeTouchExplorationStateChangeListener(kv0Var);
                    hideBottomViewOnScrollBehavior.h = null;
                    break;
                }
                break;
            case 4:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) obj;
                kv0 kv0Var2 = hideViewOnScrollBehavior.c;
                if (kv0Var2 != null && (accessibilityManager3 = hideViewOnScrollBehavior.b) != null) {
                    accessibilityManager3.removeTouchExplorationStateChangeListener(kv0Var2);
                    hideViewOnScrollBehavior.c = null;
                    break;
                }
                break;
            default:
                yw2 yw2Var = (yw2) obj;
                ViewTreeObserver viewTreeObserver2 = yw2Var.v;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        yw2Var.v = view.getViewTreeObserver();
                    }
                    yw2Var.v.removeGlobalOnLayoutListener(yw2Var.p);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
