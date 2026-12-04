package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o7 implements au1 {
    public final /* synthetic */ int h;
    public final Object i;

    public o7() {
        this.h = 3;
        this.i = new ArrayList();
    }

    public /* synthetic */ o7(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.au1
    public final wh3 c(View view, wh3 wh3Var) {
        wh3 wh3Var2;
        int i;
        int i2;
        boolean z;
        wh3 wh3Var3;
        boolean z2;
        int i3 = this.h;
        Object obj = this.i;
        switch (i3) {
            case 0:
                boolean z3 = false;
                u7 u7Var = (u7) obj;
                wh3Var2 = u7Var.getFitsSystemWindows() ? wh3Var : null;
                if (!Objects.equals(u7Var.n, wh3Var2)) {
                    u7Var.n = wh3Var2;
                    if (u7Var.E != null && u7Var.getTopInset() > 0) {
                        z3 = true;
                    }
                    u7Var.setWillNotDraw(!z3);
                    u7Var.requestLayout();
                }
                return wh3Var;
            case 1:
                int d = wh3Var.d();
                z8 z8Var = (z8) obj;
                Context context = z8Var.r;
                int d2 = wh3Var.d();
                ActionBarContextView actionBarContextView = z8Var.B;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    i = 0;
                    i2 = 8;
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z8Var.B.getLayoutParams();
                    if (z8Var.B.isShown()) {
                        if (z8Var.j0 == null) {
                            z8Var.j0 = new Rect();
                            z8Var.k0 = new Rect();
                        }
                        Rect rect = z8Var.j0;
                        Rect rect2 = z8Var.k0;
                        rect.set(wh3Var.b(), wh3Var.d(), wh3Var.c(), wh3Var.a());
                        ViewGroup viewGroup = z8Var.H;
                        if (Build.VERSION.SDK_INT >= 29) {
                            boolean z4 = te3.a;
                            pe3.a(viewGroup, rect, rect2);
                        } else {
                            if (!te3.a) {
                                te3.a = true;
                                try {
                                    Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                                    te3.b = declaredMethod;
                                    if (!declaredMethod.isAccessible()) {
                                        te3.b.setAccessible(true);
                                    }
                                } catch (NoSuchMethodException unused) {
                                    Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                                }
                            }
                            Method method = te3.b;
                            if (method != null) {
                                try {
                                    method.invoke(viewGroup, rect, rect2);
                                } catch (Exception e) {
                                    Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                                }
                            }
                        }
                        int i4 = rect.top;
                        int i5 = rect.left;
                        int i6 = rect.right;
                        ViewGroup viewGroup2 = z8Var.H;
                        WeakHashMap weakHashMap = tc3.a;
                        wh3 a = mc3.a(viewGroup2);
                        int b = a == null ? 0 : a.b();
                        int c = a == null ? 0 : a.c();
                        if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                            z2 = false;
                        } else {
                            marginLayoutParams.topMargin = i4;
                            marginLayoutParams.leftMargin = i5;
                            marginLayoutParams.rightMargin = i6;
                            z2 = true;
                        }
                        if (i4 <= 0 || z8Var.J != null) {
                            i2 = 8;
                            View view2 = z8Var.J;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i7 = marginLayoutParams2.height;
                                int i8 = marginLayoutParams.topMargin;
                                if (i7 != i8 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c) {
                                    marginLayoutParams2.height = i8;
                                    marginLayoutParams2.leftMargin = b;
                                    marginLayoutParams2.rightMargin = c;
                                    z8Var.J.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context);
                            z8Var.J = view3;
                            i2 = 8;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = b;
                            layoutParams.rightMargin = c;
                            z8Var.H.addView(z8Var.J, -1, layoutParams);
                        }
                        View view4 = z8Var.J;
                        r5 = view4 != null;
                        if (r5 && view4.getVisibility() != 0) {
                            View view5 = z8Var.J;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                        }
                        if (!z8Var.O && r5) {
                            d2 = 0;
                        }
                        z = r5;
                        r5 = z2;
                        i = 0;
                    } else {
                        i2 = 8;
                        i = 0;
                        if (marginLayoutParams.topMargin != 0) {
                            marginLayoutParams.topMargin = 0;
                            z = false;
                        } else {
                            z = false;
                            r5 = false;
                        }
                    }
                    if (r5) {
                        z8Var.B.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = z8Var.J;
                if (view6 != null) {
                    if (!z) {
                        i = i2;
                    }
                    view6.setVisibility(i);
                }
                if (d != d2) {
                    int b2 = wh3Var.b();
                    int c2 = wh3Var.c();
                    int a2 = wh3Var.a();
                    int i9 = Build.VERSION.SDK_INT;
                    jh3 ih3Var = i9 >= 36 ? new ih3(wh3Var) : i9 >= 35 ? new hh3(wh3Var) : i9 >= 34 ? new gh3(wh3Var) : i9 >= 31 ? new fh3(wh3Var) : i9 >= 30 ? new eh3(wh3Var) : i9 >= 29 ? new dh3(wh3Var) : new bh3(wh3Var);
                    ih3Var.h(m01.b(b2, d2, c2, a2));
                    wh3Var3 = ih3Var.b();
                } else {
                    wh3Var3 = wh3Var;
                }
                return tc3.k(view, wh3Var3);
            case 2:
                wn0 wn0Var = (wn0) obj;
                dj djVar = wn0Var.t;
                if (djVar != null) {
                    wn0Var.m.I(djVar);
                }
                dj djVar2 = new dj(wn0Var.p, wh3Var);
                wn0Var.t = djVar2;
                djVar2.e(wn0Var.getWindow());
                wn0Var.m.w(wn0Var.t);
                return wh3Var;
            case 3:
                view.getClass();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((au1) it.next()).c(view, wh3Var);
                }
                return wh3Var;
            case 4:
                ts tsVar = (ts) obj;
                wh3Var2 = tsVar.getFitsSystemWindows() ? wh3Var : null;
                if (!Objects.equals(tsVar.L, wh3Var2)) {
                    tsVar.L = wh3Var2;
                    tsVar.requestLayout();
                }
                return wh3Var.a.c();
            default:
                sh3 sh3Var = wh3Var.a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                if (!Objects.equals(coordinatorLayout.t, wh3Var)) {
                    coordinatorLayout.t = wh3Var;
                    boolean z5 = wh3Var.d() > 0;
                    coordinatorLayout.u = z5;
                    coordinatorLayout.setWillNotDraw(!z5 && coordinatorLayout.getBackground() == null);
                    if (!sh3Var.q()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i10 = 0; i10 < childCount; i10++) {
                            View childAt = coordinatorLayout.getChildAt(i10);
                            WeakHashMap weakHashMap2 = tc3.a;
                            if (!childAt.getFitsSystemWindows() || ((bx) childAt.getLayoutParams()).a == null || !sh3Var.q()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                return wh3Var;
        }
    }
}
