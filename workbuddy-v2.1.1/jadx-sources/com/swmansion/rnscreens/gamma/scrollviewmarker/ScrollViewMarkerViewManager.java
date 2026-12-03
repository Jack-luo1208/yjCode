package com.swmansion.rnscreens.gamma.scrollviewmarker;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.fd3;
import defpackage.ho2;
import defpackage.io2;
import defpackage.n4;
import defpackage.pd3;
import defpackage.t92;
import defpackage.v23;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u0017\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/swmansion/rnscreens/gamma/scrollviewmarker/ScrollViewMarkerViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lho2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lfd3;", "getDelegate", "()Lfd3;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lho2;", "view", "", "onDropViewInstance", "(Lho2;)V", "value", "setLeftScrollEdgeEffect", "(Lho2;Ljava/lang/String;)V", "setTopScrollEdgeEffect", "setRightScrollEdgeEffect", "setBottomScrollEdgeEffect", "delegate", "Lfd3;", "Companion", "io2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ScrollViewMarkerViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ScrollViewMarkerViewManager extends ViewGroupManager<ho2> implements pd3 {
    public static final io2 Companion = new io2();
    public static final String REACT_CLASS = "RNSScrollViewMarker";
    private final fd3 delegate;

    public ScrollViewMarkerViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 19);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ho2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new ho2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ho2 view) {
        view.getClass();
        super.onDropViewInstance((ScrollViewMarkerViewManager) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setBottomScrollEdgeEffect(View view, String str) {
        setBottomScrollEdgeEffect((ho2) view, str);
    }

    public void setBottomScrollEdgeEffect(ho2 view, String value) {
    }

    public /* bridge */ void setLeftScrollEdgeEffect(View view, String str) {
        setLeftScrollEdgeEffect((ho2) view, str);
    }

    public void setLeftScrollEdgeEffect(ho2 view, String value) {
    }

    public /* bridge */ void setRightScrollEdgeEffect(View view, String str) {
        setRightScrollEdgeEffect((ho2) view, str);
    }

    public void setRightScrollEdgeEffect(ho2 view, String value) {
    }

    public /* bridge */ void setTopScrollEdgeEffect(View view, String str) {
        setTopScrollEdgeEffect((ho2) view, str);
    }

    public void setTopScrollEdgeEffect(ho2 view, String value) {
    }
}
