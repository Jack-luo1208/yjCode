package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sn0 extends ad2 implements tj2, UIManagerListener, ViewTreeObserver.OnPreDrawListener {
    public final wk0 D;
    public rn0 E;
    public final z21 F;
    public final w21 G;
    public boolean H;

    public sn0(Context context, wk0 wk0Var) {
        super(context);
        this.D = wk0Var;
        this.F = new z21(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.G = new w21(this);
        }
    }

    private final EventDispatcher getEventDispatcher() {
        v23 themedReactContext = getThemedReactContext();
        themedReactContext.getClass();
        return a21.x(themedReactContext);
    }

    private final v23 getThemedReactContext() {
        Context context = getContext();
        context.getClass();
        return (v23) context;
    }

    @Override // defpackage.tj2
    public final void a(View view, MotionEvent motionEvent) {
        if (getEventDispatcher() != null) {
            z21 z21Var = this.F;
            z21Var.getClass();
            z21Var.d = false;
        }
        w21 w21Var = this.G;
        if (w21Var != null) {
            w21Var.f = -1;
        }
    }

    @Override // defpackage.tj2
    public final void b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            this.F.d(motionEvent, eventDispatcher, getThemedReactContext());
            w21 w21Var = this.G;
            if (w21Var != null) {
                w21Var.c(view, motionEvent, eventDispatcher);
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.H = false;
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final rn0 getContentSizeChangeDelegate$react_native_screens_release() {
        return this.E;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        v23 themedReactContext = getThemedReactContext();
        themedReactContext.getClass();
        UIManager E = a21.E(themedReactContext);
        if (E != null) {
            E.addUIManagerEventListener(this);
        } else {
            w82.r("[RNScreens] UIManager must not be null");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
        v23 themedReactContext = getThemedReactContext();
        themedReactContext.getClass();
        UIManager E = a21.E(themedReactContext);
        if (E != null) {
            E.removeUIManagerEventListener(this);
        } else {
            w82.r("[RNScreens] UIManager must not be null");
        }
    }

    @Override // defpackage.ad2, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        w21 w21Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null && (w21Var = this.G) != null) {
            w21Var.b(motionEvent, eventDispatcher, false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        w21 w21Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null && (w21Var = this.G) != null) {
            w21Var.b(motionEvent, eventDispatcher, true);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // defpackage.ad2, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            this.F.c(motionEvent, eventDispatcher, getThemedReactContext());
            w21 w21Var = this.G;
            if (w21Var != null) {
                w21Var.b(motionEvent, eventDispatcher, true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        return !this.H;
    }

    @Override // defpackage.ad2, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.H = true;
        this.D.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // defpackage.ad2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            this.F.c(motionEvent, eventDispatcher, getThemedReactContext());
            w21 w21Var = this.G;
            if (w21Var != null) {
                w21Var.b(motionEvent, eventDispatcher, false);
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // defpackage.ad2, android.view.ViewGroup
    public final void onViewAdded(View view) {
        view.getClass();
        super.onViewAdded(view);
        tn0 tn0Var = view instanceof tn0 ? (tn0) view : null;
        if (tn0Var != null) {
            tn0Var.setContentSizeChangeDelegate(this.E);
        }
    }

    @Override // defpackage.ad2, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        view.getClass();
        super.onViewRemoved(view);
        tn0 tn0Var = view instanceof tn0 ? (tn0) view : null;
        if (tn0Var != null) {
            tn0Var.setContentSizeChangeDelegate(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void setContentSizeChangeDelegate$react_native_screens_release(rn0 rn0Var) {
        this.E = rn0Var;
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
    }
}
