package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.ay1;
import defpackage.b52;
import defpackage.c52;
import defpackage.d52;
import defpackage.fd3;
import defpackage.ls1;
import defpackage.n4;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.t92;
import defpackage.tj1;
import defpackage.v23;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001e0\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerRootViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lc52;", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lc52;", "view", "", "onDropViewInstance", "(Lc52;)V", "", "value", "setModuleId", "(Lc52;I)V", "pointerEventsStr", "setPointerEvents", "(Lc52;Ljava/lang/String;)V", "", AppStateModule.APP_STATE_ACTIVE, "setUnstable_forceActive", "(Lc52;Z)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "mDelegate", "Lfd3;", "Companion", "d52", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = RNGestureHandlerRootViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class RNGestureHandlerRootViewManager extends ViewGroupManager<c52> implements pd3 {
    public static final d52 Companion = new d52();
    public static final String REACT_CLASS = "RNGestureHandlerRootView";
    private final fd3 mDelegate;

    public RNGestureHandlerRootViewManager() {
        super(null, 1, null);
        this.mDelegate = new n4(this, 8);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public c52 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        c52 c52Var = new c52(reactContext);
        c52Var.D = -1;
        return c52Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("onGestureHandlerEvent", tj1.o0(new Pair("registrationName", "onGestureHandlerEvent"))), new Pair("onGestureHandlerStateChange", tj1.o0(new Pair("registrationName", "onGestureHandlerStateChange"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(c52 view) {
        view.getClass();
        b52 b52Var = view.G;
        if (b52Var != null) {
            b52Var.b();
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setModuleId(View view, int i) {
        setModuleId((c52) view, i);
    }

    public void setModuleId(c52 view, int value) {
        view.getClass();
        view.setModuleId(value);
    }

    public /* bridge */ void setPointerEvents(View view, String str) {
        setPointerEvents((c52) view, str);
    }

    @qa2(name = "pointerEvents")
    public void setPointerEvents(c52 view, String pointerEventsStr) {
        view.getClass();
        ay1.h.getClass();
        view.setPointerEvents(ls1.J(pointerEventsStr));
    }

    public /* bridge */ void setUnstable_forceActive(View view, boolean z) {
        setUnstable_forceActive((c52) view, z);
    }

    @qa2(name = "unstable_forceActive")
    public void setUnstable_forceActive(c52 view, boolean active) {
        view.getClass();
        view.setUnstableForceActive(active);
    }
}
