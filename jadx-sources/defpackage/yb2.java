package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.ListView;
import com.facebook.react.uimanager.HasChildPressedStateDelay;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yb2 extends mz2 implements HasChildPressedStateDelay {
    public boolean S;
    public boolean T;
    public float U;
    public final int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public Boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb2(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        this.V = ViewConfiguration.get(v23Var).getScaledTouchSlop();
    }

    @Override // defpackage.mz2
    public final boolean d() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return childAt.canScrollVertically(-1);
        }
        View view = this.h;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.c0;
    }

    @Override // defpackage.mz2, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.W = motionEvent.getX();
            this.a0 = false;
        } else if (action == 2) {
            float abs = Math.abs(motionEvent.getX() - this.W);
            if (this.a0 || abs > this.V) {
                this.a0 = true;
                return false;
            }
        }
        if (!super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        ir0.m0(this, motionEvent);
        this.b0 = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    @Override // defpackage.mz2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.S) {
            return;
        }
        this.S = true;
        setProgressViewOffset(this.U);
        setRefreshing(this.T);
    }

    @Override // defpackage.mz2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 1 && this.b0) {
            ir0.l0(this, motionEvent);
            this.b0 = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // com.facebook.react.uimanager.HasChildPressedStateDelay
    public void setHasChildPressedStateDelay(Boolean bool) {
        this.c0 = bool;
    }

    public final void setProgressViewOffset(float f) {
        this.U = f;
        if (this.S) {
            int progressCircleDiameter = getProgressCircleDiameter();
            int round = Math.round(jo0.c0(f)) - progressCircleDiameter;
            int round2 = Math.round(jo0.c0(f + 64.0f)) - progressCircleDiameter;
            this.D = round;
            this.E = round2;
            this.N = true;
            i();
            this.j = false;
        }
    }

    @Override // defpackage.mz2
    public void setRefreshing(boolean z) {
        this.T = z;
        if (this.S) {
            super.setRefreshing(z);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }
}
