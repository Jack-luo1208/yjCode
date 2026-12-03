package com.swmansion.rnscreens.gamma.stack.header.subview;

import android.view.View;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.fd3;
import defpackage.fv2;
import defpackage.gv2;
import defpackage.iv2;
import defpackage.jv2;
import defpackage.mx2;
import defpackage.n4;
import defpackage.pd3;
import defpackage.st2;
import defpackage.t92;
import defpackage.ub2;
import defpackage.v23;
import defpackage.w82;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lfv2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lfv2;", "Lfd3;", "getDelegate", "()Lfd3;", "view", "value", "", "setType", "(Lfv2;Ljava/lang/String;)V", "setCollapseMode", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lfv2;Lub2;Lmx2;)Ljava/lang/Object;", "delegate", "Lfd3;", "Companion", "jv2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = StackHeaderSubviewViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public class StackHeaderSubviewViewManager extends ViewGroupManager<fv2> implements pd3 {
    public static final jv2 Companion = new jv2();
    public static final String REACT_CLASS = "RNSStackHeaderSubviewAndroid";
    private final fd3 delegate;

    public StackHeaderSubviewViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 22);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fv2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new fv2(reactContext);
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

    public /* bridge */ void setCollapseMode(View view, String str) {
        setCollapseMode((fv2) view, str);
    }

    public void setCollapseMode(fv2 view, String value) {
        gv2 gv2Var;
        view.getClass();
        if (a21.h(value, "off")) {
            gv2Var = gv2.h;
        } else {
            if (!a21.h(value, "parallax")) {
                w82.g(st2.j("[RNScreens] Invalid StackHeaderSubview collapseMode: ", value));
                return;
            }
            gv2Var = gv2.i;
        }
        view.setCollapseMode$react_native_screens_release(gv2Var);
    }

    public /* bridge */ void setType(View view, String str) {
        setType((fv2) view, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public void setType(fv2 view, String value) {
        iv2 iv2Var;
        view.getClass();
        if (value != null) {
            switch (value.hashCode()) {
                case -1364013995:
                    if (value.equals("center")) {
                        iv2Var = iv2.j;
                        view.setType$react_native_screens_release(iv2Var);
                        return;
                    }
                    break;
                case -1332194002:
                    if (value.equals(AppStateModule.APP_STATE_BACKGROUND)) {
                        iv2Var = iv2.h;
                        view.setType$react_native_screens_release(iv2Var);
                        return;
                    }
                    break;
                case 50359046:
                    if (value.equals("leading")) {
                        iv2Var = iv2.i;
                        view.setType$react_native_screens_release(iv2Var);
                        return;
                    }
                    break;
                case 1276059676:
                    if (value.equals("trailing")) {
                        iv2Var = iv2.k;
                        view.setType$react_native_screens_release(iv2Var);
                        return;
                    }
                    break;
            }
        }
        w82.g(st2.j("[RNScreens] Invalid StackHeaderSubview type: ", value));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(fv2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((StackHeaderSubviewViewManager) view, props, stateWrapper);
    }
}
