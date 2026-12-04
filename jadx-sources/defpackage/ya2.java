package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ya2 extends ViewGroup {
    public final v23 h;
    public mx2 i;

    public ya2(v23 v23Var) {
        super(v23Var);
        this.h = v23Var;
    }

    public final v23 getReactContext() {
        return this.h;
    }

    public final mx2 getStateWrapper$ReactAndroid() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yn0 yn0Var = new yn0(2, this);
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(this, yn0Var);
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setStateWrapper$ReactAndroid(mx2 mx2Var) {
        this.i = mx2Var;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
