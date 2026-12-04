package com.swmansion.rnscreens;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.an2;
import defpackage.fd3;
import defpackage.gk2;
import defpackage.i;
import defpackage.ir0;
import defpackage.jo0;
import defpackage.km2;
import defpackage.lm2;
import defpackage.mx2;
import defpackage.n20;
import defpackage.n4;
import defpackage.nb0;
import defpackage.nm2;
import defpackage.pd3;
import defpackage.pm2;
import defpackage.t92;
import defpackage.tj1;
import defpackage.ub2;
import defpackage.v23;
import defpackage.vq2;
import defpackage.vr2;
import defpackage.w82;
import defpackage.wm2;
import defpackage.wn2;
import defpackage.zk1;
import defpackage.zk2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001kB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b$\u0010%J\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015¢\u0006\u0004\b\u0010\u0010\u001aJ!\u0010'\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b*\u0010(J\u001f\u0010-\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b/\u0010(J!\u00101\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b1\u0010(J!\u00103\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b3\u0010(J!\u00105\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b5\u0010(J\u001f\u00107\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00106\u001a\u00020+H\u0016¢\u0006\u0004\b7\u0010.J\u001f\u00109\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010.J\u001f\u0010;\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010:\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010.J!\u0010=\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b=\u0010\u001aJ!\u0010?\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010>\u001a\u00020+H\u0016¢\u0006\u0004\b?\u0010.J!\u0010A\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010@\u001a\u00020+H\u0016¢\u0006\u0004\bA\u0010.J!\u0010B\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bD\u0010.J!\u0010E\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bE\u0010CJ\u001f\u0010F\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bF\u0010.J#\u0010G\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bG\u0010(J!\u0010H\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bH\u0010.J!\u0010I\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\bI\u0010\u001aJ!\u0010J\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bJ\u0010.J!\u0010K\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bK\u0010.J#\u0010M\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bM\u0010NJ!\u0010O\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bO\u0010.J!\u0010P\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bP\u0010.J#\u0010Q\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bQ\u0010(J#\u0010R\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bR\u0010(J#\u0010S\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bS\u0010(J#\u0010T\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bT\u0010(J#\u0010U\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bU\u0010(J!\u0010V\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bV\u0010.J!\u0010W\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bW\u0010.J!\u0010X\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bX\u0010.J!\u0010Z\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\\\u0010\u001aJ\u001f\u0010]\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b]\u0010.J\u001f\u0010^\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b^\u0010\u0011J\u001f\u0010_\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b_\u0010.J\u001f\u0010`\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b`\u0010\u001aJ!\u0010a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\ba\u0010(J\u001b\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0bH\u0016¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00020eH\u0014¢\u0006\u0004\bf\u0010gR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/swmansion/rnscreens/ScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lpm2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lpm2;", "view", "", "activityState", "", "setActivityState", "(Lpm2;F)V", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Lpm2;Landroid/view/View;I)V", "removeViewAt", "(Lpm2;I)V", "removeView", "(Lpm2;Landroid/view/View;)V", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lpm2;Lub2;Lmx2;)Ljava/lang/Object;", "onAfterUpdateTransaction", "(Lpm2;)V", "presentation", "setStackPresentation", "(Lpm2;Ljava/lang/String;)V", "animation", "setStackAnimation", "", "gestureEnabled", "setGestureEnabled", "(Lpm2;Z)V", "setReplaceAnimation", "screenOrientation", "setScreenOrientation", "statusBarAnimation", "setStatusBarAnimation", "statusBarStyle", "setStatusBarStyle", "statusBarHidden", "setStatusBarHidden", "navigationBarHidden", "setNavigationBarHidden", "nativeBackButtonDismissalEnabled", "setNativeBackButtonDismissalEnabled", "value", "setSheetElevation", "sheetShouldOverflowTopInset", "setSheetShouldOverflowTopInset", "sheetDefaultResizeAnimationEnabled", "setSheetDefaultResizeAnimationEnabled", "setStatusBarColor", "(Lpm2;Ljava/lang/Integer;)V", "setStatusBarTranslucent", "setNavigationBarColor", "setNavigationBarTranslucent", "setFullScreenSwipeEnabled", "setFullScreenSwipeShadowEnabled", "setTransitionDuration", "setHideKeyboardOnSwipe", "setCustomAnimationOnSwipe", "Lcom/facebook/react/bridge/ReadableMap;", "setGestureResponseDistance", "(Lpm2;Lcom/facebook/react/bridge/ReadableMap;)V", "setHomeIndicatorHidden", "setPreventNativeDismiss", "setSwipeDirection", "setBottomScrollEdgeEffect", "setLeftScrollEdgeEffect", "setRightScrollEdgeEffect", "setTopScrollEdgeEffect", "setSynchronousShadowStateUpdatesEnabled", "setIosOrientationInheritanceFixEnabled", "setAndroidResetScreenShadowStateOnOrientationChangeEnabled", "Lcom/facebook/react/bridge/ReadableArray;", "setSheetAllowedDetents", "(Lpm2;Lcom/facebook/react/bridge/ReadableArray;)V", "setSheetLargestUndimmedDetent", "setSheetGrabberVisible", "setSheetCornerRadius", "setSheetExpandsWhenScrolledToEdge", "setSheetInitialDetent", "setScreenId", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lfd3;", "getDelegate", "()Lfd3;", "delegate", "Lfd3;", "Companion", "wn2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ScreenViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public class ScreenViewManager extends ViewGroupManager<pm2> implements pd3 {
    public static final wn2 Companion = new wn2();
    public static final String REACT_CLASS = "RNSScreen";
    private final fd3 delegate;

    public ScreenViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 15);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(pm2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (child instanceof wm2) {
            ((wm2) child).setDelegate$react_native_screens_release(parent);
        } else if (child instanceof an2) {
            parent.setFooter((an2) child);
        }
        super.addView((ScreenViewManager) parent, child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public pm2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new pm2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("topDismissed", tj1.m0(new Pair("registrationName", "onDismissed"))), new Pair("topWillAppear", tj1.m0(new Pair("registrationName", "onWillAppear"))), new Pair("topAppear", tj1.m0(new Pair("registrationName", "onAppear"))), new Pair("topWillDisappear", tj1.m0(new Pair("registrationName", "onWillDisappear"))), new Pair("topDisappear", tj1.m0(new Pair("registrationName", "onDisappear"))), new Pair("topHeaderHeightChange", tj1.m0(new Pair("registrationName", "onHeaderHeightChange"))), new Pair("topHeaderBackButtonClicked", tj1.m0(new Pair("registrationName", "onHeaderBackButtonClicked"))), new Pair("topTransitionProgress", tj1.m0(new Pair("registrationName", "onTransitionProgress"))), new Pair("topSheetDetentChanged", tj1.m0(new Pair("registrationName", "onSheetDetentChanged"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(pm2 view) {
        view.getClass();
        super.onAfterUpdateTransaction((ScreenViewManager) view);
        if (view.A) {
            int i = 0;
            view.A = false;
            if (view.s != nm2.k || view.getBackground() == null) {
                return;
            }
            Drawable background = view.getBackground();
            zk1 zk1Var = background instanceof zk1 ? (zk1) background : null;
            if (zk1Var != null) {
                float max = Math.max(jo0.b0(view.B), 0.0f);
                gk2 gk2Var = new gk2();
                gk2 gk2Var2 = new gk2();
                i iVar = new i(0.0f);
                i iVar2 = new i(0.0f);
                nb0 nb0Var = new nb0(i);
                nb0 nb0Var2 = new nb0(i);
                nb0 nb0Var3 = new nb0(i);
                nb0 nb0Var4 = new nb0(i);
                ir0 n = n20.n(0);
                i iVar3 = new i(max);
                ir0 n2 = n20.n(0);
                i iVar4 = new i(max);
                vq2 vq2Var = new vq2();
                vq2Var.a = n;
                vq2Var.b = n2;
                vq2Var.c = gk2Var;
                vq2Var.d = gk2Var2;
                vq2Var.e = iVar3;
                vq2Var.f = iVar4;
                vq2Var.g = iVar;
                vq2Var.h = iVar2;
                vq2Var.i = nb0Var;
                vq2Var.j = nb0Var2;
                vq2Var.k = nb0Var3;
                vq2Var.l = nb0Var4;
                zk1Var.setShapeAppearanceModel(vq2Var);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(pm2 parent, View view) {
        parent.getClass();
        view.getClass();
        super.removeView((ScreenViewManager) parent, view);
        if (view instanceof an2) {
            parent.setFooter(null);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(pm2 parent, int index) {
        parent.getClass();
        if (parent.getChildAt(index) instanceof an2) {
            parent.setFooter(null);
        }
        super.removeViewAt((ScreenViewManager) parent, index);
    }

    public /* bridge */ void setActivityState(View view, float f) {
        setActivityState((pm2) view, f);
    }

    public void setActivityState(pm2 view, float activityState) {
        view.getClass();
        setActivityState(view, (int) activityState);
    }

    public final void setActivityState(pm2 view, int activityState) {
        view.getClass();
        if (activityState == -1) {
            return;
        }
        if (activityState == 0) {
            view.setActivityState(km2.h);
        } else if (activityState == 1) {
            view.setActivityState(km2.i);
        } else {
            if (activityState != 2) {
                return;
            }
            view.setActivityState(km2.j);
        }
    }

    public /* bridge */ void setAndroidResetScreenShadowStateOnOrientationChangeEnabled(View view, boolean z) {
        setAndroidResetScreenShadowStateOnOrientationChangeEnabled((pm2) view, z);
    }

    public void setAndroidResetScreenShadowStateOnOrientationChangeEnabled(pm2 view, boolean value) {
    }

    public /* bridge */ void setBottomScrollEdgeEffect(View view, String str) {
        setBottomScrollEdgeEffect((pm2) view, str);
    }

    public void setBottomScrollEdgeEffect(pm2 view, String value) {
    }

    public /* bridge */ void setCustomAnimationOnSwipe(View view, boolean z) {
        setCustomAnimationOnSwipe((pm2) view, z);
    }

    public void setCustomAnimationOnSwipe(pm2 view, boolean value) {
    }

    public /* bridge */ void setFullScreenSwipeEnabled(View view, String str) {
        setFullScreenSwipeEnabled((pm2) view, str);
    }

    public void setFullScreenSwipeEnabled(pm2 view, String value) {
    }

    public /* bridge */ void setFullScreenSwipeShadowEnabled(View view, boolean z) {
        setFullScreenSwipeShadowEnabled((pm2) view, z);
    }

    public void setFullScreenSwipeShadowEnabled(pm2 view, boolean value) {
    }

    public /* bridge */ void setGestureEnabled(View view, boolean z) {
        setGestureEnabled((pm2) view, z);
    }

    public void setGestureEnabled(pm2 view, boolean gestureEnabled) {
        view.getClass();
        view.setGestureEnabled(gestureEnabled);
    }

    public /* bridge */ void setGestureResponseDistance(View view, ReadableMap readableMap) {
        setGestureResponseDistance((pm2) view, readableMap);
    }

    public void setGestureResponseDistance(pm2 view, ReadableMap value) {
    }

    public /* bridge */ void setHideKeyboardOnSwipe(View view, boolean z) {
        setHideKeyboardOnSwipe((pm2) view, z);
    }

    public void setHideKeyboardOnSwipe(pm2 view, boolean value) {
    }

    public /* bridge */ void setHomeIndicatorHidden(View view, boolean z) {
        setHomeIndicatorHidden((pm2) view, z);
    }

    public void setHomeIndicatorHidden(pm2 view, boolean value) {
    }

    public /* bridge */ void setIosOrientationInheritanceFixEnabled(View view, boolean z) {
        setIosOrientationInheritanceFixEnabled((pm2) view, z);
    }

    public void setIosOrientationInheritanceFixEnabled(pm2 view, boolean value) {
    }

    public /* bridge */ void setLeftScrollEdgeEffect(View view, String str) {
        setLeftScrollEdgeEffect((pm2) view, str);
    }

    public void setLeftScrollEdgeEffect(pm2 view, String value) {
    }

    public /* bridge */ void setNativeBackButtonDismissalEnabled(View view, boolean z) {
        setNativeBackButtonDismissalEnabled((pm2) view, z);
    }

    public void setNativeBackButtonDismissalEnabled(pm2 view, boolean nativeBackButtonDismissalEnabled) {
        view.getClass();
        view.setNativeBackButtonDismissalEnabled(nativeBackButtonDismissalEnabled);
    }

    public /* bridge */ void setNavigationBarColor(View view, Integer num) {
        setNavigationBarColor((pm2) view, num);
    }

    public void setNavigationBarColor(pm2 view, Integer value) {
        view.getClass();
    }

    public /* bridge */ void setNavigationBarHidden(View view, boolean z) {
        setNavigationBarHidden((pm2) view, z);
    }

    public void setNavigationBarHidden(pm2 view, boolean navigationBarHidden) {
        view.getClass();
        view.setNavigationBarHidden(Boolean.valueOf(navigationBarHidden));
    }

    public /* bridge */ void setNavigationBarTranslucent(View view, boolean z) {
        setNavigationBarTranslucent((pm2) view, z);
    }

    public void setNavigationBarTranslucent(pm2 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setPreventNativeDismiss(View view, boolean z) {
        setPreventNativeDismiss((pm2) view, z);
    }

    public void setPreventNativeDismiss(pm2 view, boolean value) {
    }

    public /* bridge */ void setReplaceAnimation(View view, String str) {
        setReplaceAnimation((pm2) view, str);
    }

    public void setReplaceAnimation(pm2 view, String animation) {
        lm2 lm2Var;
        view.getClass();
        if (animation == null || animation.equals("pop")) {
            lm2Var = lm2.i;
        } else {
            if (!animation.equals("push")) {
                w82.g("Unknown replace animation type ".concat(animation));
                return;
            }
            lm2Var = lm2.h;
        }
        view.setReplaceAnimation(lm2Var);
    }

    public /* bridge */ void setRightScrollEdgeEffect(View view, String str) {
        setRightScrollEdgeEffect((pm2) view, str);
    }

    public void setRightScrollEdgeEffect(pm2 view, String value) {
    }

    public /* bridge */ void setScreenId(View view, String str) {
        setScreenId((pm2) view, str);
    }

    public void setScreenId(pm2 view, String value) {
        view.getClass();
        if (value == null || value.length() == 0) {
            value = null;
        }
        view.setScreenId(value);
    }

    public /* bridge */ void setScreenOrientation(View view, String str) {
        setScreenOrientation((pm2) view, str);
    }

    public void setScreenOrientation(pm2 view, String screenOrientation) {
        view.getClass();
        view.setScreenOrientation(screenOrientation);
    }

    public /* bridge */ void setSheetAllowedDetents(View view, ReadableArray readableArray) {
        setSheetAllowedDetents((pm2) view, readableArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    public void setSheetAllowedDetents(pm2 view, ReadableArray value) {
        ?? w;
        view.getClass();
        if (value == null || value.size() <= 0) {
            w = zk2.w(Double.valueOf(1.0d));
        } else {
            int size = value.size();
            w = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                w.add(Double.valueOf(value.getDouble(i)));
            }
        }
        view.setSheetDetents(new vr2(w));
    }

    public /* bridge */ void setSheetCornerRadius(View view, float f) {
        setSheetCornerRadius((pm2) view, f);
    }

    public void setSheetCornerRadius(pm2 view, float value) {
        view.getClass();
        view.setSheetCornerRadius(value);
    }

    public /* bridge */ void setSheetDefaultResizeAnimationEnabled(View view, boolean z) {
        setSheetDefaultResizeAnimationEnabled((pm2) view, z);
    }

    public void setSheetDefaultResizeAnimationEnabled(pm2 view, boolean sheetDefaultResizeAnimationEnabled) {
        if (view != null) {
            view.setSheetDefaultResizeAnimationEnabled(sheetDefaultResizeAnimationEnabled);
        }
    }

    public /* bridge */ void setSheetElevation(View view, int i) {
        setSheetElevation((pm2) view, i);
    }

    public void setSheetElevation(pm2 view, int value) {
        if (view != null) {
            view.setSheetElevation(value);
        }
    }

    public /* bridge */ void setSheetExpandsWhenScrolledToEdge(View view, boolean z) {
        setSheetExpandsWhenScrolledToEdge((pm2) view, z);
    }

    public void setSheetExpandsWhenScrolledToEdge(pm2 view, boolean value) {
        view.getClass();
        view.setSheetExpandsWhenScrolledToEdge(value);
    }

    public /* bridge */ void setSheetGrabberVisible(View view, boolean z) {
        setSheetGrabberVisible((pm2) view, z);
    }

    public void setSheetGrabberVisible(pm2 view, boolean value) {
        view.getClass();
        view.setSheetGrabberVisible(value);
    }

    public /* bridge */ void setSheetInitialDetent(View view, int i) {
        setSheetInitialDetent((pm2) view, i);
    }

    public void setSheetInitialDetent(pm2 view, int value) {
        view.getClass();
        view.setSheetInitialDetentIndex(value);
    }

    public /* bridge */ void setSheetLargestUndimmedDetent(View view, int i) {
        setSheetLargestUndimmedDetent((pm2) view, i);
    }

    public void setSheetLargestUndimmedDetent(pm2 view, int value) {
        view.getClass();
        if (-1 > value || value >= 3) {
            w82.r("[RNScreens] sheetLargestUndimmedDetent on Android supports values between -1 and 2");
        } else {
            view.setSheetLargestUndimmedDetentIndex(value);
        }
    }

    public /* bridge */ void setSheetShouldOverflowTopInset(View view, boolean z) {
        setSheetShouldOverflowTopInset((pm2) view, z);
    }

    public void setSheetShouldOverflowTopInset(pm2 view, boolean sheetShouldOverflowTopInset) {
        if (view != null) {
            view.setSheetShouldOverflowTopInset(sheetShouldOverflowTopInset);
        }
    }

    public /* bridge */ void setStackAnimation(View view, String str) {
        setStackAnimation((pm2) view, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r2.equals("default") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r2.equals("flip") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        if (r2.equals("simple_push") != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackAnimation(defpackage.pm2 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L8d
            int r0 = r2.hashCode()
            switch(r0) {
                case -1418955385: goto L7a;
                case -1198710326: goto L6f;
                case -427095442: goto L64;
                case -349395819: goto L59;
                case 3135100: goto L4e;
                case 3145837: goto L45;
                case 3387192: goto L3a;
                case 182437661: goto L2f;
                case 1500346553: goto L24;
                case 1544803905: goto L1a;
                case 1601504978: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L83
        Le:
            java.lang.String r0 = "slide_from_bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.k
            goto L8f
        L1a:
            java.lang.String r0 = "default"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            goto L8d
        L24:
            java.lang.String r0 = "ios_from_right"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.o
            goto L8f
        L2f:
            java.lang.String r0 = "fade_from_bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.n
            goto L8f
        L3a:
            java.lang.String r0 = "none"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.i
            goto L8f
        L45:
            java.lang.String r0 = "flip"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            goto L8d
        L4e:
            java.lang.String r0 = "fade"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.j
            goto L8f
        L59:
            java.lang.String r0 = "slide_from_right"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.l
            goto L8f
        L64:
            java.lang.String r0 = "slide_from_left"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.m
            goto L8f
        L6f:
            java.lang.String r0 = "ios_from_left"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            mm2 r0 = defpackage.mm2.p
            goto L8f
        L7a:
            java.lang.String r0 = "simple_push"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            goto L8d
        L83:
            java.lang.String r0 = "Unknown animation type "
            java.lang.String r0 = r0.concat(r2)
            defpackage.w82.g(r0)
            return
        L8d:
            mm2 r0 = defpackage.mm2.h
        L8f:
            r1.setStackAnimation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackAnimation(pm2, java.lang.String):void");
    }

    public /* bridge */ void setStackPresentation(View view, String str) {
        setStackPresentation((pm2) view, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r2.equals("fullScreenModal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r0 = defpackage.nm2.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (r2.equals("containedTransparentModal") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        r0 = defpackage.nm2.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r2.equals("pageSheet") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r2.equals("containedModal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        if (r2.equals("modal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r2.equals("transparentModal") != false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackPresentation(defpackage.pm2 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L60
            int r0 = r2.hashCode()
            switch(r0) {
                case -76271493: goto L52;
                case 3452698: goto L47;
                case 104069805: goto L3c;
                case 438078970: goto L33;
                case 872434704: goto L2a;
                case 955284238: goto L21;
                case 1171936146: goto L18;
                case 1798290171: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L60
        Ld:
            java.lang.String r0 = "formSheet"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            nm2 r0 = defpackage.nm2.k
            goto L5c
        L18:
            java.lang.String r0 = "fullScreenModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L44
        L21:
            java.lang.String r0 = "containedTransparentModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L5a
        L2a:
            java.lang.String r0 = "pageSheet"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L44
        L33:
            java.lang.String r0 = "containedModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L44
        L3c:
            java.lang.String r0 = "modal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
        L44:
            nm2 r0 = defpackage.nm2.i
            goto L5c
        L47:
            java.lang.String r0 = "push"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            nm2 r0 = defpackage.nm2.h
            goto L5c
        L52:
            java.lang.String r0 = "transparentModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
        L5a:
            nm2 r0 = defpackage.nm2.j
        L5c:
            r1.setStackPresentation(r0)
            return
        L60:
            java.lang.String r0 = "Unknown presentation type "
            java.lang.String r0 = defpackage.st2.j(r0, r2)
            defpackage.w82.g(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackPresentation(pm2, java.lang.String):void");
    }

    public /* bridge */ void setStatusBarAnimation(View view, String str) {
        setStatusBarAnimation((pm2) view, str);
    }

    public void setStatusBarAnimation(pm2 view, String statusBarAnimation) {
        view.getClass();
        view.setStatusBarAnimated(Boolean.valueOf((statusBarAnimation == null || "none".equals(statusBarAnimation)) ? false : true));
    }

    public /* bridge */ void setStatusBarColor(View view, Integer num) {
        setStatusBarColor((pm2) view, num);
    }

    public void setStatusBarColor(pm2 view, Integer value) {
        view.getClass();
    }

    public /* bridge */ void setStatusBarHidden(View view, boolean z) {
        setStatusBarHidden((pm2) view, z);
    }

    public void setStatusBarHidden(pm2 view, boolean statusBarHidden) {
        view.getClass();
        view.setStatusBarHidden(Boolean.valueOf(statusBarHidden));
    }

    public /* bridge */ void setStatusBarStyle(View view, String str) {
        setStatusBarStyle((pm2) view, str);
    }

    public void setStatusBarStyle(pm2 view, String statusBarStyle) {
        view.getClass();
        view.setStatusBarStyle(statusBarStyle);
    }

    public /* bridge */ void setStatusBarTranslucent(View view, boolean z) {
        setStatusBarTranslucent((pm2) view, z);
    }

    public void setStatusBarTranslucent(pm2 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setSwipeDirection(View view, String str) {
        setSwipeDirection((pm2) view, str);
    }

    public void setSwipeDirection(pm2 view, String value) {
    }

    public /* bridge */ void setSynchronousShadowStateUpdatesEnabled(View view, boolean z) {
        setSynchronousShadowStateUpdatesEnabled((pm2) view, z);
    }

    public void setSynchronousShadowStateUpdatesEnabled(pm2 view, boolean value) {
    }

    public /* bridge */ void setTopScrollEdgeEffect(View view, String str) {
        setTopScrollEdgeEffect((pm2) view, str);
    }

    public void setTopScrollEdgeEffect(pm2 view, String value) {
    }

    public /* bridge */ void setTransitionDuration(View view, int i) {
        setTransitionDuration((pm2) view, i);
    }

    public void setTransitionDuration(pm2 view, int value) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(pm2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((ScreenViewManager) view, props, stateWrapper);
    }
}
