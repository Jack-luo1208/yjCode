package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s92 extends ViewGroup implements LifecycleEventListener {
    public du h;
    public boolean i;
    public DialogInterface.OnShowListener j;
    public q92 k;
    public boolean l;
    public boolean m;
    public String n;
    public boolean o;
    public final p92 p;
    public boolean q;

    public s92(v23 v23Var) {
        super(v23Var);
        this.p = new p92(v23Var);
    }

    private final View getContentView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.p);
        if (!getStatusBarTranslucent()) {
            frameLayout.setFitsSystemWindows(true);
        }
        return frameLayout;
    }

    private final Activity getCurrentActivity() {
        Context context = getContext();
        context.getClass();
        return ((v23) context).a.getCurrentActivity();
    }

    public final void a() {
        Context baseContext;
        UiThreadUtil.assertOnUiThread();
        du duVar = this.h;
        if (duVar != null) {
            if (duVar.isShowing()) {
                Window window = duVar.getWindow();
                if (window != null) {
                    Context context = getContext();
                    context.getClass();
                    ((v23) context).a.onExtraWindowDestroy(window);
                }
                Context context2 = duVar.getContext();
                while (!Activity.class.isInstance(context2)) {
                    if (!(context2 instanceof ContextWrapper) || context2 == (baseContext = ((ContextWrapper) context2).getBaseContext())) {
                        context2 = null;
                        break;
                    }
                    context2 = baseContext;
                }
                Activity activity = (Activity) context2;
                if (activity == null || !activity.isFinishing()) {
                    duVar.dismiss();
                }
            }
            this.h = null;
            this.q = true;
            ViewParent parent = this.p.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeViewAt(0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        arrayList.getClass();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        UiThreadUtil.assertOnUiThread();
        this.p.addView(view, i);
    }

    public final void b() {
        Context context = getContext();
        context.getClass();
        ((v23) context).a.removeLifecycleEventListener(this);
        a();
    }

    public final void c() {
        UiThreadUtil.assertOnUiThread();
        if (this.q) {
            a();
        } else if (this.h != null) {
            d();
            return;
        }
        this.q = false;
        String str = this.n;
        int i = a21.h(str, "fade") ? R.style.Theme_FullScreenDialogAnimatedFade : a21.h(str, "slide") ? R.style.Theme_FullScreenDialogAnimatedSlide : R.style.Theme_FullScreenDialog;
        Activity currentActivity = getCurrentActivity();
        Context context = currentActivity != null ? currentActivity : getContext();
        context.getClass();
        du duVar = new du(context, i);
        this.h = duVar;
        Window window = duVar.getWindow();
        if (window == null) {
            ya.i("Required value was null.");
            return;
        }
        window.setFlags(8, 8);
        duVar.setContentView(getContentView());
        d();
        duVar.setOnShowListener(this.j);
        wa waVar = new wa(this, 7, duVar);
        duVar.j.a(duVar, new ez(3, waVar));
        duVar.setOnKeyListener(new r92(waVar, this));
        window.setSoftInputMode(16);
        if (this.o) {
            window.addFlags(WorkletsWebSocket.MAX_MESSAGE_BYTES);
        }
        if (currentActivity != null && (currentActivity.getWindow().getAttributes().flags & 8192) != 0) {
            window.setFlags(8192, 8192);
        }
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        duVar.show();
        Activity currentActivity2 = getCurrentActivity();
        if (currentActivity2 != null) {
            du duVar2 = this.h;
            if (duVar2 == null) {
                w82.r("dialog must exist when we call updateProperties");
                return;
            }
            Window window2 = duVar2.getWindow();
            if (window2 == null) {
                w82.r("dialog must have window when we call updateProperties");
                return;
            }
            Window window3 = currentActivity2.getWindow();
            if (Build.VERSION.SDK_INT > 30) {
                uz1 uz1Var = new uz1(window3.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                f73 ai3Var = i2 >= 35 ? new ai3(window3, uz1Var) : i2 >= 30 ? new zh3(window3, uz1Var) : i2 >= 26 ? new yh3(window3, uz1Var) : new xh3(window3, uz1Var);
                uz1 uz1Var2 = new uz1(window2.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                f73 ai3Var2 = i3 >= 35 ? new ai3(window2, uz1Var2) : i3 >= 30 ? new zh3(window2, uz1Var2) : i3 >= 26 ? new yh3(window2, uz1Var2) : new xh3(window2, uz1Var2);
                if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                    ai3Var.X();
                    ai3Var2.X();
                }
                ai3Var2.U(ai3Var.J());
                WindowInsets rootWindowInsets = window3.getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    wh3 g = wh3.g(null, rootWindowInsets);
                    Iterator it = vs.P(1, 2).iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        if (g.a.s(intValue)) {
                            ai3Var2.Y(intValue);
                        } else {
                            ai3Var2.E(intValue);
                        }
                    }
                }
            } else {
                window2.getDecorView().setSystemUiVisibility(window3.getDecorView().getSystemUiVisibility());
            }
        }
        window.clearFlags(8);
        Context context2 = getContext();
        context2.getClass();
        ((v23) context2).a.onExtraWindowCreate(window);
    }

    public final void d() {
        du duVar = this.h;
        if (duVar == null) {
            w82.r("dialog must exist when we call updateProperties");
            return;
        }
        Window window = duVar.getWindow();
        if (window == null) {
            w82.r("dialog must have window when we call updateProperties");
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        try {
            Window window2 = currentActivity.getWindow();
            if (window2 != null) {
                if ((window2.getAttributes().flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0) {
                    window.addFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
                } else {
                    window.clearFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
                }
            }
            if (getNavigationBarTranslucent()) {
                WindowUtilKt.enableEdgeToEdge(window);
            } else {
                WindowUtilKt.disableEdgeToEdge(window);
                WindowUtilKt.setStatusBarTranslucency(window, getStatusBarTranslucent());
            }
            if (this.i) {
                window.clearFlags(2);
            } else {
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        } catch (IllegalArgumentException e) {
            wg0.i("ReactModalHost", "ReactModalHostView: error while setting window flags: ", e.getMessage());
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.getClass();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        viewStructure.getClass();
        this.p.dispatchProvideStructure(viewStructure);
    }

    public final String getAnimationType() {
        return this.n;
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i) {
        return this.p.getChildAt(i);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.p.getChildCount();
    }

    public final du getDialog() {
        return this.h;
    }

    public final EventDispatcher getEventDispatcher() {
        return this.p.getEventDispatcher$ReactAndroid();
    }

    public final boolean getHardwareAccelerated() {
        return this.o;
    }

    public final boolean getNavigationBarTranslucent() {
        return this.m || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final q92 getOnRequestCloseListener() {
        return this.k;
    }

    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.j;
    }

    public final mx2 getStateWrapper() {
        return this.p.getStateWrapper$ReactAndroid();
    }

    public final boolean getStatusBarTranslucent() {
        return this.l || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final boolean getTransparent() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        context.getClass();
        ((v23) context).a.addLifecycleEventListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.p.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        UiThreadUtil.assertOnUiThread();
        p92 p92Var = this.p;
        p92Var.removeView(p92Var.getChildAt(i));
    }

    public final void setAnimationType(String str) {
        this.n = str;
        this.q = true;
    }

    public final void setDialogRootViewGroupTestId(String str) {
        this.p.setTag(R.id.react_test_id, str);
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.p.setEventDispatcher$ReactAndroid(eventDispatcher);
    }

    public final void setHardwareAccelerated(boolean z) {
        this.o = z;
        this.q = true;
    }

    @Override // android.view.View
    public void setId(int i) {
        super.setId(i);
        this.p.setId(i);
    }

    public final void setNavigationBarTranslucent(boolean z) {
        this.m = z;
        this.q = this.q || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setOnRequestCloseListener(q92 q92Var) {
        this.k = q92Var;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.j = onShowListener;
    }

    public final void setStateWrapper(mx2 mx2Var) {
        this.p.setStateWrapper$ReactAndroid(mx2Var);
    }

    public final void setStatusBarTranslucent(boolean z) {
        this.l = z;
        this.q = this.q || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setTransparent(boolean z) {
        this.i = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
