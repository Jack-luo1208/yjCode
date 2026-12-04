package com.swmansion.rnscreens.gamma.stack.header.config;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.ad0;
import defpackage.bs2;
import defpackage.cw2;
import defpackage.fd3;
import defpackage.fv2;
import defpackage.ij;
import defpackage.jv1;
import defpackage.k02;
import defpackage.ka1;
import defpackage.mu0;
import defpackage.mv2;
import defpackage.mx2;
import defpackage.n4;
import defpackage.nv2;
import defpackage.pd3;
import defpackage.q;
import defpackage.rv2;
import defpackage.sv2;
import defpackage.t92;
import defpackage.tx2;
import defpackage.ub2;
import defpackage.v23;
import defpackage.w82;
import defpackage.wa2;
import defpackage.wb;
import defpackage.xu2;
import defpackage.yu2;
import defpackage.yv2;
import defpackage.zc0;
import defpackage.zu2;
import defpackage.zv2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b%\u0010&J-\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\f\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b.\u0010\"J\u0017\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u0010\"J!\u00101\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b1\u00102J!\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b3\u00102J\u001f\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00105J\u001f\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u00105J!\u00108\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b:\u00109J!\u0010;\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b;\u00109J!\u0010<\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b<\u00102J!\u0010>\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b@\u00105J\u001f\u0010A\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bA\u00105J\u001f\u0010B\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u00105J\u001f\u0010C\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bC\u00105J\u001f\u0010D\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bD\u00105J\u001f\u0010E\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u00105J\u001f\u0010G\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010K\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lxu2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lxu2;", "view", "", "addEventEmitters", "(Lv23;Lxu2;)V", "Lfd3;", "getDelegate", "()Lfd3;", "", "needsCustomLayoutForChildren", "()Z", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Lxu2;Landroid/view/View;I)V", "removeView", "(Lxu2;Landroid/view/View;)V", "removeViewAt", "(Lxu2;I)V", "removeAllViews", "(Lxu2;)V", "getChildCount", "(Lxu2;)I", "getChildAt", "(Lxu2;I)Landroid/view/View;", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lxu2;Lub2;Lmx2;)Ljava/lang/Object;", "onAfterUpdateTransaction", "onDropViewInstance", "value", "setType", "(Lxu2;Ljava/lang/String;)V", "setTitle", "setHidden", "(Lxu2;Z)V", "setTransparent", "setBackButtonHidden", "setBackButtonTintColorNormal", "(Lxu2;Ljava/lang/Integer;)V", "setBackButtonTintColorPressed", "setBackButtonTintColorFocused", "setBackButtonDrawableIconResourceName", "Lcom/facebook/react/bridge/ReadableMap;", "setBackButtonImageIconResource", "(Lxu2;Lcom/facebook/react/bridge/ReadableMap;)V", "setScrollFlagScroll", "setScrollFlagEnterAlways", "setScrollFlagEnterAlwaysCollapsed", "setScrollFlagExitUntilCollapsed", "setScrollFlagSnap", "setToolbarMenuGroupDividerEnabled", "Lcom/facebook/react/bridge/Dynamic;", "setToolbarMenu", "(Lxu2;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableArray;", "updates", "updateToolbarMenuElements", "(Lxu2;Lcom/facebook/react/bridge/ReadableArray;)V", "delegate", "Lfd3;", "Companion", "zu2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = StackHeaderConfigViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public class StackHeaderConfigViewManager extends ViewGroupManager<xu2> implements pd3 {
    public static final zu2 Companion = new zu2();
    public static final String REACT_CLASS = "RNSStackHeaderConfigAndroid";
    private static final String TAG = "StackHeaderConfigViewManager";
    private final fd3 delegate;

    public StackHeaderConfigViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 21);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, xu2 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (v23) view);
        if (view.getId() == -1) {
            w82.r("[RNScreens] StackHeaderConfig must have its tag set when registering event emitters");
            return;
        }
        v23 v23Var = view.D;
        int id = view.getId();
        v23Var.getClass();
        view.setEventEmitter$react_native_screens_release(new yu2(v23Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(xu2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (child instanceof fv2) {
            parent.q((fv2) child);
        } else {
            ka1.g(child, " instead.", "[RNScreens] StackHeaderConfig can only have children of type StackHeaderSubview. Received ");
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public xu2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new xu2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(xu2 parent, int index) {
        parent.getClass();
        return parent.t(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(xu2 parent) {
        parent.getClass();
        return parent.getConfigSubviewsCount$react_native_screens_release();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(xu2 view) {
        view.getClass();
        super.onAfterUpdateTransaction((StackHeaderConfigViewManager) view);
        k02 k02Var = view.b0;
        v23 v23Var = view.D;
        k02Var.a(v23Var, view.W, view.a0, new q(17, view));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : view.c0.entrySet()) {
            String str = (String) entry.getKey();
            yv2 yv2Var = (yv2) entry.getValue();
            k02 k02Var2 = (k02) view.d0.get(str);
            if (k02Var2 == null) {
                k02Var2 = new k02();
            }
            linkedHashMap.put(str, k02Var2);
            k02Var2.a(v23Var, yv2Var.a, yv2Var.b, new mu0(view, 3, str));
        }
        view.d0 = linkedHashMap;
        Map map = view.e0;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            if (view.c0.containsKey((String) entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        view.e0 = linkedHashMap2;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(xu2 view) {
        view.getClass();
        v23 v23Var = view.D;
        v23Var.getClass();
        UIManager E = a21.E(v23Var);
        if (E == null) {
            w82.r("[RNScreens] UIManager must not be null");
            return;
        }
        E.removeUIManagerEventListener(view);
        bs2 bs2Var = view.l0;
        ((wb) bs2Var.e).clear();
        bs2Var.b = true;
        bs2Var.a = false;
        view.m259setInvalidationFlagsgLpVZxs(0);
        view.E = null;
        super.onDropViewInstance((StackHeaderConfigViewManager) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(xu2 parent) {
        parent.getClass();
        fv2 backgroundSubview = parent.getBackgroundSubview();
        if (backgroundSubview != null) {
            parent.v(backgroundSubview);
        }
        fv2 leadingSubview = parent.getLeadingSubview();
        if (leadingSubview != null) {
            parent.v(leadingSubview);
        }
        fv2 centerSubview = parent.getCenterSubview();
        if (centerSubview != null) {
            parent.v(centerSubview);
        }
        fv2 trailingSubview = parent.getTrailingSubview();
        if (trailingSubview != null) {
            parent.v(trailingSubview);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(xu2 parent, View view) {
        parent.getClass();
        view.getClass();
        if (view instanceof fv2) {
            parent.v((fv2) view);
        } else {
            ka1.g(view, " instead.", "[RNScreens] StackHeaderConfig can only have children of type StackHeaderSubview. Attempted to remove ");
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(xu2 parent, int index) {
        parent.getClass();
        fv2 t = parent.t(index);
        if (t != null) {
            parent.v(t);
        }
    }

    public /* bridge */ void setBackButtonDrawableIconResourceName(View view, String str) {
        setBackButtonDrawableIconResourceName((xu2) view, str);
    }

    public void setBackButtonDrawableIconResourceName(xu2 view, String value) {
        view.getClass();
        view.setBackButtonDrawableIconResourceName$react_native_screens_release(value);
    }

    public /* bridge */ void setBackButtonHidden(View view, boolean z) {
        setBackButtonHidden((xu2) view, z);
    }

    public void setBackButtonHidden(xu2 view, boolean value) {
        view.getClass();
        view.setBackButtonHidden$react_native_screens_release(value);
    }

    public /* bridge */ void setBackButtonImageIconResource(View view, ReadableMap readableMap) {
        setBackButtonImageIconResource((xu2) view, readableMap);
    }

    public void setBackButtonImageIconResource(xu2 view, ReadableMap value) {
        view.getClass();
        view.setBackButtonImageIconUri$react_native_screens_release(value != null ? value.getString("uri") : null);
    }

    public /* bridge */ void setBackButtonTintColorFocused(View view, Integer num) {
        setBackButtonTintColorFocused((xu2) view, num);
    }

    public void setBackButtonTintColorFocused(xu2 view, Integer value) {
        view.getClass();
        view.setBackButtonTintColorFocused$react_native_screens_release(value);
    }

    public /* bridge */ void setBackButtonTintColorNormal(View view, Integer num) {
        setBackButtonTintColorNormal((xu2) view, num);
    }

    public void setBackButtonTintColorNormal(xu2 view, Integer value) {
        view.getClass();
        view.setBackButtonTintColorNormal$react_native_screens_release(value);
    }

    public /* bridge */ void setBackButtonTintColorPressed(View view, Integer num) {
        setBackButtonTintColorPressed((xu2) view, num);
    }

    public void setBackButtonTintColorPressed(xu2 view, Integer value) {
        view.getClass();
        view.setBackButtonTintColorPressed$react_native_screens_release(value);
    }

    public /* bridge */ void setHidden(View view, boolean z) {
        setHidden((xu2) view, z);
    }

    public void setHidden(xu2 view, boolean value) {
        view.getClass();
        view.setHidden$react_native_screens_release(value);
    }

    public /* bridge */ void setScrollFlagEnterAlways(View view, boolean z) {
        setScrollFlagEnterAlways((xu2) view, z);
    }

    public void setScrollFlagEnterAlways(xu2 view, boolean value) {
        view.getClass();
        view.setScrollFlagEnterAlways$react_native_screens_release(value);
    }

    public /* bridge */ void setScrollFlagEnterAlwaysCollapsed(View view, boolean z) {
        setScrollFlagEnterAlwaysCollapsed((xu2) view, z);
    }

    public void setScrollFlagEnterAlwaysCollapsed(xu2 view, boolean value) {
        view.getClass();
        view.setScrollFlagEnterAlwaysCollapsed$react_native_screens_release(value);
    }

    public /* bridge */ void setScrollFlagExitUntilCollapsed(View view, boolean z) {
        setScrollFlagExitUntilCollapsed((xu2) view, z);
    }

    public void setScrollFlagExitUntilCollapsed(xu2 view, boolean value) {
        view.getClass();
        view.setScrollFlagExitUntilCollapsed$react_native_screens_release(value);
    }

    public /* bridge */ void setScrollFlagScroll(View view, boolean z) {
        setScrollFlagScroll((xu2) view, z);
    }

    public void setScrollFlagScroll(xu2 view, boolean value) {
        view.getClass();
        view.setScrollFlagScroll$react_native_screens_release(value);
    }

    public /* bridge */ void setScrollFlagSnap(View view, boolean z) {
        setScrollFlagSnap((xu2) view, z);
    }

    public void setScrollFlagSnap(xu2 view, boolean value) {
        view.getClass();
        view.setScrollFlagSnap$react_native_screens_release(value);
    }

    public /* bridge */ void setTitle(View view, String str) {
        setTitle((xu2) view, str);
    }

    public void setTitle(xu2 view, String value) {
        view.getClass();
        if (value == null) {
            value = "";
        }
        view.setTitle$react_native_screens_release(value);
    }

    public /* bridge */ void setToolbarMenu(View view, Dynamic dynamic) {
        setToolbarMenu((xu2) view, dynamic);
    }

    public void setToolbarMenu(xu2 view, Dynamic value) {
        Pair pair;
        view.getClass();
        value.getClass();
        Context context = view.getContext();
        context.getClass();
        if (value.isNull()) {
            zc0 zc0Var = zc0.h;
            pair = new Pair(new nv2(zc0Var, zc0Var), ad0.h);
        } else {
            ReadableMap asMap = (value.isNull() || value.getType() != ReadableType.Map) ? null : value.asMap();
            if (asMap == null) {
                w82.g("[RNScreens] toolbarMenu must be an object.");
                return;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                pair = new Pair(new nv2(wa2.Q(asMap), wa2.P(context, asMap, linkedHashMap)), linkedHashMap);
            }
        }
        nv2 nv2Var = (nv2) pair.h;
        Map<String, yv2> map = (Map) pair.i;
        view.setToolbarMenu$react_native_screens_release(nv2Var);
        view.setToolbarMenuItemIconSourceMap$react_native_screens_release(map);
    }

    public /* bridge */ void setToolbarMenuGroupDividerEnabled(View view, boolean z) {
        setToolbarMenuGroupDividerEnabled((xu2) view, z);
    }

    public void setToolbarMenuGroupDividerEnabled(xu2 view, boolean value) {
        view.getClass();
        view.setToolbarMenuGroupDividerEnabled$react_native_screens_release(value);
    }

    public /* bridge */ void setTransparent(View view, boolean z) {
        setTransparent((xu2) view, z);
    }

    public void setTransparent(xu2 view, boolean value) {
        view.getClass();
        view.setTransparent$react_native_screens_release(value);
    }

    public /* bridge */ void setType(View view, String str) {
        setType((xu2) view, str);
    }

    public void setType(xu2 view, String value) {
        cw2 cw2Var;
        view.getClass();
        if (value != null) {
            int hashCode = value.hashCode();
            if (hashCode != -1078030475) {
                if (hashCode != 102742843) {
                    if (hashCode == 109548807 && value.equals("small")) {
                        cw2Var = cw2.h;
                        view.setType$react_native_screens_release(cw2Var);
                        return;
                    }
                } else if (value.equals("large")) {
                    cw2Var = cw2.j;
                    view.setType$react_native_screens_release(cw2Var);
                    return;
                }
            } else if (value.equals("medium")) {
                cw2Var = cw2.i;
                view.setType$react_native_screens_release(cw2Var);
                return;
            }
        }
        w82.g(jv1.g("[RNScreens] Invalid StackHeaderConfig type: ", value, "."));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(xu2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((StackHeaderConfigViewManager) view, props, stateWrapper);
    }

    public /* bridge */ void updateToolbarMenuElements(View view, ReadableArray readableArray) {
        updateToolbarMenuElements((xu2) view, readableArray);
    }

    public void updateToolbarMenuElements(xu2 view, ReadableArray updates) {
        int i;
        String string;
        view.getClass();
        updates.getClass();
        ArrayList arrayList = new ArrayList(updates.size());
        int size = updates.size();
        int i2 = 0;
        while (i2 < size) {
            ReadableMap map = updates.getMap(i2);
            if (map == null) {
                Log.w(TAG, "[RNScreens] Skipping toolbar menu update at index " + i2 + ": not an object.");
            } else {
                String string2 = map.getString("id");
                if (string2 == null) {
                    Log.w(TAG, "[RNScreens] Skipping toolbar menu update at index " + i2 + ": missing 'id'.");
                } else {
                    Context context = view.getContext();
                    context.getClass();
                    mv2 V = wa2.V(map, "title");
                    mv2 V2 = wa2.V(map, "titleCondensed");
                    mv2 V3 = wa2.V(map, "tooltipText");
                    mv2 V4 = wa2.V(map, "accessibilityLabel");
                    Boolean T = wa2.T(map, "hidden");
                    Boolean T2 = wa2.T(map, "disabled");
                    zv2 zv2Var = tx2.e;
                    i = size;
                    if (!map.hasKey("showAsAction")) {
                        zv2Var = null;
                    } else if (!map.isNull("showAsAction") && (string = map.getString("showAsAction")) != null) {
                        zv2Var = wa2.f0(string);
                    }
                    arrayList.add(new sv2(string2, new rv2(V, V2, V3, V4, T, T2, zv2Var, null, wa2.U(map, context, "iconTintColorNormal"), wa2.U(map, context, "iconTintColorPressed"), wa2.U(map, context, "iconTintColorFocused"), wa2.U(map, context, "iconTintColorDisabled"), wa2.T(map, "checked"), wa2.V(map, "menuTitle")), (map.hasKey("drawableIconResourceName") || map.hasKey("imageIconResource")) ? new yv2(map.getString("drawableIconResourceName"), ij.J(map)) : null));
                    i2++;
                    size = i;
                }
            }
            i = size;
            i2++;
            size = i;
        }
        bs2 bs2Var = view.l0;
        bs2Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ((wb) bs2Var.e).addLast(arrayList);
        if (bs2Var.a) {
            return;
        }
        bs2Var.d();
    }
}
