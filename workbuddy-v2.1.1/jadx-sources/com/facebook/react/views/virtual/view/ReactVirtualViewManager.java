package com.facebook.react.views.virtual.view;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactClippingViewManager;
import defpackage.a21;
import defpackage.dd2;
import defpackage.df3;
import defpackage.ed2;
import defpackage.ef3;
import defpackage.fd3;
import defpackage.hf3;
import defpackage.kv;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.t92;
import defpackage.v23;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001d\u0010\u001eR0\u0010!\u001a\u001e\u0012\f\u0012\n  *\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n  *\u0004\u0018\u00010\u00000\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/facebook/react/views/virtual/view/ReactVirtualViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Ldd2;", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ldd2;", "view", "", "value", "", "setInitialHidden", "(Ldd2;Z)V", "", "setRenderState", "(Ldd2;I)V", "nativeId", "setNativeId", "(Ldd2;Ljava/lang/String;)V", "addEventEmitters", "(Lv23;Ldd2;)V", "prepareToRecycleView", "(Lv23;Ldd2;)Ldd2;", "Ldf3;", "kotlin.jvm.PlatformType", "_delegate", "Ldf3;", "Companion", "ed2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactVirtualViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactVirtualViewManager extends ReactClippingViewManager<dd2> implements pd3 {
    public static final ed2 Companion = new ed2();
    public static final String REACT_CLASS = "VirtualView";
    private final df3 _delegate = new df3(this);

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, dd2 view) {
        reactContext.getClass();
        view.getClass();
        EventDispatcher x = a21.x(reactContext);
        int id = view.getId();
        int C = a21.C(reactContext);
        kv kvVar = new kv();
        kvVar.a = id;
        kvVar.b = C;
        kvVar.c = x;
        view.setModeChangeEmitter$ReactAndroid(kvVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public dd2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new dd2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public dd2 prepareToRecycleView(v23 reactContext, dd2 view) {
        reactContext.getClass();
        view.getClass();
        view.j();
        return (dd2) super.prepareToRecycleView(reactContext, (v23) view);
    }

    public /* bridge */ void setInitialHidden(View view, boolean z) {
        setInitialHidden((dd2) view, z);
    }

    @qa2(name = "initialHidden")
    public void setInitialHidden(dd2 view, boolean value) {
        view.getClass();
        if (view.getMode$ReactAndroid() == null) {
            view.setMode$ReactAndroid(value ? ef3.Hidden : ef3.Visible);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(dd2 view, String nativeId) {
        view.getClass();
        super.setNativeId((ReactVirtualViewManager) view, nativeId);
    }

    public /* bridge */ void setRemoveClippedSubviews(View view, boolean z) {
        setRemoveClippedSubviews((ReactVirtualViewManager) view, z);
    }

    public /* bridge */ void setRenderState(View view, int i) {
        setRenderState((dd2) view, i);
    }

    @qa2(name = "renderState")
    public void setRenderState(dd2 view, int value) {
        view.getClass();
        view.setRenderState$ReactAndroid(value != 1 ? value != 2 ? hf3.h : hf3.j : hf3.i);
    }
}
