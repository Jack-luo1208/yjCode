package com.swmansion.rnscreens.gamma.modals.formsheet;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.fd3;
import defpackage.n4;
import defpackage.pd3;
import defpackage.t92;
import defpackage.tn0;
import defpackage.un0;
import defpackage.v23;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetContentWrapperViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ltn0;", "", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ltn0;", "delegate", "Lfd3;", "Companion", "un0", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = FormSheetContentWrapperViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class FormSheetContentWrapperViewManager extends ViewGroupManager<tn0> implements pd3 {
    public static final un0 Companion = new un0();
    public static final String REACT_CLASS = "RNSFormSheetContentWrapper";
    private final fd3 delegate;

    public FormSheetContentWrapperViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 9);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public tn0 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        tn0 tn0Var = new tn0(reactContext);
        tn0Var.E = -1;
        return tn0Var;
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
}
