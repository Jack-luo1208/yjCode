package com.swmansion.rnscreens.gamma.modals.formsheet;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.a21;
import defpackage.ao0;
import defpackage.bo0;
import defpackage.c70;
import defpackage.cj;
import defpackage.co0;
import defpackage.fd3;
import defpackage.go0;
import defpackage.ho0;
import defpackage.ie;
import defpackage.j80;
import defpackage.lc3;
import defpackage.mx2;
import defpackage.n10;
import defpackage.n4;
import defpackage.nn0;
import defpackage.on0;
import defpackage.pd3;
import defpackage.pn0;
import defpackage.qn0;
import defpackage.rz;
import defpackage.t92;
import defpackage.tc3;
import defpackage.tj1;
import defpackage.ub2;
import defpackage.v23;
import defpackage.vn0;
import defpackage.w82;
import defpackage.wn0;
import defpackage.xn0;
import defpackage.yb;
import defpackage.zc0;
import defpackage.zk1;
import defpackage.zk2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010%J\u001f\u0010+\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u001f\u0010.\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010\u001aJ\u001f\u0010/\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b/\u0010%J\u001f\u00100\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b0\u0010%J!\u00101\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020403H\u0016¢\u0006\u0004\b5\u00106J-\u0010;\u001a\u0004\u0018\u0001042\u0006\u0010!\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b=\u0010\u001cJ\u001f\u0010>\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b@\u0010\u001cR\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lao0;", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lao0;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lao0;Landroid/view/View;I)V", "removeView", "(Lao0;Landroid/view/View;)V", "removeViewAt", "(Lao0;I)V", "removeAllViews", "(Lao0;)V", "getChildCount", "(Lao0;)I", "getChildAt", "(Lao0;I)Landroid/view/View;", "view", "", "value", "setIsOpen", "(Lao0;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "setDetents", "(Lao0;Lcom/facebook/react/bridge/ReadableArray;)V", "setPrefersGrabberVisible", "", "setPreferredCornerRadius", "(Lao0;F)V", "setLargestUndimmedDetentIndex", "setInitialDetentIndex", "setPrefersScrollingExpandsWhenScrolledToEdge", "setPreventNativeDismiss", "setNativeContainerBackgroundColor", "(Lao0;Ljava/lang/Integer;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lub2;", "props", "Lmx2;", "stateWrapper", "updateState", "(Lao0;Lub2;Lmx2;)Ljava/lang/Object;", "onAfterUpdateTransaction", "addEventEmitters", "(Lv23;Lao0;)V", "onDropViewInstance", "delegate", "Lfd3;", "Companion", "co0", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = FormSheetHostViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class FormSheetHostViewManager extends ViewGroupManager<ao0> implements pd3 {
    public static final co0 Companion = new co0();
    public static final String REACT_CLASS = "RNSFormSheetHost";
    private final fd3 delegate;

    public FormSheetHostViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 10);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, ao0 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (v23) view);
        if (view.getId() == -1) {
            w82.r("[RNScreens] FormSheetHost must have its tag set when registering event emitters");
            return;
        }
        v23 v23Var = view.h;
        int id = view.getId();
        v23Var.getClass();
        view.setEventEmitter$react_native_screens_release(new bo0(v23Var, id));
        xn0 xn0Var = view.r;
        xn0Var.i.c(xn0.j[0], view.getEventEmitter$react_native_screens_release());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(ao0 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        parent.q.addView(child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ao0 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new ao0(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(ao0 parent, int index) {
        parent.getClass();
        return parent.q.getChildAt(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(ao0 parent) {
        parent.getClass();
        return parent.getReactSubviewCount$react_native_screens_release();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("topNativeDismiss", tj1.m0(new Pair("registrationName", "onNativeDismiss"))), new Pair("topSyncFlush", tj1.m0(new Pair("registrationName", "onSyncFlush"))), new Pair("topWillAppear", tj1.m0(new Pair("registrationName", "onWillAppear"))), new Pair("topDidAppear", tj1.m0(new Pair("registrationName", "onDidAppear"))), new Pair("topWillDisappear", tj1.m0(new Pair("registrationName", "onWillDisappear"))), new Pair("topDidDisappear", tj1.m0(new Pair("registrationName", "onDidDisappear"))), new Pair("topDetentChanged", tj1.m0(new Pair("registrationName", "onDetentChanged"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ao0 view) {
        vn0 vn0Var;
        view.getClass();
        super.onAfterUpdateTransaction((FormSheetHostViewManager) view);
        boolean z = view.k;
        List list = view.o;
        boolean z2 = view.l;
        int i = view.p;
        float f = view.m;
        Integer num = view.n;
        pn0 pn0Var = new pn0(z, list, z2, i, f, num);
        xn0 xn0Var = view.r;
        on0 on0Var = xn0Var.f;
        pn0 pn0Var2 = xn0Var.a;
        xn0Var.a = pn0Var;
        boolean z3 = !pn0Var2.a && z;
        if (!a21.h(pn0Var2.b, list) || z3) {
            yb ybVar = xn0Var.g;
            Double valueOf = Double.valueOf(1.0d);
            if (list.isEmpty()) {
                vn0Var = new vn0(0, zk2.w(valueOf));
            } else {
                try {
                    vn0Var = new vn0(0, list);
                } catch (IllegalArgumentException e) {
                    Log.e("[RNScreens]", "Invalid FormSheet detents: " + list + ". Falling back to large detent.", e);
                    vn0Var = new vn0(0, zk2.w(valueOf));
                }
            }
            ybVar.k = vn0Var;
            ybVar.d = pn0Var.d;
            ybVar.e = z3;
            ybVar.i();
        }
        boolean z4 = pn0Var2.c;
        boolean z5 = pn0Var.c;
        if (z4 != z5) {
            xn0Var.b.setGrabberVisible$react_native_screens_release(z5);
        }
        float f2 = pn0Var2.e;
        float f3 = pn0Var.e;
        if (f2 != f3 && on0Var.h) {
            on0Var.b = f3;
            FrameLayout frameLayout = on0Var.a;
            if (frameLayout != null) {
                Drawable background = frameLayout.getBackground();
                zk1 zk1Var = background instanceof zk1 ? (zk1) background : null;
                if (zk1Var != null) {
                    on0Var.b(zk1Var);
                } else if (!on0Var.d) {
                    on0Var.d = true;
                    frameLayout.addOnLayoutChangeListener(new nn0(on0Var, 1));
                }
            }
        }
        if (!a21.h(pn0Var2.f, num)) {
            on0Var.c = num;
            FrameLayout frameLayout2 = on0Var.a;
            if (frameLayout2 != null) {
                Drawable background2 = frameLayout2.getBackground();
                zk1 zk1Var2 = background2 instanceof zk1 ? (zk1) background2 : null;
                if (zk1Var2 != null) {
                    on0Var.a(zk1Var2);
                } else if (!on0Var.e) {
                    on0Var.e = true;
                    frameLayout2.addOnLayoutChangeListener(new nn0(on0Var, 0));
                }
            }
        }
        if (pn0Var2.a != z) {
            go0 go0Var = xn0Var.h;
            go0Var.g = z;
            go0Var.a();
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ao0 view) {
        view.getClass();
        xn0 xn0Var = view.r;
        j80 j80Var = xn0Var.e;
        if (j80Var != null) {
            ((BottomSheetBehavior) j80Var.e).I((cj) j80Var.f);
        }
        go0 go0Var = xn0Var.h;
        AnimatorSet animatorSet = go0Var.i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        go0Var.i = null;
        go0Var.a.setOnShowListener(null);
        go0Var.f = ho0.h;
        rz rzVar = go0Var.j;
        ie ieVar = (ie) rzVar.j;
        ((c70) ieVar.k).setOnClickListener(new n10(2));
        ((wn0) rzVar.i).setOnCancelListener(null);
        qn0 qn0Var = (qn0) xn0Var.g.h;
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(qn0Var, null);
        xn0Var.c.dismiss();
        super.onDropViewInstance((FormSheetHostViewManager) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(ao0 parent) {
        parent.getClass();
        parent.q.removeAllViews();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(ao0 parent, View child) {
        parent.getClass();
        child.getClass();
        parent.q.removeView(child);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(ao0 parent, int index) {
        parent.getClass();
        parent.q.removeViewAt(index);
    }

    public /* bridge */ void setDetents(View view, ReadableArray readableArray) {
        setDetents((ao0) view, readableArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ao0, java.lang.Object] */
    public void setDetents(ao0 view, ReadableArray value) {
        ?? r0;
        view.getClass();
        if (value != null) {
            int size = value.size();
            r0 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                r0.add(Double.valueOf(value.getDouble(i)));
            }
        } else {
            r0 = zc0.h;
        }
        view.setDetents$react_native_screens_release(r0);
    }

    public /* bridge */ void setInitialDetentIndex(View view, int i) {
        setInitialDetentIndex((ao0) view, i);
    }

    public void setInitialDetentIndex(ao0 view, int value) {
        view.getClass();
        view.setInitialDetentIndex$react_native_screens_release(value);
    }

    public /* bridge */ void setIsOpen(View view, boolean z) {
        setIsOpen((ao0) view, z);
    }

    public void setIsOpen(ao0 view, boolean value) {
        view.getClass();
        view.setOpen$react_native_screens_release(value);
    }

    public /* bridge */ void setLargestUndimmedDetentIndex(View view, int i) {
        setLargestUndimmedDetentIndex((ao0) view, i);
    }

    public void setLargestUndimmedDetentIndex(ao0 view, int value) {
        view.getClass();
    }

    public /* bridge */ void setNativeContainerBackgroundColor(View view, Integer num) {
        setNativeContainerBackgroundColor((ao0) view, num);
    }

    public void setNativeContainerBackgroundColor(ao0 view, Integer value) {
        view.getClass();
        view.setNativeContainerBackgroundColor$react_native_screens_release(value);
    }

    public /* bridge */ void setPreferredCornerRadius(View view, float f) {
        setPreferredCornerRadius((ao0) view, f);
    }

    public void setPreferredCornerRadius(ao0 view, float value) {
        view.getClass();
        view.setPreferredCornerRadius$react_native_screens_release(value);
    }

    public /* bridge */ void setPrefersGrabberVisible(View view, boolean z) {
        setPrefersGrabberVisible((ao0) view, z);
    }

    public void setPrefersGrabberVisible(ao0 view, boolean value) {
        view.getClass();
        view.setPrefersGrabberVisible$react_native_screens_release(value);
    }

    public /* bridge */ void setPrefersScrollingExpandsWhenScrolledToEdge(View view, boolean z) {
        setPrefersScrollingExpandsWhenScrolledToEdge((ao0) view, z);
    }

    public void setPrefersScrollingExpandsWhenScrolledToEdge(ao0 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setPreventNativeDismiss(View view, boolean z) {
        setPreventNativeDismiss((ao0) view, z);
    }

    public void setPreventNativeDismiss(ao0 view, boolean value) {
        view.getClass();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ao0 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((FormSheetHostViewManager) view, props, stateWrapper);
    }
}
