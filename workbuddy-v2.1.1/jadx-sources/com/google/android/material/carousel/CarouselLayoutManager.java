package com.google.android.material.carousel;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a42;
import defpackage.bf2;
import defpackage.fb0;
import defpackage.ff2;
import defpackage.gf2;
import defpackage.go;
import defpackage.ho;
import defpackage.io;
import defpackage.jo;
import defpackage.jv1;
import defpackage.ve2;
import defpackage.w82;
import defpackage.we2;
import defpackage.ya;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class CarouselLayoutManager extends ve2 implements ff2 {
    public final fb0 p;
    public jo q;
    public final View.OnLayoutChangeListener r;

    public CarouselLayoutManager() {
        fb0 fb0Var = new fb0();
        new io();
        this.r = new go(0, this);
        this.p = fb0Var;
        m0();
        E0(0);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new io();
        this.r = new go(0, this);
        this.p = new fb0();
        m0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.f);
            obtainStyledAttributes.getInt(0, 0);
            m0();
            E0(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }

    public final float B0(float f, float f2) {
        return D0() ? f - f2 : f + f2;
    }

    public final boolean C0() {
        return this.q.a == 0;
    }

    public final boolean D0() {
        return C0() && C() == 1;
    }

    public final void E0(int i) {
        jo joVar;
        if (i != 0 && i != 1) {
            ya.i(jv1.d(i, "invalid orientation:"));
            return;
        }
        c(null);
        jo joVar2 = this.q;
        if (joVar2 == null || i != joVar2.a) {
            if (i == 0) {
                joVar = new jo(this, 1);
            } else {
                if (i != 1) {
                    ya.i("invalid orientation");
                    return;
                }
                joVar = new jo(this, 0);
            }
            this.q = joVar;
            m0();
        }
    }

    @Override // defpackage.ve2
    public final boolean L() {
        return true;
    }

    @Override // defpackage.ve2
    public final void R(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        fb0 fb0Var = this.p;
        float f = fb0Var.a;
        if (f <= 0.0f) {
            f = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        fb0Var.a = f;
        float f2 = fb0Var.b;
        if (f2 <= 0.0f) {
            f2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        fb0Var.b = f2;
        m0();
        recyclerView.addOnLayoutChangeListener(this.r);
    }

    @Override // defpackage.ve2
    public final void S(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x003b, code lost:
    
        if (r7 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0045, code lost:
    
        if (D0() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0049, code lost:
    
        if (r7 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0052, code lost:
    
        if (D0() != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // defpackage.ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View T(android.view.View r5, int r6, defpackage.bf2 r7, defpackage.gf2 r8) {
        /*
            r4 = this;
            int r7 = r4.v()
            r8 = 0
            if (r7 != 0) goto L9
            goto L96
        L9:
            jo r7 = r4.q
            int r7 = r7.a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = -1
            r2 = 1
            if (r6 == r2) goto L47
            r3 = 2
            if (r6 == r3) goto L3d
            r3 = 17
            if (r6 == r3) goto L4c
            r3 = 33
            if (r6 == r3) goto L49
            r3 = 66
            if (r6 == r3) goto L3f
            r3 = 130(0x82, float:1.82E-43)
            if (r6 == r3) goto L3b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown focus request:"
            r7.<init>(r3)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "CarouselLayoutManager"
            android.util.Log.d(r7, r6)
        L39:
            r6 = r0
            goto L55
        L3b:
            if (r7 != r2) goto L39
        L3d:
            r6 = r2
            goto L55
        L3f:
            if (r7 != 0) goto L39
            boolean r6 = r4.D0()
            if (r6 == 0) goto L3d
        L47:
            r6 = r1
            goto L55
        L49:
            if (r7 != r2) goto L39
            goto L47
        L4c:
            if (r7 != 0) goto L39
            boolean r6 = r4.D0()
            if (r6 == 0) goto L47
            goto L3d
        L55:
            if (r6 != r0) goto L58
            goto L96
        L58:
            r7 = 0
            if (r6 != r1) goto L8b
            int r5 = defpackage.ve2.H(r5)
            if (r5 != 0) goto L62
            goto L96
        L62:
            android.view.View r5 = r4.u(r7)
            int r5 = defpackage.ve2.H(r5)
            int r5 = r5 - r2
            if (r5 < 0) goto L7a
            int r6 = r4.B()
            if (r5 < r6) goto L74
            goto L7a
        L74:
            jo r4 = r4.q
            r4.a()
            throw r8
        L7a:
            boolean r5 = r4.D0()
            if (r5 == 0) goto L86
            int r5 = r4.v()
            int r7 = r5 + (-1)
        L86:
            android.view.View r4 = r4.u(r7)
            return r4
        L8b:
            int r5 = defpackage.ve2.H(r5)
            int r6 = r4.B()
            int r6 = r6 - r2
            if (r5 != r6) goto L97
        L96:
            return r8
        L97:
            int r5 = r4.v()
            int r5 = r5 - r2
            android.view.View r5 = r4.u(r5)
            int r5 = defpackage.ve2.H(r5)
            int r5 = r5 + r2
            if (r5 < 0) goto Lb4
            int r6 = r4.B()
            if (r5 < r6) goto Lae
            goto Lb4
        Lae:
            jo r4 = r4.q
            r4.a()
            throw r8
        Lb4:
            boolean r5 = r4.D0()
            if (r5 == 0) goto Lbb
            goto Lc1
        Lbb:
            int r5 = r4.v()
            int r7 = r5 + (-1)
        Lc1:
            android.view.View r4 = r4.u(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.T(android.view.View, int, bf2, gf2):android.view.View");
    }

    @Override // defpackage.ve2
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(ve2.H(u(0)));
            accessibilityEvent.setToIndex(ve2.H(u(v() - 1)));
        }
    }

    @Override // defpackage.ve2
    public final void X(int i, int i2) {
        B();
    }

    @Override // defpackage.ve2
    public final void Y() {
        B();
    }

    @Override // defpackage.ff2
    public final PointF a(int i) {
        return null;
    }

    @Override // defpackage.ve2
    public final void a0(int i, int i2) {
        B();
    }

    @Override // defpackage.ve2
    public final void c0(bf2 bf2Var, gf2 gf2Var) {
        if (gf2Var.b() > 0) {
            if ((C0() ? this.n : this.o) > 0.0f) {
                D0();
                bf2Var.d(0);
                w82.r("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
                return;
            }
        }
        h0(bf2Var);
    }

    @Override // defpackage.ve2
    public final boolean d() {
        return C0();
    }

    @Override // defpackage.ve2
    public final void d0(gf2 gf2Var) {
        if (v() == 0) {
            return;
        }
        ve2.H(u(0));
    }

    @Override // defpackage.ve2
    public final boolean e() {
        return !C0();
    }

    @Override // defpackage.ve2
    public final int j(gf2 gf2Var) {
        v();
        return 0;
    }

    @Override // defpackage.ve2
    public final int k(gf2 gf2Var) {
        return 0;
    }

    @Override // defpackage.ve2
    public final int l(gf2 gf2Var) {
        return 0;
    }

    @Override // defpackage.ve2
    public final boolean l0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // defpackage.ve2
    public final int m(gf2 gf2Var) {
        v();
        return 0;
    }

    @Override // defpackage.ve2
    public final int n(gf2 gf2Var) {
        return 0;
    }

    @Override // defpackage.ve2
    public final int n0(int i, bf2 bf2Var, gf2 gf2Var) {
        if (!C0() || v() == 0 || i == 0) {
            return 0;
        }
        bf2Var.d(0);
        w82.r("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // defpackage.ve2
    public final int o(gf2 gf2Var) {
        return 0;
    }

    @Override // defpackage.ve2
    public final void o0(int i) {
    }

    @Override // defpackage.ve2
    public final int p0(int i, bf2 bf2Var, gf2 gf2Var) {
        if (!e() || v() == 0 || i == 0) {
            return 0;
        }
        bf2Var.d(0);
        w82.r("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // defpackage.ve2
    public final we2 r() {
        return new we2(-2, -2);
    }

    @Override // defpackage.ve2
    public final void y(View view, Rect rect) {
        super.y(view, rect);
        rect.centerY();
        if (C0()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // defpackage.ve2
    public final void y0(RecyclerView recyclerView, int i) {
        ho hoVar = new ho(this, recyclerView.getContext());
        hoVar.a = i;
        z0(hoVar);
    }
}
