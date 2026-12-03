package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rr2 {
    public final WeakReference a;
    public int b;
    public boolean c;
    public ValueAnimator d;
    public int e;
    public int f;
    public final Rect g = new Rect();
    public int h;

    public rr2(pm2 pm2Var) {
        this.a = new WeakReference(pm2Var);
    }

    public static void c(pm2 pm2Var, int i) {
        pm2Var.layout(pm2Var.getLeft(), pm2Var.getBottom() - i, pm2Var.getRight(), pm2Var.getBottom());
    }

    public final void a(AnimatorSet animatorSet, boolean z, ScreenStackFragment screenStackFragment) {
        animatorSet.addListener(new sm2(screenStackFragment, new uz1(9, b()), z ? qm2.h : qm2.i));
        animatorSet.addListener(new o2(7, this));
    }

    public final pm2 b() {
        Object obj = this.a.get();
        if (obj != null) {
            return (pm2) obj;
        }
        w82.r("[RNScreens] Screen has been destroyed and shouldn't be the subject of any animations");
        return null;
    }

    public final void d() {
        tm2 container = b().getContainer();
        if (container == null || !container.isLaidOut() || container.getHeight() <= 0) {
            return;
        }
        Rect rect = this.g;
        container.getGlobalVisibleRect(rect);
        this.f = Math.max(0, container.getRootView().getHeight() - rect.bottom);
    }

    public final void e(float f) {
        int min;
        SheetDelegate sheetDelegate;
        pm2 b = b();
        int max = Math.max(0, this.e - this.f);
        float f2 = 0.0f;
        if (max > 0) {
            dp0 fragment = b().getFragment();
            Integer h = (fragment == null || (sheetDelegate = ((ScreenStackFragment) fragment).w0) == null) ? null : sheetDelegate.h();
            if (h == null) {
                w82.r("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
                return;
            }
            if (pa3.T(b())) {
                wm2 contentWrapper = b().getContentWrapper();
                min = Math.min(Math.max(h.intValue() - (contentWrapper != null ? contentWrapper.getHeight() : 0), 0), max);
            } else {
                min = Math.min(h.intValue() - ((int) (a21.j(((Number) us.q0(b().getSheetDetents().a)).doubleValue()) * h.intValue())), max);
            }
            f2 = Math.max(0.0f, min - Math.max(0, this.h - this.f));
        }
        b.setTranslationY(f - f2);
    }
}
