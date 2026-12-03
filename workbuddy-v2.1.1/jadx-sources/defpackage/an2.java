package defpackage;

import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class an2 extends ad2 {
    public final ReactContext D;
    public int E;
    public boolean F;
    public float G;
    public int H;
    public boolean I;
    public final cj J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an2(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        this.D = v23Var;
        this.J = new cj(4, this);
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.E > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final pm2 getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof pm2) {
            return (pm2) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<pm2> getSheetBehavior() {
        pm2 screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent.getSheetBehavior();
        }
        ya.i("Required value was null.");
        return null;
    }

    public final ReactContext getReactContext() {
        return this.D;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<pm2> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            u(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<pm2> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null || !this.I) {
            return;
        }
        sheetBehavior.I(this.J);
        this.I = false;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getHasReceivedInitialLayoutFromParent()) {
            int i5 = this.E;
            int i6 = i4 - i2;
            BottomSheetBehavior<pm2> sheetBehavior = getSheetBehavior();
            if (sheetBehavior != null) {
                s(i5, i6, v(sheetBehavior.N), this.H);
            } else {
                ya.i("Required value was null.");
            }
        }
    }

    public final void r(wh3 wh3Var) {
        wh3Var.getClass();
        int i = wh3Var.a.h(8).d;
        pm2 screenParent = getScreenParent();
        this.H = (int) (i + (screenParent != null ? screenParent.getTranslationY() : 0.0f));
        s(this.E, getReactHeight(), w(this.G), this.H);
    }

    public final void s(int i, int i2, int i3, int i4) {
        int max = ((i - i2) - i3) - Math.max(i4, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(max, 0));
        setBottom(getTop() + reactHeight);
    }

    public final void t(int i) {
        this.E = i;
        int reactHeight = getReactHeight();
        BottomSheetBehavior<pm2> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            s(i, reactHeight, v(sheetBehavior.N), 0);
        } else {
            ya.i("Required value was null.");
        }
    }

    public final void u(BottomSheetBehavior bottomSheetBehavior) {
        if (this.I) {
            return;
        }
        bottomSheetBehavior.w(this.J);
        this.I = true;
    }

    public final int v(int i) {
        BottomSheetBehavior<pm2> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null) {
            ya.i("Required value was null.");
            return 0;
        }
        if (i == 3) {
            return sheetBehavior.F();
        }
        if (i == 4) {
            return this.E - (sheetBehavior.f ? -1 : sheetBehavior.e);
        }
        if (i == 5) {
            return this.E;
        }
        if (i == 6) {
            return (int) ((1.0f - sheetBehavior.F) * this.E);
        }
        ya.i("[RNScreens] use of stable-state method for unstable state");
        return 0;
    }

    public final int w(float f) {
        pm2 screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent.getTop();
        }
        return (int) ((f * v(3)) + ((1.0f - f) * v(4)));
    }
}
