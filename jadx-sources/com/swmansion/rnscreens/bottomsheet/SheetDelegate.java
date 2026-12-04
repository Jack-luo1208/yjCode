package com.swmansion.rnscreens.bottomsheet;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.a21;
import defpackage.an2;
import defpackage.aq1;
import defpackage.au1;
import defpackage.dp0;
import defpackage.hf1;
import defpackage.ka1;
import defpackage.lc3;
import defpackage.lf1;
import defpackage.m01;
import defpackage.mc3;
import defpackage.nf1;
import defpackage.p01;
import defpackage.pa3;
import defpackage.pm2;
import defpackage.rr2;
import defpackage.sh3;
import defpackage.sr2;
import defpackage.st2;
import defpackage.tc3;
import defpackage.tr2;
import defpackage.vr2;
import defpackage.w82;
import defpackage.wa1;
import defpackage.wh3;
import defpackage.xa1;
import defpackage.ya1;
import defpackage.zk2;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/bottomsheet/SheetDelegate;", "Llf1;", "Lau1;", "sr2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SheetDelegate implements lf1, au1 {
    public final pm2 h;
    public boolean i;
    public zk2 j = xa1.h;
    public int k;
    public int l;
    public final sr2 m;
    public final sr2 n;
    public View o;

    public SheetDelegate(pm2 pm2Var) {
        this.h = pm2Var;
        this.l = pm2Var.getSheetInitialDetentIndex();
        pm2Var.getSheetDetents().e(pm2Var.getSheetInitialDetentIndex());
        sr2 sr2Var = new sr2(this, 1);
        this.m = sr2Var;
        this.n = new sr2(this, 0);
        pm2Var.getFragment();
        dp0 fragment = pm2Var.getFragment();
        fragment.getClass();
        fragment.W.a(this);
        BottomSheetBehavior<pm2> sheetBehavior = pm2Var.getSheetBehavior();
        if (sheetBehavior != null) {
            sheetBehavior.w(sr2Var);
        } else {
            w82.r("[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only.");
            throw null;
        }
    }

    public static void a(SheetDelegate sheetDelegate, BottomSheetBehavior bottomSheetBehavior, zk2 zk2Var, int i) {
        int c;
        int c2;
        if ((i & 2) != 0) {
            zk2Var = xa1.h;
        }
        int i2 = sheetDelegate.l;
        sr2 sr2Var = sheetDelegate.n;
        pm2 pm2Var = sheetDelegate.h;
        Integer h = sheetDelegate.h();
        if (h == null) {
            w82.r("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
            return;
        }
        bottomSheetBehavior.N(true);
        bottomSheetBehavior.K = true;
        bottomSheetBehavior.w(sheetDelegate.m);
        an2 footer = pm2Var.getFooter();
        if (footer != null) {
            footer.u(bottomSheetBehavior);
        }
        if (zk2Var instanceof xa1) {
            int size = pm2Var.getSheetDetents().a.size();
            if (size == 1) {
                if (pa3.T(pm2Var)) {
                    pm2Var.getSheetDetents().getClass();
                    c2 = vr2.d(pm2Var);
                } else {
                    c2 = pm2Var.getSheetDetents().c(h.intValue());
                }
                Boolean valueOf = Boolean.valueOf(pm2Var.getSheetShouldOverflowTopInset());
                bottomSheetBehavior.J = true;
                bottomSheetBehavior.L(true);
                bottomSheetBehavior.P(3);
                bottomSheetBehavior.l = c2;
                bottomSheetBehavior.n = valueOf.booleanValue();
                return;
            }
            if (size == 2) {
                aq1.E0(bottomSheetBehavior, Integer.valueOf(pm2Var.getSheetDetents().e(i2)), Integer.valueOf(pm2Var.getSheetDetents().b(0, h.intValue())), Integer.valueOf(pm2Var.getSheetDetents().c(h.intValue())), Boolean.valueOf(pm2Var.getSheetShouldOverflowTopInset()));
                return;
            }
            if (size != 3) {
                w82.r(st2.g("[RNScreens] Invalid detent count ", pm2Var.getSheetDetents().a.size(), ". Expected at most 3."));
                return;
            }
            int e = pm2Var.getSheetDetents().e(i2);
            int b = pm2Var.getSheetDetents().b(0, h.intValue());
            List list = pm2Var.getSheetDetents().a;
            if (list.size() < 3) {
                w82.r("[RNScreens] At least 3 detents required for halfExpandedRatio.");
                return;
            } else {
                aq1.C0(bottomSheetBehavior, Integer.valueOf(e), Integer.valueOf(b), Integer.valueOf(pm2Var.getSheetDetents().c(h.intValue())), Float.valueOf((float) (((Number) list.get(1)).doubleValue() / ((Number) list.get(2)).doubleValue())), Integer.valueOf(pm2Var.getSheetDetents().a(h.intValue(), sheetDelegate.k, pm2Var.getSheetShouldOverflowTopInset())), Boolean.valueOf(pm2Var.getSheetShouldOverflowTopInset()));
                return;
            }
        }
        if (zk2Var instanceof ya1) {
            boolean z = ((ya1) zk2Var).h != 0;
            int size2 = pm2Var.getSheetDetents().a.size();
            if (size2 == 1) {
                bottomSheetBehavior.w(sr2Var);
                return;
            }
            if (size2 == 2) {
                if (z) {
                    aq1.F0(bottomSheetBehavior, null, null, null, 14);
                } else {
                    aq1.F0(bottomSheetBehavior, null, null, null, 15);
                }
                bottomSheetBehavior.w(sr2Var);
                return;
            }
            if (size2 != 3) {
                w82.r(st2.g("[RNScreens] Invalid detent count ", pm2Var.getSheetDetents().a.size(), ". Expected at most 3."));
                return;
            }
            if (z) {
                aq1.D0(bottomSheetBehavior, null, null, null, null, null, 62);
            } else {
                aq1.D0(bottomSheetBehavior, null, null, null, null, null, 63);
            }
            bottomSheetBehavior.w(sr2Var);
            return;
        }
        if (!(zk2Var instanceof wa1)) {
            ka1.a();
            return;
        }
        bottomSheetBehavior.I(sr2Var);
        int size3 = pm2Var.getSheetDetents().a.size();
        if (size3 == 1) {
            if (pa3.T(pm2Var)) {
                pm2Var.getSheetDetents().getClass();
                c = vr2.d(pm2Var);
            } else {
                c = pm2Var.getSheetDetents().c(h.intValue());
            }
            boolean sheetShouldOverflowTopInset = pm2Var.getSheetShouldOverflowTopInset();
            bottomSheetBehavior.J = true;
            bottomSheetBehavior.L(true);
            bottomSheetBehavior.l = c;
            bottomSheetBehavior.n = sheetShouldOverflowTopInset;
            return;
        }
        if (size3 == 2) {
            aq1.F0(bottomSheetBehavior, Integer.valueOf(pm2Var.getSheetDetents().b(0, h.intValue())), Integer.valueOf(pm2Var.getSheetDetents().c(h.intValue())), Boolean.valueOf(pm2Var.getSheetShouldOverflowTopInset()), 1);
            return;
        }
        if (size3 != 3) {
            w82.r(st2.g("[RNScreens] Invalid detent count ", pm2Var.getSheetDetents().a.size(), ". Expected at most 3."));
            return;
        }
        int b2 = pm2Var.getSheetDetents().b(0, h.intValue());
        List list2 = pm2Var.getSheetDetents().a;
        if (list2.size() < 3) {
            w82.r("[RNScreens] At least 3 detents required for halfExpandedRatio.");
        } else {
            aq1.D0(bottomSheetBehavior, Integer.valueOf(b2), Integer.valueOf(pm2Var.getSheetDetents().c(h.intValue())), Float.valueOf((float) (((Number) list2.get(1)).doubleValue() / ((Number) list2.get(2)).doubleValue())), Integer.valueOf(pm2Var.getSheetDetents().a(h.intValue(), sheetDelegate.k, pm2Var.getSheetShouldOverflowTopInset())), Boolean.valueOf(pm2Var.getSheetShouldOverflowTopInset()), 1);
        }
    }

    @Override // defpackage.au1
    public final wh3 c(View view, wh3 wh3Var) {
        xa1 xa1Var = xa1.h;
        view.getClass();
        sh3 sh3Var = wh3Var.a;
        boolean s = sh3Var.s(8);
        m01 h = sh3Var.h(8);
        h.getClass();
        m01 h2 = sh3Var.h(519);
        h2.getClass();
        m01 h3 = sh3Var.h(128);
        h3.getClass();
        this.k = Math.max(h2.b, h3.b);
        pm2 pm2Var = this.h;
        if (s) {
            this.i = true;
            this.j = new ya1(h.d);
            BottomSheetBehavior<pm2> sheetBehavior = pm2Var.getSheetBehavior();
            if (sheetBehavior != null) {
                a(this, sheetBehavior, this.j, 4);
            }
            return wh3Var;
        }
        BottomSheetBehavior<pm2> sheetBehavior2 = pm2Var.getSheetBehavior();
        if (sheetBehavior2 != null) {
            if (this.i) {
                a(this, sheetBehavior2, wa1.h, 4);
            } else if (!this.j.equals(xa1Var)) {
                a(this, sheetBehavior2, xa1Var, 4);
            }
        }
        this.j = xa1Var;
        this.i = false;
        return wh3Var;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        View currentFocus;
        View decorView;
        int i = tr2.a[hf1Var.ordinal()];
        pm2 pm2Var = this.h;
        if (i == 1) {
            Activity currentActivity = pm2Var.getReactContext().a.getCurrentActivity();
            if (currentActivity == null || (currentFocus = currentActivity.getCurrentFocus()) == null) {
                return;
            }
            Window window = currentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                WeakHashMap weakHashMap = tc3.a;
                wh3 a = mc3.a(decorView);
                if (a21.h(a != null ? Boolean.valueOf(a.a.s(8)) : null, Boolean.TRUE)) {
                    this.o = currentFocus;
                }
            }
            pm2Var.requestFocus();
            InputMethodManager e = e();
            if (e != null) {
                e.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                return;
            }
            return;
        }
        if (i == 2) {
            p01 p01Var = p01.h;
            Activity currentActivity2 = pm2Var.getReactContext().a.getCurrentActivity();
            if (currentActivity2 == null) {
                w82.r("[RNScreens] Attempt to access activity on detached context");
                return;
            }
            View decorView2 = currentActivity2.getWindow().getDecorView();
            decorView2.getClass();
            if (!p01.k || p01.j.get() == null) {
                WeakHashMap weakHashMap2 = tc3.a;
                lc3.c(decorView2, p01Var);
                p01.j = new WeakReference(decorView2);
                p01.k = true;
                return;
            }
            return;
        }
        if (i == 3) {
            p01.i.add(this);
            return;
        }
        if (i == 4) {
            p01.i.remove(this);
            return;
        }
        if (i != 5) {
            return;
        }
        View view = this.o;
        if (view != null) {
            view.requestFocus();
            InputMethodManager e2 = e();
            if (e2 != null) {
                e2.showSoftInput(view, 0);
            }
        }
        this.o = null;
    }

    public final InputMethodManager e() {
        Object systemService = this.h.getReactContext().getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            return (InputMethodManager) systemService;
        }
        return null;
    }

    public final void f(wh3 wh3Var) {
        wh3Var.getClass();
        pm2 pm2Var = this.h;
        rr2 sheetAnimationCoordinator$react_native_screens_release = pm2Var.getSheetAnimationCoordinator$react_native_screens_release();
        sheetAnimationCoordinator$react_native_screens_release.getClass();
        sh3 sh3Var = wh3Var.a;
        sheetAnimationCoordinator$react_native_screens_release.e = sh3Var.h(8).d;
        sheetAnimationCoordinator$react_native_screens_release.h = sh3Var.h(519).d;
        if (!sheetAnimationCoordinator$react_native_screens_release.c) {
            sheetAnimationCoordinator$react_native_screens_release.e(0.0f);
        }
        an2 footer = pm2Var.getFooter();
        if (footer != null) {
            footer.r(wh3Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        r3 = r3.getCurrentWindowMetrics();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        r3 = r3.getBounds();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer g() {
        /*
            r3 = this;
            pm2 r3 = r3.h
            tm2 r0 = r3.getContainer()
            if (r0 == 0) goto L11
            int r3 = r0.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L11:
            v23 r3 = r3.getReactContext()
            android.content.res.Resources r0 = r3.getResources()
            if (r0 == 0) goto L28
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            if (r0 == 0) goto L28
            int r3 = r0.heightPixels
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L28:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            if (r0 < r1) goto L54
            java.lang.String r0 = "window"
            java.lang.Object r3 = r3.getSystemService(r0)
            boolean r0 = r3 instanceof android.view.WindowManager
            if (r0 == 0) goto L3c
            android.view.WindowManager r3 = (android.view.WindowManager) r3
            goto L3d
        L3c:
            r3 = r2
        L3d:
            if (r3 == 0) goto L54
            android.view.WindowMetrics r3 = defpackage.r1.n(r3)
            if (r3 == 0) goto L54
            android.graphics.Rect r3 = defpackage.r1.h(r3)
            if (r3 == 0) goto L54
            int r3 = r3.height()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.bottomsheet.SheetDelegate.g():java.lang.Integer");
    }

    public final Integer h() {
        if (this.h.getSheetShouldOverflowTopInset()) {
            return g();
        }
        Integer g = g();
        if (g != null) {
            return Integer.valueOf(g.intValue() - this.k);
        }
        return null;
    }
}
