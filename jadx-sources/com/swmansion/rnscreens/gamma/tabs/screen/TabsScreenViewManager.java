package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.c03;
import defpackage.fd3;
import defpackage.ij;
import defpackage.n21;
import defpackage.n4;
import defpackage.pd3;
import defpackage.s03;
import defpackage.t92;
import defpackage.tj1;
import defpackage.u03;
import defpackage.v23;
import defpackage.w03;
import defpackage.w82;
import defpackage.x03;
import defpackage.y03;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010\u001bJ!\u0010%\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010\u001bJ!\u0010&\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b&\u0010\u001bJ!\u0010'\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010\u001bJ!\u0010(\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010\u001bJ!\u0010)\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b)\u0010\u001bJ!\u0010*\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010 J!\u0010+\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b+\u0010 J!\u0010,\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b,\u0010 J\u001f\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020-2\b\u00103\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b5\u00106R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R$\u0010.\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ls03;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ls03;", "Lfd3;", "getDelegate", "()Lfd3;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "", "addEventEmitters", "(Lv23;Ls03;)V", "onAfterUpdateTransaction", "(Ls03;)V", "value", "setScreenKey", "(Ls03;Ljava/lang/String;)V", "setBadgeValue", "setTitle", "Lcom/facebook/react/bridge/ReadableMap;", "setSpecialEffects", "(Ls03;Lcom/facebook/react/bridge/ReadableMap;)V", "", "setPreventNativeSelection", "(Ls03;Z)V", "setTabBarItemTestID", "setTabBarItemAccessibilityLabel", "setDrawableIconResourceName", "setSelectedDrawableIconResourceName", "setIconTinting", "setSelectedIconTinting", "setImageIconResource", "setSelectedImageIconResource", "setStandardAppearance", "Landroid/content/Context;", "context", "appearance", "Lc03;", "parseAndroidTabsAppearance", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Lc03;", "itemStateAppearance", "Ln21;", "parseItemStateAppearance", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Ln21;", "delegate", "Lfd3;", "Lv23;", "getContext", "()Lv23;", "setContext", "(Lv23;)V", "Companion", "y03", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = TabsScreenViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class TabsScreenViewManager extends ViewGroupManager<s03> implements pd3 {
    public static final y03 Companion = new y03();
    public static final String REACT_CLASS = "RNSTabsScreenAndroid";
    private v23 context;
    private final fd3 delegate;

    public TabsScreenViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 26);
    }

    private final c03 parseAndroidTabsAppearance(Context context, ReadableMap appearance) {
        return new c03(ij.L(appearance, context, "tabBarBackgroundColor"), ij.L(appearance, context, "tabBarItemRippleColor"), ij.N(appearance, "tabBarItemLabelVisibilityMode"), appearance.hasKey("normal") ? parseItemStateAppearance(context, appearance.getMap("normal")) : null, appearance.hasKey("selected") ? parseItemStateAppearance(context, appearance.getMap("selected")) : null, appearance.hasKey("focused") ? parseItemStateAppearance(context, appearance.getMap("focused")) : null, appearance.hasKey("disabled") ? parseItemStateAppearance(context, appearance.getMap("disabled")) : null, ij.M(appearance, "tabBarItemIconSize"), ij.L(appearance, context, "tabBarItemActiveIndicatorColor"), ij.K(appearance, "tabBarItemActiveIndicatorEnabled"), ij.M(appearance, "tabBarItemActiveIndicatorWidth"), ij.M(appearance, "tabBarItemActiveIndicatorHeight"), ij.N(appearance, "tabBarItemTitleFontFamily"), ij.M(appearance, "tabBarItemTitleSmallLabelFontSize"), ij.M(appearance, "tabBarItemTitleLargeLabelFontSize"), ij.N(appearance, "tabBarItemTitleFontWeight"), ij.N(appearance, "tabBarItemTitleFontStyle"), ij.L(appearance, context, "tabBarItemBadgeBackgroundColor"), ij.L(appearance, context, "tabBarItemBadgeTextColor"));
    }

    private final n21 parseItemStateAppearance(Context context, ReadableMap itemStateAppearance) {
        if (itemStateAppearance == null) {
            return null;
        }
        return new n21(ij.L(itemStateAppearance, context, "tabBarItemIconColor"), ij.L(itemStateAppearance, context, "tabBarItemTitleFontColor"));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, s03 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (v23) view);
        if (view.getId() == -1) {
            w82.r("[RNScreens] TabsScreen must have its tag set when registering event emitters");
            return;
        }
        v23 v23Var = view.h;
        int id = view.getId();
        v23Var.getClass();
        view.setEventEmitter$react_native_screens_release(new u03(v23Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public s03 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new s03(reactContext);
    }

    public final v23 getContext() {
        return this.context;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("topWillAppear", tj1.m0(new Pair("registrationName", "onWillAppear"))), new Pair("topDidAppear", tj1.m0(new Pair("registrationName", "onDidAppear"))), new Pair("topWillDisappear", tj1.m0(new Pair("registrationName", "onWillDisappear"))), new Pair("topDidDisappear", tj1.m0(new Pair("registrationName", "onDidDisappear"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(s03 view) {
        view.getClass();
        super.onAfterUpdateTransaction((TabsScreenViewManager) view);
        view.r.c();
        view.s.c();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setBadgeValue(View view, String str) {
        setBadgeValue((s03) view, str);
    }

    public void setBadgeValue(s03 view, String value) {
        view.getClass();
        view.setBadgeValue(value);
    }

    public final void setContext(v23 v23Var) {
        this.context = v23Var;
    }

    public /* bridge */ void setDrawableIconResourceName(View view, String str) {
        setDrawableIconResourceName((s03) view, str);
    }

    public void setDrawableIconResourceName(s03 view, String value) {
        view.getClass();
        view.getIcon$react_native_screens_release().c.c(w03.k[0], value);
    }

    public /* bridge */ void setIconTinting(View view, String str) {
        setIconTinting((s03) view, str);
    }

    public void setIconTinting(s03 view, String value) {
        view.getClass();
        w03 icon$react_native_screens_release = view.getIcon$react_native_screens_release();
        x03.h.getClass();
        icon$react_native_screens_release.d.c(w03.k[1], a21.h(value, "tinted") ? x03.j : a21.h(value, "original") ? x03.k : x03.i);
    }

    public /* bridge */ void setImageIconResource(View view, ReadableMap readableMap) {
        setImageIconResource((s03) view, readableMap);
    }

    public void setImageIconResource(s03 view, ReadableMap value) {
        view.getClass();
        view.getIcon$react_native_screens_release().e.c(w03.k[2], value != null ? value.getString("uri") : null);
    }

    public /* bridge */ void setPreventNativeSelection(View view, boolean z) {
        setPreventNativeSelection((s03) view, z);
    }

    public void setPreventNativeSelection(s03 view, boolean value) {
        view.getClass();
        view.setPreventNativeSelection(value);
    }

    public /* bridge */ void setScreenKey(View view, String str) {
        setScreenKey((s03) view, str);
    }

    public void setScreenKey(s03 view, String value) {
        view.getClass();
        view.setScreenKey(value);
    }

    public /* bridge */ void setSelectedDrawableIconResourceName(View view, String str) {
        setSelectedDrawableIconResourceName((s03) view, str);
    }

    public void setSelectedDrawableIconResourceName(s03 view, String value) {
        view.getClass();
        view.getSelectedIcon$react_native_screens_release().c.c(w03.k[0], value);
    }

    public /* bridge */ void setSelectedIconTinting(View view, String str) {
        setSelectedIconTinting((s03) view, str);
    }

    public void setSelectedIconTinting(s03 view, String value) {
        view.getClass();
        w03 selectedIcon$react_native_screens_release = view.getSelectedIcon$react_native_screens_release();
        x03.h.getClass();
        selectedIcon$react_native_screens_release.d.c(w03.k[1], a21.h(value, "tinted") ? x03.j : a21.h(value, "original") ? x03.k : x03.i);
    }

    public /* bridge */ void setSelectedImageIconResource(View view, ReadableMap readableMap) {
        setSelectedImageIconResource((s03) view, readableMap);
    }

    public void setSelectedImageIconResource(s03 view, ReadableMap value) {
        view.getClass();
        view.getSelectedIcon$react_native_screens_release().e.c(w03.k[2], value != null ? value.getString("uri") : null);
    }

    public /* bridge */ void setSpecialEffects(View view, ReadableMap readableMap) {
        setSpecialEffects((s03) view, readableMap);
    }

    public void setSpecialEffects(s03 view, ReadableMap value) {
        boolean z;
        ReadableMap map;
        view.getClass();
        boolean z2 = true;
        if (!(value != null ? value.hasKey("repeatedTabSelection") : false) || (map = value.getMap("repeatedTabSelection")) == null) {
            z = true;
        } else {
            z = map.hasKey("scrollToTop") ? map.getBoolean("scrollToTop") : true;
            if (map.hasKey("popToRoot")) {
                z2 = map.getBoolean("popToRoot");
            }
        }
        view.setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(z2);
        view.setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(z);
    }

    public /* bridge */ void setStandardAppearance(View view, ReadableMap readableMap) {
        setStandardAppearance((s03) view, readableMap);
    }

    public void setStandardAppearance(s03 view, ReadableMap value) {
        view.getClass();
        if (value == null) {
            view.setAppearance$react_native_screens_release(null);
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setAppearance$react_native_screens_release(parseAndroidTabsAppearance(context, value));
    }

    public /* bridge */ void setTabBarItemAccessibilityLabel(View view, String str) {
        setTabBarItemAccessibilityLabel((s03) view, str);
    }

    public void setTabBarItemAccessibilityLabel(s03 view, String value) {
        view.getClass();
        view.setTabBarItemAccessibilityLabel(value);
    }

    public /* bridge */ void setTabBarItemTestID(View view, String str) {
        setTabBarItemTestID((s03) view, str);
    }

    public void setTabBarItemTestID(s03 view, String value) {
        view.getClass();
        view.setTabBarItemTestID(value);
    }

    public /* bridge */ void setTitle(View view, String str) {
        setTitle((s03) view, str);
    }

    public void setTitle(s03 view, String value) {
        view.getClass();
        view.setTabTitle(value);
    }
}
