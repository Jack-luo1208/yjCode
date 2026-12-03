package com.swmansion.rnscreens.gamma.stack.screen;

import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.bv2;
import defpackage.fd3;
import defpackage.fw2;
import defpackage.hw2;
import defpackage.jv1;
import defpackage.lw2;
import defpackage.mx2;
import defpackage.n4;
import defpackage.nw2;
import defpackage.pd3;
import defpackage.t92;
import defpackage.tj1;
import defpackage.ub2;
import defpackage.v23;
import defpackage.w82;
import defpackage.xu2;
import defpackage.ya;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\"H\u0016¢\u0006\u0004\b$\u0010%J-\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b/\u0010.J\u001f\u00101\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010,\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lhw2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lfd3;", "getDelegate", "()Lfd3;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lhw2;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lhw2;Landroid/view/View;I)V", "view", "removeView", "(Lhw2;Landroid/view/View;)V", "removeViewAt", "(Lhw2;I)V", "getChildCount", "(Lhw2;)I", "getChildAt", "(Lhw2;I)Landroid/view/View;", "addEventEmitters", "(Lv23;Lhw2;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lub2;", "props", "Lmx2;", "stateWrapper", "updateState", "(Lhw2;Lub2;Lmx2;)Ljava/lang/Object;", "value", "setActivityMode", "(Lhw2;Ljava/lang/String;)V", "setScreenKey", "", "setPreventNativeDismiss", "(Lhw2;Z)V", "delegate", "Lfd3;", "Companion", "nw2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = StackScreenViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class StackScreenViewManager extends ViewGroupManager<hw2> implements pd3 {
    public static final nw2 Companion = new nw2();
    public static final String REACT_CLASS = "RNSStackScreen";
    private final fd3 delegate;

    public StackScreenViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 24);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, hw2 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (v23) view);
        if (view.getId() == -1) {
            w82.r("[RNScreens] StackScreen must have its tag set when registering event emitters");
            return;
        }
        v23 v23Var = view.h;
        int id = view.getId();
        v23Var.getClass();
        view.setEventEmitter$react_native_screens_release(new lw2(v23Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(hw2 parent, View child, int index) {
        bv2 bv2Var;
        parent.getClass();
        child.getClass();
        if (!(child instanceof xu2)) {
            if (index > parent.getChildCount()) {
                throw new JSApplicationCausedNativeException("[RNScreens] StackHeaderConfig must be the last child of StackScreen. ");
            }
            super.addView((StackScreenViewManager) parent, child, index);
        } else {
            if (index < parent.getChildCount()) {
                throw new JSApplicationCausedNativeException("[RNScreens] StackHeaderConfig must be the last child of StackScreen. ");
            }
            xu2 xu2Var = (xu2) child;
            parent.p = xu2Var;
            WeakReference weakReference = parent.q;
            if (weakReference == null || (bv2Var = (bv2) weakReference.get()) == null) {
                return;
            }
            bv2Var.a(xu2Var, xu2Var);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public hw2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new hw2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(hw2 parent, int index) {
        parent.getClass();
        return (index != parent.getChildCount() || parent.getHeaderConfig$react_native_screens_release() == null) ? parent.getChildAt(index) : parent.getHeaderConfig$react_native_screens_release();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(hw2 parent) {
        parent.getClass();
        return parent.getChildCount() + (parent.getHeaderConfig$react_native_screens_release() != null ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("topWillAppear", tj1.m0(new Pair("registrationName", "onWillAppear"))), new Pair("topWillDisappear", tj1.m0(new Pair("registrationName", "onWillDisappear"))), new Pair("topDidAppear", tj1.m0(new Pair("registrationName", "onDidAppear"))), new Pair("topDidDisappear", tj1.m0(new Pair("registrationName", "onDidDisappear"))), new Pair("topDismiss", tj1.m0(new Pair("registrationName", "onDismiss"))), new Pair("topNativeDismissPrevented", tj1.m0(new Pair("registrationName", "onNativeDismissPrevented"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(hw2 parent, View view) {
        bv2 bv2Var;
        parent.getClass();
        view.getClass();
        if (!(view instanceof xu2)) {
            super.removeView((StackScreenViewManager) parent, view);
            return;
        }
        if (parent.p == ((xu2) view)) {
            parent.p = null;
            WeakReference weakReference = parent.q;
            if (weakReference == null || (bv2Var = (bv2) weakReference.get()) == null) {
                return;
            }
            bv2Var.a(null, null);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(hw2 parent, int index) {
        bv2 bv2Var;
        parent.getClass();
        if (index != getChildCount(parent) - 1 || parent.getHeaderConfig$react_native_screens_release() == null) {
            super.removeViewAt((StackScreenViewManager) parent, index);
            return;
        }
        xu2 headerConfig$react_native_screens_release = parent.getHeaderConfig$react_native_screens_release();
        if (headerConfig$react_native_screens_release == null || parent.p != headerConfig$react_native_screens_release) {
            return;
        }
        parent.p = null;
        WeakReference weakReference = parent.q;
        if (weakReference == null || (bv2Var = (bv2) weakReference.get()) == null) {
            return;
        }
        bv2Var.a(null, null);
    }

    public /* bridge */ void setActivityMode(View view, String str) {
        setActivityMode((hw2) view, str);
    }

    public void setActivityMode(hw2 view, String value) {
        view.getClass();
        if (a21.h(value, "attached")) {
            view.setActivityMode(fw2.i);
        } else if (a21.h(value, "detached")) {
            view.setActivityMode(fw2.h);
        } else {
            w82.g(jv1.g("[RNScreens] Invalid activity mode: ", value, "."));
        }
    }

    public /* bridge */ void setPreventNativeDismiss(View view, boolean z) {
        setPreventNativeDismiss((hw2) view, z);
    }

    public void setPreventNativeDismiss(hw2 view, boolean value) {
        view.getClass();
        view.setPreventNativeDismissEnabled$react_native_screens_release(value);
    }

    public /* bridge */ void setScreenKey(View view, String str) {
        setScreenKey((hw2) view, str);
    }

    public void setScreenKey(hw2 view, String value) {
        view.getClass();
        if (value != null) {
            view.setScreenKey(value);
        } else {
            ya.i("[RNScreens] screenKey must not be null.");
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(hw2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((StackScreenViewManager) view, props, stateWrapper);
    }
}
