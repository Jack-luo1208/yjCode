package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import io.github.expo.modules.v2.jsi.AttachedRuntime;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dd2 extends ad2 implements View.OnLayoutChangeListener {
    public ef3 D;
    public ff3 E;
    public hf3 F;
    public ze3 G;
    public final Rect H;
    public final Rect I;
    public final Rect J;
    public int K;
    public int L;
    public boolean M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd2(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        this.F = hf3.h;
        this.H = new Rect();
        this.I = new Rect();
        this.J = new Rect();
    }

    private final ze3 getScrollView() {
        return s(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ad2, defpackage.x62
    public final void f(Set set) {
        if (get_removeClippedSubviews$ReactAndroid()) {
            if (this.G == null) {
                super.f(set);
                return;
            }
            Rect clippingRect$ReactAndroid = getClippingRect$ReactAndroid();
            if (clippingRect$ReactAndroid == null) {
                w82.r("Required value was null.");
                return;
            }
            ze3 ze3Var = this.G;
            if (ze3Var == null) {
                w82.r("Required value was null.");
                return;
            }
            x62 x62Var = (x62) ze3Var;
            if (x62Var.getRemoveClippedSubviews()) {
                x62Var.k(clippingRect$ReactAndroid);
            } else {
                ((View) x62Var).getDrawingRect(clippingRect$ReactAndroid);
            }
            clippingRect$ReactAndroid.intersect(getContainerRelativeRect());
            clippingRect$ReactAndroid.offset(-getContainerRelativeRect().left, -getContainerRelativeRect().top);
            Rect rect = this.I;
            if (a21.h(rect, clippingRect$ReactAndroid)) {
                return;
            }
            o(clippingRect$ReactAndroid, set);
            rect.set(clippingRect$ReactAndroid);
        }
    }

    public Rect getContainerRelativeRect() {
        return this.J;
    }

    public final ef3 getMode$ReactAndroid() {
        return this.D;
    }

    public final ff3 getModeChangeEmitter$ReactAndroid() {
        return this.E;
    }

    public final String getNativeId$ReactAndroid() {
        Object tag = getTag(R.id.view_tag_native_id);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final hf3 getRenderState$ReactAndroid() {
        return this.F;
    }

    public String getVirtualViewID() {
        String nativeId$ReactAndroid = getNativeId$ReactAndroid();
        if (nativeId$ReactAndroid == null) {
            nativeId$ReactAndroid = AttachedRuntime.DEFAULT_ENGINE_NAME;
        }
        return nativeId$ReactAndroid + ":::" + getId();
    }

    @Override // defpackage.ad2
    public final void j() {
        af3 virtualViewContainerState;
        s(false);
        ze3 ze3Var = this.G;
        if (ze3Var != null && (virtualViewContainerState = ze3Var.getVirtualViewContainerState()) != null) {
            virtualViewContainerState.c(this);
        }
        this.G = null;
        this.D = null;
        this.E = null;
        this.M = false;
        this.H.setEmpty();
        this.I.setEmpty();
        getContainerRelativeRect().setEmpty();
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = getScrollView();
        if (this.M) {
            t();
            r();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.M = true;
        if (z) {
            Rect containerRelativeRect = getContainerRelativeRect();
            int i5 = this.K;
            int i6 = this.L;
            containerRelativeRect.set(i + i5, i2 + i6, i3 + i5, i4 + i6);
            r();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i5 == i && i6 == i2) {
            return;
        }
        t();
        r();
    }

    @Override // defpackage.ad2, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getContainerRelativeRect().set(getLeft() + this.K, getTop() + this.L, getRight() + this.K, getBottom() + this.L);
        r();
    }

    public final void q(ef3 ef3Var, Rect rect) {
        ff3 ff3Var;
        ff3 ff3Var2;
        rect.getClass();
        if (this.E == null || this.G == null) {
            return;
        }
        ef3 ef3Var2 = ef3.Visible;
        if (ef3Var == ef3Var2) {
            f(null);
        }
        ef3 ef3Var3 = this.D;
        if (ef3Var == ef3Var3) {
            return;
        }
        this.D = ef3Var;
        if (ef3Var3 == ef3Var2) {
            f(null);
        }
        int ordinal = ef3Var.ordinal();
        ef3 ef3Var4 = ef3.Hidden;
        if (ordinal == 0) {
            if ((ef3Var3 == null || ef3Var3 == ef3Var4 || this.F != hf3.i) && (ff3Var = this.E) != null) {
                ((kv) ff3Var).a(ef3Var2, getContainerRelativeRect(), rect, true);
                return;
            }
            return;
        }
        if (ordinal == 1) {
            if (ef3Var3 == ef3Var2 || (ff3Var2 = this.E) == null) {
                return;
            }
            ((kv) ff3Var2).a(ef3.Prerender, getContainerRelativeRect(), rect, false);
            return;
        }
        if (ordinal != 2) {
            ka1.a();
            return;
        }
        ff3 ff3Var3 = this.E;
        if (ff3Var3 != null) {
            ((kv) ff3Var3).a(ef3Var4, getContainerRelativeRect(), rect, false);
        }
    }

    public final void r() {
        ze3 ze3Var;
        Rect containerRelativeRect = getContainerRelativeRect();
        Rect rect = this.H;
        if (a21.h(rect, containerRelativeRect) || (ze3Var = this.G) == null) {
            return;
        }
        af3 virtualViewContainerState = ze3Var.getVirtualViewContainerState();
        if (virtualViewContainerState != null) {
            virtualViewContainerState.b(this);
        }
        rect.set(getContainerRelativeRect());
    }

    public final ze3 s(boolean z) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ze3) {
                return (ze3) parent;
            }
            if (parent instanceof va2) {
                return null;
            }
            if (parent instanceof View) {
                View view = (View) parent;
                view.removeOnLayoutChangeListener(this);
                if (z) {
                    view.addOnLayoutChangeListener(this);
                }
            }
        }
        return null;
    }

    public final void setMode$ReactAndroid(ef3 ef3Var) {
        this.D = ef3Var;
    }

    public final void setModeChangeEmitter$ReactAndroid(ff3 ff3Var) {
        this.E = ff3Var;
    }

    public final void setRenderState$ReactAndroid(hf3 hf3Var) {
        hf3Var.getClass();
        this.F = hf3Var;
    }

    public final void t() {
        ze3 ze3Var = this.G;
        if (ze3Var == null) {
            return;
        }
        this.K = 0;
        this.L = 0;
        for (ViewParent parent = getParent(); parent != null && !parent.equals(ze3Var); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                this.K = view.getLeft() + this.K;
                this.L = view.getTop() + this.L;
            }
        }
        getContainerRelativeRect().set(getLeft() + this.K, getTop() + this.L, getRight() + this.K, getBottom() + this.L);
    }
}
