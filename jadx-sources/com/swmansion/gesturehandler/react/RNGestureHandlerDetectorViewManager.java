package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.ay1;
import defpackage.fd3;
import defpackage.ls1;
import defpackage.n4;
import defpackage.pd3;
import defpackage.r42;
import defpackage.s42;
import defpackage.t92;
import defpackage.v23;
import defpackage.zc0;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerDetectorViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lr42;", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lr42;", "view", "Lcom/facebook/react/bridge/ReadableArray;", "value", "", "setHandlerTags", "(Lr42;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setModuleId", "(Lr42;I)V", "setVirtualChildren", "onDropViewInstance", "(Lr42;)V", "pointerEventsStr", "setPointerEvents", "(Lr42;Ljava/lang/String;)V", "mDelegate", "Lfd3;", "Companion", "s42", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = RNGestureHandlerDetectorViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class RNGestureHandlerDetectorViewManager extends ViewGroupManager<r42> implements pd3 {
    public static final s42 Companion = new s42();
    public static final String REACT_CLASS = "RNGestureHandlerDetector";
    private final fd3 mDelegate;

    public RNGestureHandlerDetectorViewManager() {
        super(null, 1, null);
        this.mDelegate = new n4(this, 7);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public r42 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        r42 r42Var = new r42(reactContext);
        zc0 zc0Var = zc0.h;
        r42Var.D = zc0Var;
        r42Var.E = zc0Var;
        r42Var.F = new LinkedHashSet();
        r42Var.G = new LinkedHashSet();
        r42Var.H = new LinkedHashSet();
        r42Var.I = new LinkedHashMap();
        r42Var.J = -1;
        r42Var.K = -1L;
        r42Var.L = -1L;
        return r42Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(r42 view) {
        view.getClass();
        view.t();
        super.onDropViewInstance((RNGestureHandlerDetectorViewManager) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setHandlerTags(View view, ReadableArray readableArray) {
        setHandlerTags((r42) view, readableArray);
    }

    public void setHandlerTags(r42 view, ReadableArray value) {
        view.getClass();
        view.setHandlerTags(value);
    }

    public /* bridge */ void setModuleId(View view, int i) {
        setModuleId((r42) view, i);
    }

    public void setModuleId(r42 view, int value) {
        view.getClass();
        view.setModuleId(value);
    }

    public /* bridge */ void setPointerEvents(View view, String str) {
        setPointerEvents((r42) view, str);
    }

    public void setPointerEvents(r42 view, String pointerEventsStr) {
        view.getClass();
        ay1.h.getClass();
        view.setPointerEvents(ls1.J(pointerEventsStr));
    }

    public /* bridge */ void setVirtualChildren(View view, ReadableArray readableArray) {
        setVirtualChildren((r42) view, readableArray);
    }

    public void setVirtualChildren(r42 view, ReadableArray value) {
        view.getClass();
        view.setVirtualChildren(value);
    }
}
