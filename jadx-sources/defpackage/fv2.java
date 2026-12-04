package defpackage;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fv2 extends ad2 implements hv2 {
    public static final /* synthetic */ v91[] L = {ah2.a.d(new cp1(fv2.class, "collapseMode", "getCollapseMode()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewCollapseMode;", 0))};
    public final ReactContext D;
    public WeakReference E;
    public iv2 F;
    public final li G;
    public final fv2 H;
    public final sq2 I;
    public int J;
    public int K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv2(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        this.D = v23Var;
        this.F = iv2.j;
        this.G = new li(this);
        this.H = this;
        this.I = new sq2(false);
    }

    public gv2 getCollapseMode() {
        v91 v91Var = L[0];
        li liVar = this.G;
        liVar.getClass();
        v91Var.getClass();
        return (gv2) liVar.a;
    }

    public final WeakReference<xu2> getOnStackHeaderSubviewChangeListener$react_native_screens_release() {
        return this.E;
    }

    public final ReactContext getReactContext() {
        return this.D;
    }

    public final mx2 getStateWrapper$react_native_screens_release() {
        return (mx2) this.I.g;
    }

    public iv2 getType() {
        return this.F;
    }

    public fv2 getView() {
        return this.H;
    }

    @Override // defpackage.ad2, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        int size2;
        boolean z2 = true;
        if (View.MeasureSpec.getMode(i) != 1073741824 || (size2 = View.MeasureSpec.getSize(i)) == this.J) {
            z = false;
        } else {
            this.J = size2;
            z = true;
        }
        if (View.MeasureSpec.getMode(i2) != 1073741824 || (size = View.MeasureSpec.getSize(i2)) == this.K) {
            z2 = z;
        } else {
            this.K = size;
        }
        setMeasuredDimension(this.J, this.K);
        if (!z2 || isInLayout()) {
            return;
        }
        requestLayout();
    }

    @Override // defpackage.ad2, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        forceLayout();
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.requestLayout();
        }
    }

    public void setCollapseMode$react_native_screens_release(gv2 gv2Var) {
        gv2Var.getClass();
        this.G.c(L[0], gv2Var);
    }

    public final void setOnStackHeaderSubviewChangeListener$react_native_screens_release(WeakReference<xu2> weakReference) {
        this.E = weakReference;
    }

    public final void setStateWrapper$react_native_screens_release(mx2 mx2Var) {
        this.I.g = mx2Var;
    }

    public void setType$react_native_screens_release(iv2 iv2Var) {
        iv2Var.getClass();
        this.F = iv2Var;
    }
}
