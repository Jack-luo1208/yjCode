package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i03 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, UIManagerListener {
    public static final /* synthetic */ v91[] o = {ah2.a.d(new cp1(i03.class, "nativeContainerBackgroundColor", "getNativeContainerBackgroundColor()Ljava/lang/Integer;", 0))};
    public final v23 h;
    public final ArrayList i;
    public final ru j;
    public boolean k;
    public final g03 l;
    public j03 m;
    public final li n;

    public i03(v23 v23Var) {
        super(v23Var);
        this.h = v23Var;
        this.i = new ArrayList();
        iu1 iu1Var = new iu1(0, this, i03.class, "forceSubtreeMeasureAndLayoutPass", "forceSubtreeMeasureAndLayoutPass()V", 0, 2);
        ru ruVar = new ru();
        ruVar.c = this;
        ruVar.d = iu1Var;
        this.j = ruVar;
        g03 g03Var = new g03(v23Var);
        g03Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.l = g03Var;
        this.n = new li(6, this);
        addView(g03Var);
        zi2 zi2Var = g03Var.u;
        ArrayList arrayList = zi2Var.a;
        if (zi2Var.b || arrayList.contains(this)) {
            w82.r("[RNScreens] Failed to register TabsHost as navigation state observer");
            throw null;
        }
        arrayList.add(this);
        UIManager E = a21.E(v23Var);
        if (E != null) {
            E.addUIManagerEventListener(this);
        } else {
            w82.r("[RNScreens] UIManager must not be null");
            throw null;
        }
    }

    public final void a() {
        ru ruVar = this.j;
        if (ruVar != null) {
            if (!this.k) {
                if (ruVar.a) {
                    return;
                }
                ruVar.a = true;
                ((i03) ruVar.c).post(new ek1(19, ruVar));
                return;
            }
            if (ruVar.b) {
                return;
            }
            ruVar.b = true;
            v62 v62Var = v62.f;
            if (v62Var == null) {
                w82.r("ReactChoreographer needs to be initialized.");
            } else {
                v62Var.b(u62.j, new rl(2, ruVar));
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.l.f();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // android.view.View
    public final void forceLayout() {
        super.forceLayout();
        a();
    }

    public final gt getColorScheme$react_native_screens_release() {
        return this.l.getColorScheme$react_native_screens_release();
    }

    public final j03 getEventEmitter$react_native_screens_release() {
        j03 j03Var = this.m;
        if (j03Var != null) {
            return j03Var;
        }
        a21.Z("eventEmitter");
        throw null;
    }

    public final Integer getNativeContainerBackgroundColor() {
        v91 v91Var = o[0];
        li liVar = this.n;
        liVar.getClass();
        v91Var.getClass();
        return (Integer) liVar.a;
    }

    public final v23 getReactContext() {
        return this.h;
    }

    public final boolean getRejectStaleNavigationStateUpdates$react_native_screens_release() {
        return this.l.getRejectStaleNavigationStateUpdates$react_native_screens_release();
    }

    public final boolean getTabBarHidden() {
        return this.l.getTabBarHidden$react_native_screens_release();
    }

    public final boolean getTabBarRespectsIMEInsets() {
        return this.l.getTabBarRespectsIMEInsets$react_native_screens_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getId();
        getViewTreeObserver().addOnPreDrawListener(this);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.k = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.k = true;
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        a();
    }

    public final void setColorScheme$react_native_screens_release(gt gtVar) {
        gtVar.getClass();
        this.l.setColorScheme$react_native_screens_release(gtVar);
    }

    public final void setEventEmitter$react_native_screens_release(j03 j03Var) {
        j03Var.getClass();
        this.m = j03Var;
    }

    public final void setNativeContainerBackgroundColor(Integer num) {
        this.n.c(o[0], num);
    }

    public final void setRejectStaleNavigationStateUpdates$react_native_screens_release(boolean z) {
        this.l.setRejectStaleNavigationStateUpdates$react_native_screens_release(z);
    }

    public final void setTabBarHidden(boolean z) {
        this.l.setTabBarHidden$react_native_screens_release(z);
    }

    public final void setTabBarRespectsIMEInsets(boolean z) {
        this.l.setTabBarRespectsIMEInsets$react_native_screens_release(z);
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
