package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ao0 extends ViewGroup implements oa2 {
    public final v23 h;
    public final sq2 i;
    public bo0 j;
    public boolean k;
    public boolean l;
    public float m;
    public Integer n;
    public List o;
    public int p;
    public final sn0 q;
    public final xn0 r;
    public final ay1 s;

    public ao0(v23 v23Var) {
        super(v23Var);
        this.h = v23Var;
        this.i = new sq2(true);
        this.m = -1.0f;
        this.o = zc0.h;
        Context context = getContext();
        context.getClass();
        sn0 sn0Var = new sn0(context, new wk0(1, this));
        this.q = sn0Var;
        Context context2 = getContext();
        context2.getClass();
        xn0 xn0Var = new xn0(context2, sn0Var);
        this.r = xn0Var;
        sn0Var.setContentSizeChangeDelegate$react_native_screens_release(xn0Var.g);
        this.s = ay1.i;
    }

    public final List<Double> getDetents$react_native_screens_release() {
        return this.o;
    }

    public final bo0 getEventEmitter$react_native_screens_release() {
        bo0 bo0Var = this.j;
        if (bo0Var != null) {
            return bo0Var;
        }
        a21.Z("eventEmitter");
        throw null;
    }

    public final int getInitialDetentIndex$react_native_screens_release() {
        return this.p;
    }

    public final Integer getNativeContainerBackgroundColor$react_native_screens_release() {
        return this.n;
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return this.s;
    }

    public final float getPreferredCornerRadius$react_native_screens_release() {
        return this.m;
    }

    public final boolean getPrefersGrabberVisible$react_native_screens_release() {
        return this.l;
    }

    public final v23 getReactContext() {
        return this.h;
    }

    public final int getReactSubviewCount$react_native_screens_release() {
        return this.q.getChildCount();
    }

    public final mx2 getStateWrapper$react_native_screens_release() {
        return (mx2) this.i.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setDetents$react_native_screens_release(List<Double> list) {
        list.getClass();
        this.o = list;
    }

    public final void setEventEmitter$react_native_screens_release(bo0 bo0Var) {
        bo0Var.getClass();
        this.j = bo0Var;
    }

    public final void setInitialDetentIndex$react_native_screens_release(int i) {
        this.p = i;
    }

    public final void setNativeContainerBackgroundColor$react_native_screens_release(Integer num) {
        this.n = num;
    }

    public final void setOpen$react_native_screens_release(boolean z) {
        this.k = z;
    }

    public final void setPreferredCornerRadius$react_native_screens_release(float f) {
        this.m = f;
    }

    public final void setPrefersGrabberVisible$react_native_screens_release(boolean z) {
        this.l = z;
    }

    public final void setStateWrapper$react_native_screens_release(mx2 mx2Var) {
        this.i.g = mx2Var;
    }
}
