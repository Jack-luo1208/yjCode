package com.th3rdwave.safeareacontext;

import com.facebook.react.views.view.ReactViewManager;
import defpackage.a21;
import defpackage.ad2;
import defpackage.al2;
import defpackage.gl2;
import defpackage.il2;
import defpackage.jl2;
import defpackage.mx2;
import defpackage.qa2;
import defpackage.qx;
import defpackage.t92;
import defpackage.ub2;
import defpackage.v23;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0016J-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0012\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "context", "Lal2;", "createViewInstance", "(Lv23;)Lal2;", "Ljl2;", "createShadowNodeInstance", "()Ljl2;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "view", "mode", "", "setMode", "(Lal2;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "propList", "setEdges", "(Lal2;Lcom/facebook/react/bridge/ReadableMap;)V", "cornerAdaptation", "setCornerAdaptation", "Lad2;", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lad2;Lub2;Lmx2;)Ljava/lang/Object;", "Companion", "gl2", "react-native-safe-area-context_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = SafeAreaViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class SafeAreaViewManager extends ReactViewManager {
    public static final gl2 Companion = new gl2();
    public static final String REACT_CLASS = "RNCSafeAreaView";

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public jl2 createShadowNodeInstance() {
        return new jl2();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public al2 createViewInstance(v23 context) {
        context.getClass();
        return new al2(context);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<jl2> getShadowNodeClass() {
        return jl2.class;
    }

    @qa2(name = "cornerAdaptation")
    public final void setCornerAdaptation(al2 view, String cornerAdaptation) {
        view.getClass();
        view.setCornerAdaptation(a21.h(cornerAdaptation, "vertical") ? qx.i : a21.h(cornerAdaptation, "horizontal") ? qx.j : qx.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        if (r1 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r2 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r4 == null) goto L8;
     */
    @defpackage.qa2(name = "edges")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setEdges(defpackage.al2 r5, com.facebook.react.bridge.ReadableMap r6) {
        /*
            r4 = this;
            r5.getClass()
            if (r6 == 0) goto L70
            java.lang.String r4 = "top"
            java.lang.String r4 = r6.getString(r4)
            cl2 r0 = defpackage.cl2.h
            if (r4 == 0) goto L1e
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toUpperCase(r1)
            r4.getClass()
            cl2 r4 = defpackage.cl2.valueOf(r4)
            if (r4 != 0) goto L1f
        L1e:
            r4 = r0
        L1f:
            java.lang.String r1 = "right"
            java.lang.String r1 = r6.getString(r1)
            if (r1 == 0) goto L36
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r2)
            r1.getClass()
            cl2 r1 = defpackage.cl2.valueOf(r1)
            if (r1 != 0) goto L37
        L36:
            r1 = r0
        L37:
            java.lang.String r2 = "bottom"
            java.lang.String r2 = r6.getString(r2)
            if (r2 == 0) goto L4e
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r3)
            r2.getClass()
            cl2 r2 = defpackage.cl2.valueOf(r2)
            if (r2 != 0) goto L4f
        L4e:
            r2 = r0
        L4f:
            java.lang.String r3 = "left"
            java.lang.String r6 = r6.getString(r3)
            if (r6 == 0) goto L68
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toUpperCase(r3)
            r6.getClass()
            cl2 r6 = defpackage.cl2.valueOf(r6)
            if (r6 != 0) goto L67
            goto L68
        L67:
            r0 = r6
        L68:
            dl2 r6 = new dl2
            r6.<init>(r4, r1, r2, r0)
            r5.setEdges(r6)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.th3rdwave.safeareacontext.SafeAreaViewManager.setEdges(al2, com.facebook.react.bridge.ReadableMap):void");
    }

    @qa2(name = "mode")
    public final void setMode(al2 view, String mode) {
        view.getClass();
        if (a21.h(mode, "padding")) {
            view.setMode(il2.h);
        } else if (a21.h(mode, "margin")) {
            view.setMode(il2.i);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ad2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        ((al2) view).setStateWrapper(stateWrapper);
        return null;
    }
}
