package com.swmansion.rnscreens.safearea;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.bl2;
import defpackage.el2;
import defpackage.fd3;
import defpackage.hl2;
import defpackage.l01;
import defpackage.lb0;
import defpackage.lc3;
import defpackage.mx2;
import defpackage.n4;
import defpackage.pd3;
import defpackage.t92;
import defpackage.tc3;
import defpackage.ub2;
import defpackage.v23;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lbl2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lbl2;", "Lfd3;", "getDelegate", "()Lfd3;", "view", "Lcom/facebook/react/bridge/ReadableMap;", "value", "", "setEdges", "(Lbl2;Lcom/facebook/react/bridge/ReadableMap;)V", "setInsetType", "(Lbl2;Ljava/lang/String;)V", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lbl2;Lub2;Lmx2;)Ljava/lang/Object;", "delegate", "Lfd3;", "Companion", "hl2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = SafeAreaViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class SafeAreaViewManager extends ViewGroupManager<bl2> implements pd3 {
    public static final hl2 Companion = new hl2();
    public static final String REACT_CLASS = "RNSSafeAreaView";
    private final fd3 delegate;

    public SafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 11);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public bl2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        bl2 bl2Var = new bl2(reactContext);
        bl2Var.D = new WeakReference(null);
        lb0 lb0Var = lb0.e;
        bl2Var.E = lb0Var;
        bl2Var.F = lb0Var;
        bl2Var.J = l01.h;
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(bl2Var, bl2Var);
        return bl2Var;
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

    public /* bridge */ void setEdges(View view, ReadableMap readableMap) {
        setEdges((bl2) view, readableMap);
    }

    public void setEdges(bl2 view, ReadableMap value) {
        view.getClass();
        el2 el2Var = value != null ? new el2(value.getBoolean("left"), value.getBoolean("top"), value.getBoolean("right"), value.getBoolean("bottom")) : null;
        if (el2Var != null) {
            view.setEdges(el2Var);
        }
    }

    public /* bridge */ void setInsetType(View view, String str) {
        setInsetType((bl2) view, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        if (r3.equals("all") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setInsetType(defpackage.bl2 r2, java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()
            r0 = -887328209(0xffffffffcb1c722f, float:-1.0252847E7)
            if (r1 == r0) goto L2c
            r0 = 96673(0x179a1, float:1.35468E-40)
            if (r1 == r0) goto L23
            r0 = 502623545(0x1df56d39, float:6.4963894E-21)
            if (r1 != r0) goto L37
            java.lang.String r1 = "interface"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L37
            l01 r1 = defpackage.l01.j
            goto L43
        L23:
            java.lang.String r1 = "all"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L37
            goto L41
        L2c:
            java.lang.String r1 = "system"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L37
            l01 r1 = defpackage.l01.i
            goto L43
        L37:
            java.lang.String r1 = "Unknown inset type "
            java.lang.String r1 = r1.concat(r3)
            defpackage.w82.g(r1)
            return
        L41:
            l01 r1 = defpackage.l01.h
        L43:
            r2.setInsetType(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.safearea.SafeAreaViewManager.setInsetType(bl2, java.lang.String):void");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(bl2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((SafeAreaViewManager) view, props, stateWrapper);
    }
}
