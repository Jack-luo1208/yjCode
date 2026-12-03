package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.en2;
import defpackage.fd3;
import defpackage.n4;
import defpackage.pd3;
import defpackage.pm2;
import defpackage.t92;
import defpackage.tm2;
import defpackage.um2;
import defpackage.v23;
import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/swmansion/rnscreens/ScreenContainerViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ltm2;", "", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ltm2;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Ltm2;Landroid/view/View;I)V", "removeViewAt", "(Ltm2;I)V", "removeAllViews", "(Ltm2;)V", "getChildCount", "(Ltm2;)I", "getChildAt", "(Ltm2;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "delegate", "Lfd3;", "Companion", "um2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ScreenContainerViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ScreenContainerViewManager extends ViewGroupManager<tm2> implements pd3 {
    public static final um2 Companion = new um2();
    public static final String REACT_CLASS = "RNSScreenContainer";
    private final fd3 delegate;

    public ScreenContainerViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 12);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(tm2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof pm2)) {
            ya.i("Attempt attach child that is not of type RNScreens");
            return;
        }
        pm2 pm2Var = (pm2) child;
        en2 a = parent.a(pm2Var);
        pm2Var.setFragmentWrapper(a);
        parent.h.add(index, a);
        pm2Var.setContainer(parent);
        parent.e();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public tm2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new tm2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(tm2 parent, int index) {
        parent.getClass();
        return ((ScreenFragment) ((en2) parent.h.get(index))).a0();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(tm2 parent) {
        parent.getClass();
        return parent.getScreenCount();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(tm2 parent) {
        parent.getClass();
        parent.h();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(tm2 parent, int index) {
        parent.getClass();
        parent.i(index);
    }
}
