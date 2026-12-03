package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.fd3;
import defpackage.mx2;
import defpackage.n4;
import defpackage.pd3;
import defpackage.rn2;
import defpackage.sn2;
import defpackage.st2;
import defpackage.t92;
import defpackage.tn2;
import defpackage.ub2;
import defpackage.v23;
import defpackage.w82;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0014¢\u0006\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lsn2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "context", "createViewInstance", "(Lv23;)Lsn2;", "view", "type", "", "setType", "(Lsn2;Ljava/lang/String;)V", "", "hidesSharedBackground", "setHidesSharedBackground", "(Lsn2;Z)V", "visibilityPriority", "setVisibilityPriority", "value", "setSynchronousShadowStateUpdatesEnabled", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lsn2;Lub2;Lmx2;)Ljava/lang/Object;", "Lfd3;", "getDelegate", "()Lfd3;", "delegate", "Lfd3;", "Companion", "tn2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ScreenStackHeaderSubviewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ScreenStackHeaderSubviewManager extends ViewGroupManager<sn2> implements pd3 {
    public static final tn2 Companion = new tn2();
    public static final String REACT_CLASS = "RNSScreenStackHeaderSubview";
    private final fd3 delegate;

    public ScreenStackHeaderSubviewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 17);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public sn2 createViewInstance(v23 context) {
        context.getClass();
        sn2 sn2Var = new sn2(context);
        sn2Var.p = rn2.h;
        return sn2Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setHidesSharedBackground(View view, boolean z) {
        setHidesSharedBackground((sn2) view, z);
    }

    public void setHidesSharedBackground(sn2 view, boolean hidesSharedBackground) {
        view.getClass();
        Log.w("[RNScreens]", "hidesSharedBackground prop is not available on Android");
    }

    public /* bridge */ void setSynchronousShadowStateUpdatesEnabled(View view, boolean z) {
        setSynchronousShadowStateUpdatesEnabled((sn2) view, z);
    }

    public void setSynchronousShadowStateUpdatesEnabled(sn2 view, boolean value) {
    }

    public /* bridge */ void setType(View view, String str) {
        setType((sn2) view, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public void setType(sn2 view, String type) {
        rn2 rn2Var;
        view.getClass();
        if (type != null) {
            switch (type.hashCode()) {
                case -1364013995:
                    if (type.equals("center")) {
                        rn2Var = rn2.i;
                        view.setType(rn2Var);
                        return;
                    }
                    break;
                case 3015911:
                    if (type.equals("back")) {
                        rn2Var = rn2.k;
                        view.setType(rn2Var);
                        return;
                    }
                    break;
                case 3317767:
                    if (type.equals("left")) {
                        rn2Var = rn2.h;
                        view.setType(rn2Var);
                        return;
                    }
                    break;
                case 108511772:
                    if (type.equals("right")) {
                        rn2Var = rn2.j;
                        view.setType(rn2Var);
                        return;
                    }
                    break;
                case 1778179403:
                    if (type.equals("searchBar")) {
                        rn2Var = rn2.l;
                        view.setType(rn2Var);
                        return;
                    }
                    break;
            }
        }
        w82.g(st2.j("Unknown type ", type));
    }

    public /* bridge */ void setVisibilityPriority(View view, String str) {
        setVisibilityPriority((sn2) view, str);
    }

    public void setVisibilityPriority(sn2 view, String visibilityPriority) {
        view.getClass();
        Log.w("[RNScreens]", "visibilityPriority prop is not available on Android");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(sn2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((ScreenStackHeaderSubviewManager) view, props, stateWrapper);
    }
}
