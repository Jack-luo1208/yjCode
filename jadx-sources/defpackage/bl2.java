package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bl2 extends ad2 implements au1, ViewTreeObserver.OnPreDrawListener {
    public WeakReference D;
    public lb0 E;
    public lb0 F;
    public boolean G;
    public mx2 H;
    public el2 I;
    public l01 J;

    @Override // defpackage.au1
    public final wh3 c(View view, wh3 wh3Var) {
        boolean z;
        view.getClass();
        sh3 sh3Var = wh3Var.a;
        m01 h = sh3Var.h(647);
        h.getClass();
        boolean equals = h.equals(this.F);
        l01 l01Var = l01.i;
        l01 l01Var2 = l01.h;
        if (!equals) {
            this.F = new lb0(h.a, h.b, h.c, h.d);
            l01 l01Var3 = this.J;
            l01Var3.getClass();
            if (l01Var3 == l01Var2 || l01Var3 == l01Var) {
                this.G = true;
            }
        }
        int i = Build.VERSION.SDK_INT;
        jh3 ih3Var = i >= 36 ? new ih3(wh3Var) : i >= 35 ? new hh3(wh3Var) : i >= 34 ? new gh3(wh3Var) : i >= 31 ? new fh3(wh3Var) : i >= 30 ? new eh3(wh3Var) : i >= 29 ? new dh3(wh3Var) : new bh3(wh3Var);
        l01 l01Var4 = this.J;
        l01Var4.getClass();
        if (l01Var4 == l01Var2 || l01Var4 == l01Var) {
            m01 h2 = sh3Var.h(519);
            h2.getClass();
            m01 q = q(h2);
            m01 h3 = sh3Var.h(128);
            h3.getClass();
            m01 q2 = q(h3);
            boolean equals2 = q2.equals(m01.e);
            ih3Var.d(519, q);
            ih3Var.d(128, q2);
            z = equals2;
        } else {
            z = false;
        }
        wh3 b = ih3Var.b();
        b.getClass();
        if (i >= 30 || !z) {
            return b;
        }
        wh3 a = b.a.a();
        a.getClass();
        return a;
    }

    public final mx2 getStateWrapper() {
        return this.H;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getViewTreeObserver().addOnPreDrawListener(this);
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof g03)) {
            parent = parent.getParent();
        }
        g03 g03Var = parent instanceof g03 ? (g03) parent : null;
        if (g03Var == null) {
            super.onAttachedToWindow();
            return;
        }
        g03Var.setOnInterfaceInsetsChangeListener(this);
        this.D = new WeakReference(g03Var);
        this.E = g03Var.getInterfaceInsets();
        r();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        g03 g03Var = (g03) this.D.get();
        if (g03Var != null && a21.h(g03Var.z, this)) {
            g03Var.z = null;
            g03Var.r.removeOnLayoutChangeListener(g03Var);
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean z = false;
        if (this.G) {
            this.G = false;
            r();
            z = true;
        }
        return !z;
    }

    public final m01 q(m01 m01Var) {
        el2 el2Var = this.I;
        return m01.b(el2Var != null ? el2Var.a : false ? 0 : m01Var.a, el2Var != null ? el2Var.b : false ? 0 : m01Var.b, el2Var != null ? el2Var.c : false ? 0 : m01Var.c, el2Var != null ? el2Var.d : false ? 0 : m01Var.d);
    }

    public final void r() {
        l01 l01Var = this.J;
        l01Var.getClass();
        lb0 lb0Var = lb0.e;
        l01 l01Var2 = l01.h;
        lb0 lb0Var2 = (l01Var == l01Var2 || l01Var == l01.j) ? this.E : lb0Var;
        l01 l01Var3 = this.J;
        l01Var3.getClass();
        if (l01Var3 == l01Var2 || l01Var3 == l01.i) {
            lb0Var = this.F;
        }
        lb0Var2.getClass();
        lb0Var.getClass();
        float max = Math.max(lb0Var2.a, lb0Var.a);
        float max2 = Math.max(lb0Var2.b, lb0Var.b);
        float max3 = Math.max(lb0Var2.c, lb0Var.c);
        float max4 = Math.max(lb0Var2.d, lb0Var.d);
        mx2 stateWrapper = getStateWrapper();
        if (stateWrapper != null) {
            WritableMap createMap = Arguments.createMap();
            createMap.putDouble("left", wu1.G(this, max));
            createMap.putDouble("top", wu1.G(this, max2));
            createMap.putDouble("right", wu1.G(this, max3));
            createMap.putDouble("bottom", wu1.G(this, max4));
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putMap("insets", createMap);
            stateWrapper.updateState(createMap2);
        }
    }

    public final void setEdges(el2 el2Var) {
        el2Var.getClass();
        this.I = el2Var;
        requestApplyInsets();
        this.G = true;
    }

    public final void setInsetType(l01 l01Var) {
        l01Var.getClass();
        this.J = l01Var;
        requestApplyInsets();
        this.G = true;
    }

    public final void setStateWrapper(mx2 mx2Var) {
        this.H = mx2Var;
    }
}
