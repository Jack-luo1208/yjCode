package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p92 extends ad2 implements tj2 {
    public mx2 D;
    public EventDispatcher E;
    public int F;
    public int G;
    public final z21 H;
    public final w21 I;

    public p92(v23 v23Var) {
        super(v23Var);
        this.H = new z21(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.I = new w21(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v23 getReactContext() {
        Context context = getContext();
        context.getClass();
        return (v23) context;
    }

    @Override // defpackage.tj2
    public final void a(View view, MotionEvent motionEvent) {
        if (this.E != null) {
            z21 z21Var = this.H;
            z21Var.getClass();
            z21Var.d = false;
        }
        w21 w21Var = this.I;
        if (w21Var != null) {
            w21Var.f = -1;
        }
    }

    @Override // defpackage.tj2
    public final void b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher = this.E;
        if (eventDispatcher != null) {
            this.H.d(motionEvent, eventDispatcher, getReactContext());
            w21 w21Var = this.I;
            if (w21Var != null) {
                w21Var.c(view, motionEvent, eventDispatcher);
            }
        }
    }

    public final EventDispatcher getEventDispatcher$ReactAndroid() {
        return this.E;
    }

    public final mx2 getStateWrapper$ReactAndroid() {
        return this.D;
    }

    @Override // defpackage.ad2, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        w21 w21Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.E;
        if (eventDispatcher != null && (w21Var = this.I) != null) {
            w21Var.b(motionEvent, eventDispatcher, false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(R.id.react_test_id);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        w21 w21Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.E;
        if (eventDispatcher != null && (w21Var = this.I) != null) {
            w21Var.b(motionEvent, eventDispatcher, true);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // defpackage.ad2, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.E;
        if (eventDispatcher != null) {
            this.H.c(motionEvent, eventDispatcher, getReactContext());
            w21 w21Var = this.I;
            if (w21Var != null) {
                w21Var.b(motionEvent, eventDispatcher, true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // defpackage.ad2, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.F = i;
        this.G = i2;
        float b0 = jo0.b0(i);
        float b02 = jo0.b0(i2);
        mx2 mx2Var = this.D;
        if (mx2Var == null) {
            getReactContext().runOnNativeModulesQueueThread(new o92(this, getReactContext()));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putDouble("screenWidth", b0);
        writableNativeMap.putDouble("screenHeight", b02);
        mx2Var.updateState(writableNativeMap);
    }

    @Override // defpackage.ad2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.E;
        if (eventDispatcher != null) {
            this.H.c(motionEvent, eventDispatcher, getReactContext());
            w21 w21Var = this.I;
            if (w21Var != null) {
                w21Var.b(motionEvent, eventDispatcher, false);
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void setEventDispatcher$ReactAndroid(EventDispatcher eventDispatcher) {
        this.E = eventDispatcher;
    }

    public final void setStateWrapper$ReactAndroid(mx2 mx2Var) {
        this.D = mx2Var;
    }
}
