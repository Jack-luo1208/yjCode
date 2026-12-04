package com.facebook.react.views.modal;

import android.content.DialogInterface;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;
import defpackage.a21;
import defpackage.dd;
import defpackage.fd3;
import defpackage.mx2;
import defpackage.n4;
import defpackage.n92;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.s92;
import defpackage.t92;
import defpackage.ub2;
import defpackage.uj1;
import defpackage.v23;
import defpackage.z90;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0019\u0010\u0015J!\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u001a\u0010\u0012J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b!\u0010\u0015J!\u0010\"\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0012J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b)\u0010\u000fJ)\u0010.\u001a\u0004\u0018\u00010&2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0014¢\u0006\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ls92;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ls92;", "view", "", "onDropViewInstance", "(Ls92;)V", "value", "setAnimationType", "(Ls92;Ljava/lang/String;)V", "", "setTransparent", "(Ls92;Z)V", "setStatusBarTranslucent", "setNavigationBarTranslucent", "setHardwareAccelerated", "setVisible", "setPresentationStyle", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Ls92;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Ls92;I)V", "setAllowSwipeDismissal", "setTestId", "addEventEmitters", "(Lv23;Ls92;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "Lub2;", "props", "Lmx2;", "stateWrapper", "updateState", "(Ls92;Lub2;Lmx2;)Ljava/lang/Object;", "Lfd3;", "getDelegate", "()Lfd3;", "delegate", "Lfd3;", "Companion", "n92", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactModalHostManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactModalHostManager extends ViewGroupManager<s92> implements pd3 {
    public static final n92 Companion = new n92();
    public static final String REACT_CLASS = "RCTModalHostView";
    private final fd3 delegate;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactModalHostManager() {
        super(null, 1, 0 == true ? 1 : 0);
        this.delegate = new n4(this, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, v23 v23Var, s92 s92Var, DialogInterface dialogInterface) {
        eventDispatcher.a(new z90(a21.C(v23Var), s92Var.getId(), 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, v23 v23Var, s92 s92Var, DialogInterface dialogInterface) {
        eventDispatcher.a(new z90(a21.C(v23Var), s92Var.getId(), 22));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final v23 reactContext, final s92 view) {
        reactContext.getClass();
        view.getClass();
        final EventDispatcher x = a21.x(reactContext);
        view.setOnRequestCloseListener(new dd(x, reactContext, view, 2));
        view.setOnShowListener(new DialogInterface.OnShowListener() { // from class: m92
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ReactModalHostManager.addEventEmitters$lambda$1(EventDispatcher.this, reactContext, view, dialogInterface);
            }
        });
        view.setEventDispatcher(x);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public s92 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new s92(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", uj1.k0(new Pair("registrationName", "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", uj1.k0(new Pair("registrationName", "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", uj1.k0(new Pair("registrationName", "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", uj1.k0(new Pair("registrationName", "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(s92 view) {
        view.getClass();
        super.onAfterUpdateTransaction((ReactModalHostManager) view);
        view.c();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(s92 view) {
        view.getClass();
        super.onDropViewInstance((ReactModalHostManager) view);
        view.b();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setAllowSwipeDismissal(View view, boolean z) {
        setAllowSwipeDismissal((s92) view, z);
    }

    @qa2(name = "allowSwipeDismissal")
    public void setAllowSwipeDismissal(s92 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setAnimationType(View view, String str) {
        setAnimationType((s92) view, str);
    }

    @qa2(name = "animationType")
    public void setAnimationType(s92 view, String value) {
        view.getClass();
        if (value != null) {
            view.setAnimationType(value);
        }
    }

    public /* bridge */ void setHardwareAccelerated(View view, boolean z) {
        setHardwareAccelerated((s92) view, z);
    }

    @qa2(name = "hardwareAccelerated")
    public void setHardwareAccelerated(s92 view, boolean value) {
        view.getClass();
        view.setHardwareAccelerated(value);
    }

    public /* bridge */ void setIdentifier(View view, int i) {
        setIdentifier((s92) view, i);
    }

    @qa2(name = "identifier")
    public void setIdentifier(s92 view, int value) {
        view.getClass();
    }

    public /* bridge */ void setNavigationBarTranslucent(View view, boolean z) {
        setNavigationBarTranslucent((s92) view, z);
    }

    @qa2(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(s92 view, boolean value) {
        view.getClass();
        view.setNavigationBarTranslucent(value);
    }

    public /* bridge */ void setPresentationStyle(View view, String str) {
        setPresentationStyle((s92) view, str);
    }

    @qa2(name = "presentationStyle")
    public void setPresentationStyle(s92 view, String value) {
        view.getClass();
    }

    public /* bridge */ void setStatusBarTranslucent(View view, boolean z) {
        setStatusBarTranslucent((s92) view, z);
    }

    @qa2(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(s92 view, boolean value) {
        view.getClass();
        view.setStatusBarTranslucent(value);
    }

    public /* bridge */ void setSupportedOrientations(View view, ReadableArray readableArray) {
        setSupportedOrientations((s92) view, readableArray);
    }

    @qa2(name = "supportedOrientations")
    public void setSupportedOrientations(s92 view, ReadableArray value) {
        view.getClass();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTestId(s92 view, String value) {
        view.getClass();
        super.setTestId((ReactModalHostManager) view, value);
        view.setDialogRootViewGroupTestId(value);
    }

    public /* bridge */ void setTransparent(View view, boolean z) {
        setTransparent((s92) view, z);
    }

    @qa2(name = "transparent")
    public void setTransparent(s92 view, boolean value) {
        view.getClass();
        view.setTransparent(value);
    }

    public /* bridge */ void setVisible(View view, boolean z) {
        setVisible((s92) view, z);
    }

    @qa2(name = "visible")
    public void setVisible(s92 view, boolean value) {
        view.getClass();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(s92 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
