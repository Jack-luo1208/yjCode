package com.swmansion.rnscreens;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import defpackage.a21;
import defpackage.bx;
import defpackage.d70;
import defpackage.dp0;
import defpackage.e70;
import defpackage.f00;
import defpackage.f70;
import defpackage.fz;
import defpackage.g70;
import defpackage.gk2;
import defpackage.hj;
import defpackage.i;
import defpackage.ir0;
import defpackage.iz;
import defpackage.jn2;
import defpackage.jo0;
import defpackage.kn2;
import defpackage.kr2;
import defpackage.lc3;
import defpackage.ln2;
import defpackage.mn2;
import defpackage.n20;
import defpackage.nb0;
import defpackage.o7;
import defpackage.on2;
import defpackage.or2;
import defpackage.pa3;
import defpackage.pm2;
import defpackage.q;
import defpackage.rg0;
import defpackage.rn2;
import defpackage.rr2;
import defpackage.s7;
import defpackage.sn2;
import defpackage.tc3;
import defpackage.tm2;
import defpackage.u7;
import defpackage.v23;
import defpackage.vq2;
import defpackage.w82;
import defpackage.wh3;
import defpackage.wm2;
import defpackage.x7;
import defpackage.yn0;
import defpackage.z90;
import defpackage.zk1;
import defpackage.zn2;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackFragment;", "Lcom/swmansion/rnscreens/ScreenFragment;", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ScreenStackFragment extends ScreenFragment {
    public ln2 A0;
    public kn2 B0;
    public u7 l0;
    public iz m0;
    public boolean n0;
    public boolean o0;
    public on2 p0;
    public hj q0;
    public View r0;
    public fz s0;
    public q t0;
    public zn2 u0;
    public g70 v0;
    public SheetDelegate w0;
    public o7 x0;
    public wh3 y0;
    public tm2 z0;

    public ScreenStackFragment() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    @Override // defpackage.dp0
    public final Animator A(boolean z) {
        if (!pa3.D0(a0())) {
            return null;
        }
        int i = 2;
        int i2 = 1;
        if (!z) {
            SheetDelegate i0 = i0();
            g70 h0 = h0(false);
            a0();
            if (this.u0 == null) {
                a21.Z("coordinatorLayout");
                throw null;
            }
            rr2 sheetAnimationCoordinator$react_native_screens_release = i0.h.getSheetAnimationCoordinator$react_native_screens_release();
            sheetAnimationCoordinator$react_native_screens_release.getClass();
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(h0.a.getAlpha(), 0.0f);
            ofFloat.addUpdateListener(new e70(i, h0));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, (r7.getBottom() - sheetAnimationCoordinator$react_native_screens_release.b().getTop()) - sheetAnimationCoordinator$react_native_screens_release.b().getTranslationY());
            ofFloat2.addUpdateListener(new or2(sheetAnimationCoordinator$react_native_screens_release, 3));
            animatorSet.play(ofFloat).with(ofFloat2);
            sheetAnimationCoordinator$react_native_screens_release.a(animatorSet, false, this);
            return animatorSet;
        }
        SheetDelegate i02 = i0();
        g70 h02 = h0(false);
        a0();
        if (this.u0 == null) {
            a21.Z("coordinatorLayout");
            throw null;
        }
        rr2 sheetAnimationCoordinator$react_native_screens_release2 = i02.h.getSheetAnimationCoordinator$react_native_screens_release();
        sheetAnimationCoordinator$react_native_screens_release2.getClass();
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, h02.b);
        ofFloat3.addUpdateListener(new e70(i, h02));
        ValueAnimator ofObject = ValueAnimator.ofObject(new rg0(new q(16, sheetAnimationCoordinator$react_native_screens_release2), new kr2(i2)), Float.valueOf(sheetAnimationCoordinator$react_native_screens_release2.b().getHeight()), Float.valueOf(0.0f));
        ofObject.addUpdateListener(new or2(sheetAnimationCoordinator$react_native_screens_release2, i));
        AnimatorSet.Builder play = sheetAnimationCoordinator$react_native_screens_release2.b().getSheetInitialDetentIndex() > sheetAnimationCoordinator$react_native_screens_release2.b().getSheetLargestUndimmedDetentIndex() ? animatorSet2.play(ofObject) : null;
        if (play != null) {
            play.with(ofFloat3);
        }
        sheetAnimationCoordinator$react_native_screens_release2.a(animatorSet2, true, this);
        return animatorSet2;
    }

    @Override // defpackage.dp0
    public final void B(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        j0(menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.view.View$OnLayoutChangeListener, ln2] */
    /* JADX WARN: Type inference failed for: r6v16, types: [android.view.View$OnApplyWindowInsetsListener, kn2] */
    @Override // com.swmansion.rnscreens.ScreenFragment, defpackage.dp0
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Integer valueOf;
        ColorStateList colorStateList;
        u7 u7Var;
        u7 u7Var2;
        u7 u7Var3;
        layoutInflater.getClass();
        this.u0 = new zn2(R(), this);
        pm2 a0 = a0();
        bx bxVar = new bx(-1, -1);
        bxVar.b(pa3.D0(a0()) ? new BottomSheetBehavior() : this.o0 ? null : new AppBarLayout$ScrollingViewBehavior());
        a0.setLayoutParams(bxVar);
        zn2 zn2Var = this.u0;
        if (zn2Var == null) {
            a21.Z("coordinatorLayout");
            throw null;
        }
        pm2 a02 = a0();
        jo0.Q(a02);
        zn2Var.addView(a02);
        int i = 0;
        if (pa3.D0(a0())) {
            a0().setClipToOutline(true);
            pm2 a03 = a0();
            float max = Math.max(jo0.c0(a03.getSheetCornerRadius()), 0.0f);
            gk2 gk2Var = new gk2();
            gk2 gk2Var2 = new gk2();
            i iVar = new i(0.0f);
            i iVar2 = new i(0.0f);
            nb0 nb0Var = new nb0(i);
            nb0 nb0Var2 = new nb0(i);
            nb0 nb0Var3 = new nb0(i);
            nb0 nb0Var4 = new nb0(i);
            ir0 n = n20.n(0);
            i iVar3 = new i(max);
            ir0 n2 = n20.n(0);
            i iVar4 = new i(max);
            vq2 vq2Var = new vq2();
            vq2Var.a = n;
            vq2Var.b = n2;
            vq2Var.c = gk2Var;
            vq2Var.d = gk2Var2;
            vq2Var.e = iVar3;
            vq2Var.f = iVar4;
            vq2Var.g = iVar;
            vq2Var.h = iVar2;
            vq2Var.i = nb0Var;
            vq2Var.j = nb0Var2;
            vq2Var.k = nb0Var3;
            vq2Var.l = nb0Var4;
            zk1 zk1Var = new zk1(vq2Var);
            Drawable background = a03.getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable != null) {
                valueOf = Integer.valueOf(colorDrawable.getColor());
            } else {
                Drawable background2 = a03.getBackground();
                zk1 zk1Var2 = background2 instanceof zk1 ? (zk1) background2 : null;
                valueOf = (zk1Var2 == null || (colorStateList = zk1Var2.i.f) == null) ? null : Integer.valueOf(colorStateList.getDefaultColor());
            }
            if (valueOf == null) {
                wm2 contentWrapper = a03.getContentWrapper();
                valueOf = contentWrapper == null ? null : f00.B(contentWrapper);
            }
            zk1Var.setTint(valueOf != null ? valueOf.intValue() : 0);
            a03.setBackground(zk1Var);
            a0().setElevation(a0().getSheetElevation());
            SheetDelegate i0 = i0();
            BottomSheetBehavior<pm2> sheetBehavior = a0().getSheetBehavior();
            sheetBehavior.getClass();
            SheetDelegate.a(i0, sheetBehavior, null, 6);
            g70 h0 = h0(true);
            float f = h0.b;
            d70 d70Var = h0.a;
            pm2 a04 = a0();
            zn2 zn2Var2 = this.u0;
            if (zn2Var2 == null) {
                a21.Z("coordinatorLayout");
                throw null;
            }
            zn2Var2.addView(d70Var, 0);
            if (a04.getSheetInitialDetentIndex() > a04.getSheetLargestUndimmedDetentIndex()) {
                d70Var.setAlpha(f);
            } else {
                d70Var.setAlpha(0.0f);
            }
            pm2 a05 = a0();
            BottomSheetBehavior<pm2> sheetBehavior2 = a0().getSheetBehavior();
            sheetBehavior2.getClass();
            f70 f70Var = new f70(a05, d70Var, f);
            h0.c = f70Var;
            sheetBehavior2.w(f70Var);
            if (!a0().getSheetShouldOverflowTopInset()) {
                final hj hjVar = new hj();
                this.q0 = hjVar;
                final tm2 container = a0().getContainer();
                if (container != 0) {
                    this.z0 = container;
                    if (Build.VERSION.SDK_INT >= 30) {
                        ?? r6 = new View.OnApplyWindowInsetsListener() { // from class: kn2
                            @Override // android.view.View.OnApplyWindowInsetsListener
                            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                                view.getClass();
                                windowInsets.getClass();
                                this.g0(wh3.g(tm2.this, windowInsets));
                                return windowInsets;
                            }
                        };
                        this.B0 = r6;
                        container.setOnApplyWindowInsetsListener(r6);
                    } else {
                        if (this.x0 == null) {
                            this.x0 = new o7();
                        }
                        o7 o7Var = this.x0;
                        o7Var.getClass();
                        ((ArrayList) o7Var.i).add(new yn0(4, this));
                    }
                    ?? r62 = new View.OnLayoutChangeListener() { // from class: ln2
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            pm2 a06 = this.a0();
                            hj hjVar2 = hj.this;
                            hjVar2.a = true;
                            hjVar2.a(a06);
                        }
                    };
                    this.A0 = r62;
                    container.addOnLayoutChangeListener(r62);
                }
            }
            tm2 container2 = a0().getContainer();
            container2.getClass();
            zn2 zn2Var3 = this.u0;
            if (zn2Var3 == null) {
                a21.Z("coordinatorLayout");
                throw null;
            }
            zn2Var3.measure(View.MeasureSpec.makeMeasureSpec(container2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container2.getHeight(), 1073741824));
            zn2 zn2Var4 = this.u0;
            if (zn2Var4 == null) {
                a21.Z("coordinatorLayout");
                throw null;
            }
            zn2Var4.layout(0, 0, container2.getWidth(), container2.getHeight());
            if (Build.VERSION.SDK_INT < 30) {
                if (this.x0 == null) {
                    this.x0 = new o7();
                }
                o7 o7Var2 = this.x0;
                o7Var2.getClass();
                ((ArrayList) o7Var2.i).add(new yn0(3, i0));
                pm2 a06 = a0();
                WeakHashMap weakHashMap = tc3.a;
                lc3.c(a06, o7Var2);
            }
            tc3.r(a0(), new mn2(i0, this));
        } else {
            Context n3 = n();
            if (n3 != null) {
                u7Var = new u7(n3);
                u7Var.setBackgroundColor(0);
                u7Var.setLayoutParams(new s7(-2));
            } else {
                u7Var = null;
            }
            this.l0 = u7Var;
            zn2 zn2Var5 = this.u0;
            if (zn2Var5 == null) {
                a21.Z("coordinatorLayout");
                throw null;
            }
            zn2Var5.addView(u7Var);
            if (this.n0 && (u7Var3 = this.l0) != null) {
                u7Var3.setTargetElevation(0.0f);
            }
            iz izVar = this.m0;
            if (izVar != null && (u7Var2 = this.l0) != null) {
                jo0.Q(izVar);
                u7Var2.addView(izVar);
            }
            if (!this.K) {
                this.K = true;
                if (t() && !u()) {
                    this.B.y.invalidateOptionsMenu();
                }
            }
        }
        zn2 zn2Var6 = this.u0;
        if (zn2Var6 != null) {
            return zn2Var6;
        }
        a21.Z("coordinatorLayout");
        throw null;
    }

    @Override // defpackage.dp0
    public final void E() {
        on2 on2Var = this.p0;
        if (on2Var != null) {
            x7 l = l();
            if (l == null) {
                l = null;
            }
            pa3 pa3Var = on2Var.G;
            if (pa3Var != null && l != null && l.n() == pa3Var) {
                l.v(null);
            }
            on2Var.G = null;
        }
        this.p0 = null;
        tm2 tm2Var = this.z0;
        if (tm2Var != null) {
            ln2 ln2Var = this.A0;
            if (ln2Var != null) {
                tm2Var.removeOnLayoutChangeListener(ln2Var);
            }
            if (this.B0 != null) {
                tm2Var.setOnApplyWindowInsetsListener(null);
            }
        }
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void I(Menu menu) {
        on2 headerConfig;
        menu.getClass();
        int ordinal = a0().s.ordinal();
        if ((ordinal == 2 || ordinal == 3) && ((headerConfig = a0().getHeaderConfig()) == null || headerConfig.p)) {
            return;
        }
        j0(menu);
    }

    @Override // defpackage.dp0
    public final void L() {
        View view = this.r0;
        if (view != null) {
            view.requestFocus();
        }
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void M() {
        PackageManager packageManager;
        Context n = n();
        if (n != null && (packageManager = n.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
            View a0 = a0();
            while (true) {
                if (a0 == null) {
                    a0 = null;
                    break;
                } else if (a0.isFocused()) {
                    break;
                } else {
                    a0 = a0 instanceof ViewGroup ? ((ViewGroup) a0).getFocusedChild() : null;
                }
            }
            this.r0 = a0;
        }
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void N(View view) {
        view.getClass();
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, defpackage.en2
    public final boolean c() {
        int ordinal = a0().s.ordinal();
        return ordinal == 2 || ordinal == 3;
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, defpackage.en2
    public final void d() {
        super.d();
        on2 headerConfig = a0().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.d();
        }
    }

    public final boolean d0() {
        tm2 container = a0().getContainer();
        if (!(container instanceof jn2)) {
            w82.r("ScreenStackFragment added into a non-stack container");
            return false;
        }
        if (!a21.h(((jn2) container).getRootScreen(), a0())) {
            return true;
        }
        dp0 dp0Var = this.D;
        if (dp0Var instanceof ScreenStackFragment) {
            return ((ScreenStackFragment) dp0Var).d0();
        }
        return false;
    }

    public final void e0() {
        tm2 container = a0().getContainer();
        if (!(container instanceof jn2)) {
            w82.r("ScreenStackFragment added into a non-stack container");
            return;
        }
        jn2 jn2Var = (jn2) container;
        jn2Var.p.add(this);
        jn2Var.k = true;
        jn2Var.g();
    }

    public final void f0() {
        if (this.s && this.I) {
            return;
        }
        v23 reactContext = a0().getReactContext();
        int C = a21.C(reactContext);
        a0().getId();
        reactContext.getClass();
        a21.x(reactContext).a(new z90(C, a0().getId(), 15));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r3.getWidth() <= 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(defpackage.wh3 r11) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenStackFragment.g0(wh3):void");
    }

    public final g70 h0(boolean z) {
        g70 g70Var = this.v0;
        if (g70Var == null || z) {
            if (g70Var != null) {
                BottomSheetBehavior<pm2> sheetBehavior = a0().getSheetBehavior();
                f70 f70Var = g70Var.c;
                if (f70Var != null && sheetBehavior != null) {
                    sheetBehavior.I(f70Var);
                }
            }
            this.v0 = new g70(a0().getReactContext(), a0());
        }
        g70 g70Var2 = this.v0;
        g70Var2.getClass();
        return g70Var2;
    }

    public final SheetDelegate i0() {
        if (this.w0 == null) {
            this.w0 = new SheetDelegate(a0());
        }
        SheetDelegate sheetDelegate = this.w0;
        sheetDelegate.getClass();
        return sheetDelegate;
    }

    public final void j0(Menu menu) {
        menu.clear();
        on2 headerConfig = a0().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig == null || configSubviewsCount <= 0) {
            return;
        }
        for (int i = 0; i < configSubviewsCount; i++) {
            Object obj = headerConfig.n.get(i);
            obj.getClass();
            if (((sn2) obj).getType() == rn2.l) {
                Context n = n();
                if (this.s0 == null && n != null) {
                    fz fzVar = new fz(n, this);
                    this.s0 = fzVar;
                    q qVar = this.t0;
                    if (qVar != null) {
                        qVar.invoke(fzVar);
                    }
                }
                MenuItem add = menu.add("");
                add.setShowAsAction(2);
                add.setActionView(this.s0);
                return;
            }
        }
    }
}
