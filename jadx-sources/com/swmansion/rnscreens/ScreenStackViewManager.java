package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.en2;
import defpackage.fd3;
import defpackage.jn2;
import defpackage.n4;
import defpackage.pd3;
import defpackage.pm2;
import defpackage.t92;
import defpackage.tj1;
import defpackage.un2;
import defpackage.v23;
import defpackage.ya;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ljn2;", "<init>", "()V", "Lpm2;", "screen", "", "prepareOutTransition", "(Lpm2;)V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ljn2;", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Ljn2;Landroid/view/View;I)V", "removeViewAt", "(Ljn2;I)V", "invalidate", "getChildCount", "(Ljn2;)I", "getChildAt", "(Ljn2;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "Lfd3;", "getDelegate", "()Lfd3;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "value", "setNativeContainerBackgroundColor", "(Ljn2;Ljava/lang/Integer;)V", "delegate", "Lfd3;", "Companion", "un2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ScreenStackViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ScreenStackViewManager extends ViewGroupManager<jn2> implements pd3 {
    public static final un2 Companion = new un2();
    public static final String REACT_CLASS = "RNSScreenStack";
    private final fd3 delegate;

    public ScreenStackViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 18);
    }

    private final void prepareOutTransition(pm2 screen) {
        if (screen != null) {
            screen.y = true;
            if (screen.z) {
                return;
            }
            screen.z = true;
            screen.e(screen);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(jn2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof pm2)) {
            ya.i("Attempt attach child that is not of type Screen");
            return;
        }
        ConcurrentHashMap concurrentHashMap = NativeProxy.a;
        pm2 pm2Var = (pm2) child;
        NativeProxy.a.put(Integer.valueOf(pm2Var.getId()), new WeakReference(pm2Var));
        en2 a = parent.a(pm2Var);
        pm2Var.setFragmentWrapper(a);
        parent.h.add(index, a);
        pm2Var.setContainer(parent);
        parent.e();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public jn2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new jn2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(jn2 parent, int index) {
        parent.getClass();
        return ((ScreenFragment) ((en2) parent.h.get(index))).a0();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(jn2 parent) {
        parent.getClass();
        return parent.getScreenCount();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("topFinishTransitioning", tj1.o0(new Pair("registrationName", "onFinishTransitioning"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        ConcurrentHashMap concurrentHashMap = NativeProxy.a;
        NativeProxy.a.clear();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(jn2 parent, int index) {
        parent.getClass();
        pm2 a0 = ((ScreenFragment) ((en2) parent.h.get(index))).a0();
        prepareOutTransition(a0);
        parent.i(index);
        ConcurrentHashMap concurrentHashMap = NativeProxy.a;
        NativeProxy.a.remove(Integer.valueOf(a0.getId()));
    }

    public /* bridge */ void setNativeContainerBackgroundColor(View view, Integer num) {
        setNativeContainerBackgroundColor((jn2) view, num);
    }

    public void setNativeContainerBackgroundColor(jn2 view, Integer value) {
        view.getClass();
    }
}
