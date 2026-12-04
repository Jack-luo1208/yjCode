package defpackage;

import android.graphics.Paint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pm2 extends zg0 implements vm2, aq0 {
    public boolean A;
    public float B;
    public boolean C;
    public vr2 D;
    public int E;
    public int F;
    public boolean G;
    public float H;
    public boolean I;
    public boolean J;
    public boolean K;
    public an2 L;
    public String M;
    public Boolean N;
    public Boolean O;
    public boolean P;
    public final v23 m;
    public final qz2 n;
    public en2 o;
    public tm2 p;
    public km2 q;
    public boolean r;
    public nm2 s;
    public lm2 t;
    public mm2 u;
    public Integer v;
    public String w;
    public Boolean x;
    public volatile boolean y;
    public boolean z;

    public pm2(v23 v23Var) {
        super(v23Var);
        this.m = v23Var;
        this.n = new qz2(new c7(22, this));
        this.s = nm2.h;
        this.t = lm2.i;
        this.u = mm2.h;
        this.C = true;
        this.D = new vr2(zk2.w(Double.valueOf(1.0d)));
        this.E = -1;
        this.G = true;
        this.H = 24.0f;
        this.J = true;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.P = true;
    }

    public static void a(ViewGroup viewGroup) {
        int i = 0;
        while (true) {
            if (!(i < viewGroup.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            viewGroup.endViewTransition(childAt);
            if (childAt instanceof on2) {
                a(((on2) childAt).getToolbar());
            }
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
            i = i2;
        }
    }

    public static boolean b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && b((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    public final void c(boolean z) {
        if (pa3.D0(this) && (this.p instanceof jn2)) {
            if (pa3.T(this)) {
                requestLayout();
            }
            if (z) {
                f(getWidth(), getHeight(), getTop() + ((int) getTranslationY()));
            }
            an2 an2Var = this.L;
            if (an2Var != null) {
                getLeft();
                getTop();
                getRight();
                getBottom();
                tm2 tm2Var = this.p;
                tm2Var.getClass();
                an2Var.t(tm2Var.getHeight());
            }
        }
    }

    public final void d() {
        f(getWidth(), getHeight(), getTop() + ((int) getTranslationY()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        sparseArray.getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        sparseArray.getClass();
    }

    public final void e(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((viewGroup instanceof mz2) && (childAt instanceof ImageView)) {
                    viewGroup.addView(new View(getContext()));
                } else if (childAt != null) {
                    viewGroup.startViewTransition(childAt);
                }
                if (childAt instanceof on2) {
                    e(((on2) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    e((ViewGroup) childAt);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3) {
        mx2 mx2Var;
        float G = wu1.G(this, i);
        float G2 = wu1.G(this, i2);
        float G3 = wu1.G(this, i3);
        if ((this.l || Math.abs(this.i - G) >= 0.9f || Math.abs(this.j - G2) >= 0.9f || Math.abs(this.k - G3) >= 0.9f) && (mx2Var = this.h) != null) {
            this.l = false;
            this.i = G;
            this.j = G2;
            this.k = G3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", G);
            writableNativeMap.putDouble("frameHeight", G2);
            writableNativeMap.putDouble("contentOffsetX", 0.0d);
            writableNativeMap.putDouble("contentOffsetY", G3);
            mx2Var.updateState(writableNativeMap);
        }
    }

    public final km2 getActivityState() {
        return this.q;
    }

    @Override // defpackage.aq0
    public dp0 getAssociatedFragment() {
        return getFragment();
    }

    public final tm2 getContainer() {
        return this.p;
    }

    public final wm2 getContentWrapper() {
        Object obj;
        e0 e0Var = new e0(3, this);
        while (true) {
            if (!e0Var.hasNext()) {
                obj = null;
                break;
            }
            obj = e0Var.next();
            if (((View) obj) instanceof wm2) {
                break;
            }
        }
        if (obj instanceof wm2) {
            return (wm2) obj;
        }
        return null;
    }

    public final an2 getFooter() {
        return this.L;
    }

    public final dp0 getFragment() {
        en2 en2Var = this.o;
        if (en2Var != null) {
            return (ScreenFragment) en2Var;
        }
        return null;
    }

    public final en2 getFragmentWrapper() {
        return this.o;
    }

    public final on2 getHeaderConfig() {
        Object obj;
        e0 e0Var = new e0(3, this);
        while (true) {
            if (!e0Var.hasNext()) {
                obj = null;
                break;
            }
            obj = e0Var.next();
            if (((View) obj) instanceof on2) {
                break;
            }
        }
        if (obj instanceof on2) {
            return (on2) obj;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.P;
    }

    public final v23 getReactContext() {
        return this.m;
    }

    public final EventDispatcher getReactEventDispatcher() {
        getId();
        v23 v23Var = this.m;
        v23Var.getClass();
        return a21.x(v23Var);
    }

    public final lm2 getReplaceAnimation() {
        return this.t;
    }

    public final String getScreenId() {
        return this.w;
    }

    public final Integer getScreenOrientation() {
        return this.v;
    }

    public final rr2 getSheetAnimationCoordinator$react_native_screens_release() {
        return (rr2) this.n.getValue();
    }

    public final BottomSheetBehavior<pm2> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        bx bxVar = layoutParams instanceof bx ? (bx) layoutParams : null;
        yw ywVar = bxVar != null ? bxVar.a : null;
        if (ywVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) ywVar;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.G;
    }

    public final float getSheetCornerRadius() {
        return this.B;
    }

    public final boolean getSheetDefaultResizeAnimationEnabled() {
        return this.J;
    }

    public final vr2 getSheetDetents() {
        return this.D;
    }

    public final float getSheetElevation() {
        return this.H;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.C;
    }

    public final int getSheetInitialDetentIndex() {
        return this.F;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.E;
    }

    public final boolean getSheetShouldOverflowTopInset() {
        return this.I;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.K;
    }

    public final mm2 getStackAnimation() {
        return this.u;
    }

    public final nm2 getStackPresentation() {
        return this.s;
    }

    public final String getStatusBarStyle() {
        return this.M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        dp0 fragment;
        SheetDelegate sheetDelegate;
        super.onAttachedToWindow();
        if (!pa3.D0(this) || (fragment = getFragment()) == null || (sheetDelegate = ((ScreenStackFragment) fragment).w0) == null) {
            return;
        }
        p01 p01Var = p01.h;
        p01.i.add(sheetDelegate);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if ((z || this.l) && (this.p instanceof jn2) && !pa3.D0(this)) {
            f(i3 - i, i4 - i2, i2);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (pa3.D0(this)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setActivityState(km2 km2Var) {
        km2Var.getClass();
        km2 km2Var2 = this.q;
        if (km2Var == km2Var2) {
            return;
        }
        if ((this.p instanceof jn2) && km2Var2 != null && km2Var.compareTo(km2Var2) < 0) {
            w82.r("[RNScreens] activityState can only progress in NativeStack");
            return;
        }
        this.q = km2Var;
        tm2 tm2Var = this.p;
        if (tm2Var != null) {
            tm2Var.k = true;
            tm2Var.g();
        }
    }

    public final void setContainer(tm2 tm2Var) {
        this.p = tm2Var;
    }

    public final void setFooter(an2 an2Var) {
        BottomSheetBehavior<pm2> sheetBehavior;
        if (an2Var == null && this.L != null) {
            BottomSheetBehavior<pm2> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                an2 an2Var2 = this.L;
                an2Var2.getClass();
                if (an2Var2.I) {
                    sheetBehavior2.I(an2Var2.J);
                    an2Var2.I = false;
                }
            }
        } else if (an2Var != null && (sheetBehavior = getSheetBehavior()) != null) {
            an2Var.u(sheetBehavior);
        }
        this.L = an2Var;
    }

    public final void setFragmentWrapper(en2 en2Var) {
        this.o = en2Var;
    }

    public final void setGestureEnabled(boolean z) {
    }

    @Override // android.view.View
    public final void setLayerType(int i, Paint paint) {
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z) {
        this.P = z;
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            aq1.q = true;
        }
        this.O = bool;
        en2 en2Var = this.o;
        if (en2Var != null) {
            aq1.l0(this, ((ScreenFragment) en2Var).b0());
        }
    }

    public final void setReplaceAnimation(lm2 lm2Var) {
        lm2Var.getClass();
        this.t = lm2Var;
    }

    public final void setScreenId(String str) {
        this.w = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002f, code lost:
    
        if (r4.equals("portrait_up") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setScreenOrientation(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L6
            r4 = 0
            r3.v = r4
            return
        L6:
            r0 = 1
            defpackage.aq1.o = r0
            int r1 = r4.hashCode()
            r2 = -1
            switch(r1) {
                case -1894896954: goto L54;
                case 96673: goto L48;
                case 729267099: goto L3d;
                case 1430647483: goto L32;
                case 1651658175: goto L29;
                case 1730732811: goto L1d;
                case 2118770584: goto L12;
                default: goto L11;
            }
        L11:
            goto L5c
        L12:
            java.lang.String r0 = "landscape_right"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L1b
            goto L5c
        L1b:
            r0 = 0
            goto L60
        L1d:
            java.lang.String r0 = "landscape_left"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L26
            goto L5c
        L26:
            r0 = 8
            goto L60
        L29:
            java.lang.String r1 = "portrait_up"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L60
            goto L5c
        L32:
            java.lang.String r0 = "landscape"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L3b
            goto L5c
        L3b:
            r0 = 6
            goto L60
        L3d:
            java.lang.String r0 = "portrait"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L46
            goto L5c
        L46:
            r0 = 7
            goto L60
        L48:
            java.lang.String r0 = "all"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L51
            goto L5c
        L51:
            r0 = 10
            goto L60
        L54:
            java.lang.String r0 = "portrait_down"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L5e
        L5c:
            r0 = r2
            goto L60
        L5e:
            r0 = 9
        L60:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r3.v = r4
            en2 r4 = r3.o
            if (r4 == 0) goto L88
            com.swmansion.rnscreens.ScreenFragment r4 = (com.swmansion.rnscreens.ScreenFragment) r4
            android.app.Activity r4 = r4.b0()
            if (r4 != 0) goto L73
            goto L88
        L73:
            om2 r0 = defpackage.om2.h
            pm2 r3 = defpackage.aq1.w(r3, r0)
            if (r3 == 0) goto L85
            java.lang.Integer r3 = r3.getScreenOrientation()
            if (r3 == 0) goto L85
            int r2 = r3.intValue()
        L85:
            r4.setRequestedOrientation(r2)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm2.setScreenOrientation(java.lang.String):void");
    }

    public final void setSheetClosesOnTouchOutside(boolean z) {
        this.G = z;
    }

    public final void setSheetCornerRadius(float f) {
        if (this.B == f) {
            return;
        }
        this.B = f;
        this.A = true;
    }

    public final void setSheetDefaultResizeAnimationEnabled(boolean z) {
        this.J = z;
    }

    public final void setSheetDetents(vr2 vr2Var) {
        vr2Var.getClass();
        this.D = vr2Var;
    }

    public final void setSheetElevation(float f) {
        this.H = f;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z) {
        this.C = z;
    }

    public final void setSheetGrabberVisible(boolean z) {
    }

    public final void setSheetInitialDetentIndex(int i) {
        this.F = i;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i) {
        this.E = i;
    }

    public final void setSheetShouldOverflowTopInset(boolean z) {
        this.I = z;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z) {
        this.K = z;
    }

    public final void setStackAnimation(mm2 mm2Var) {
        mm2Var.getClass();
        this.u = mm2Var;
    }

    public final void setStackPresentation(nm2 nm2Var) {
        nm2Var.getClass();
        this.s = nm2Var;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.x = bool;
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            aq1.p = true;
        }
        this.N = bool;
        en2 en2Var = this.o;
        if (en2Var != null) {
            aq1.k0(this, ((ScreenFragment) en2Var).b0());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            aq1.p = true;
        }
        this.M = str;
        en2 en2Var = this.o;
        if (en2Var != null) {
            ScreenFragment screenFragment = (ScreenFragment) en2Var;
            aq1.n0(this, screenFragment.b0(), screenFragment.c0());
        }
    }

    public final void setTransitioning(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        boolean b = b(this);
        if (!b || getLayerType() == 2) {
            super.setLayerType((!z || b) ? 0 : 2, null);
        }
    }
}
