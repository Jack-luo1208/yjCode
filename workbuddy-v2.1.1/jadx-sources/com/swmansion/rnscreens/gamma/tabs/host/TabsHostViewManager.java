package com.swmansion.rnscreens.gamma.tabs.host;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import defpackage.a21;
import defpackage.b03;
import defpackage.e03;
import defpackage.fd3;
import defpackage.g03;
import defpackage.gt;
import defpackage.h03;
import defpackage.i03;
import defpackage.j03;
import defpackage.jv1;
import defpackage.m03;
import defpackage.n4;
import defpackage.pd3;
import defpackage.q03;
import defpackage.s03;
import defpackage.t92;
import defpackage.tj1;
import defpackage.v23;
import defpackage.w82;
import defpackage.ya;
import defpackage.zi2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010\u001cJ!\u0010'\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010+J!\u0010-\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b/\u0010+J!\u00100\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b0\u00101R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/host/TabsHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Li03;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Li03;", "Lfd3;", "getDelegate", "()Lfd3;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Li03;Landroid/view/View;I)V", "removeView", "(Li03;Landroid/view/View;)V", "removeViewAt", "(Li03;I)V", "removeAllViews", "(Li03;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "addEventEmitters", "(Lv23;Li03;)V", "onDropViewInstance", "Lcom/facebook/react/bridge/ReadableMap;", "value", "setNavStateRequest", "(Li03;Lcom/facebook/react/bridge/ReadableMap;)V", "", "setRejectStaleNavStateUpdates", "(Li03;Z)V", "setTabBarHidden", "setNativeContainerBackgroundColor", "(Li03;Ljava/lang/Integer;)V", "setTabBarRespectsIMEInsets", "setColorScheme", "(Li03;Ljava/lang/String;)V", "delegate", "Lfd3;", "Companion", "m03", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = TabsHostViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class TabsHostViewManager extends ViewGroupManager<i03> implements pd3 {
    public static final m03 Companion = new m03();
    public static final String REACT_CLASS = "RNSTabsHostAndroid";
    private final fd3 delegate;

    public TabsHostViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 25);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, i03 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (v23) view);
        if (view.getId() == -1) {
            w82.r("[RNScreens] TabsHost must have its tag set when registering event emitters");
            return;
        }
        v23 v23Var = view.h;
        int id = view.getId();
        v23Var.getClass();
        view.setEventEmitter$react_native_screens_release(new j03(v23Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(i03 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof s03)) {
            ya.i("[RNScreens] Attempt to attach child that is not of type javaClass");
            return;
        }
        s03 s03Var = (s03) child;
        g03 g03Var = parent.l;
        int maxItemCount = g03Var.getBottomNavigationView$react_native_screens_release().getMaxItemCount();
        if (index >= maxItemCount) {
            throw new IllegalArgumentException(("[RNScreens] Attempt to insert TabsScreen at index " + index + "; BottomNavigationView supports at most " + maxItemCount + " items").toString());
        }
        parent.i.add(index, s03Var);
        s03Var.setTabsScreenDelegate$react_native_screens_release(g03Var);
        g03Var.j.add(index, new TabsScreenFragment(s03Var));
        h03 h03Var = g03Var.m;
        h03Var.a = true;
        h03Var.b = true;
        h03Var.c = true;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public i03 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new i03(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.o0(new Pair("topTabSelected", tj1.m0(new Pair("registrationName", "onTabSelected"))), new Pair("topTabSelectionPrevented", tj1.m0(new Pair("registrationName", "onTabSelectionPrevented"))), new Pair("topTabSelectionRejected", tj1.m0(new Pair("registrationName", "onTabSelectionRejected"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(i03 view) {
        view.getClass();
        g03 g03Var = view.l;
        g03Var.getClass();
        zi2 zi2Var = g03Var.u;
        zi2Var.getClass();
        ArrayList arrayList = zi2Var.a;
        if (!zi2Var.b) {
            arrayList.remove(view);
        }
        if (zi2Var.b) {
            w82.r("[RNScreens] TabsNavigationStateObserverRegistry.clear during emission");
            return;
        }
        arrayList.clear();
        g03Var.setPendingNavigationStateUpdate$react_native_screens_release(null);
        v23 v23Var = view.h;
        v23Var.getClass();
        UIManager E = a21.E(v23Var);
        if (E == null) {
            w82.r("[RNScreens] UIManager must not be null");
        } else {
            E.removeUIManagerEventListener(view);
            super.onDropViewInstance((TabsHostViewManager) view);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(i03 parent) {
        parent.getClass();
        ArrayList arrayList = parent.i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((s03) it.next()).setTabsScreenDelegate$react_native_screens_release(null);
        }
        arrayList.clear();
        g03 g03Var = parent.l;
        g03Var.j.clear();
        h03 h03Var = g03Var.m;
        h03Var.a = true;
        h03Var.b = true;
        h03Var.c = true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(i03 parent, View child) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof s03)) {
            ya.i("[RNScreens] Attempt to detach child that is not of type javaClass");
            return;
        }
        s03 s03Var = (s03) child;
        ArrayList arrayList = parent.i;
        final int i = 1;
        final e03 e03Var = new e03(s03Var, 1);
        if (arrayList.removeIf(new Predicate() { // from class: f03
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i2 = i;
                e03 e03Var2 = (e03) e03Var;
                switch (i2) {
                }
                return ((Boolean) e03Var2.invoke(obj)).booleanValue();
            }
        })) {
            g03 g03Var = parent.l;
            g03Var.getClass();
            ArrayList arrayList2 = g03Var.j;
            final int i2 = 0;
            final e03 e03Var2 = new e03(s03Var, 0);
            if (arrayList2.removeIf(new Predicate() { // from class: f03
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i22 = i2;
                    e03 e03Var22 = (e03) e03Var2;
                    switch (i22) {
                    }
                    return ((Boolean) e03Var22.invoke(obj)).booleanValue();
                }
            })) {
                h03 h03Var = g03Var.m;
                h03Var.a = true;
                h03Var.b = true;
                h03Var.c = true;
            }
            s03Var.setTabsScreenDelegate$react_native_screens_release(null);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(i03 parent, int index) {
        parent.getClass();
        s03 s03Var = (s03) parent.i.remove(index);
        g03 g03Var = parent.l;
        s03 s03Var2 = ((TabsScreenFragment) g03Var.j.remove(index)).e0;
        h03 h03Var = g03Var.m;
        h03Var.a = true;
        h03Var.b = true;
        h03Var.c = true;
        s03Var.setTabsScreenDelegate$react_native_screens_release(null);
    }

    public /* bridge */ void setColorScheme(View view, String str) {
        setColorScheme((i03) view, str);
    }

    public void setColorScheme(i03 view, String value) {
        view.getClass();
        if (value != null) {
            int hashCode = value.hashCode();
            if (hashCode != 3075958) {
                if (hashCode != 102970646) {
                    if (hashCode == 1946980603 && value.equals("inherit")) {
                        view.setColorScheme$react_native_screens_release(gt.h);
                        return;
                    }
                } else if (value.equals("light")) {
                    view.setColorScheme$react_native_screens_release(gt.i);
                    return;
                }
            } else if (value.equals("dark")) {
                view.setColorScheme$react_native_screens_release(gt.j);
                return;
            }
        }
        w82.g(jv1.g("[RNScreens] Invalid color scheme: ", value, "."));
    }

    public /* bridge */ void setNativeContainerBackgroundColor(View view, Integer num) {
        setNativeContainerBackgroundColor((i03) view, num);
    }

    public void setNativeContainerBackgroundColor(i03 view, Integer value) {
        view.getClass();
        view.setNativeContainerBackgroundColor(value);
    }

    public /* bridge */ void setNavStateRequest(View view, ReadableMap readableMap) {
        setNavStateRequest((i03) view, readableMap);
    }

    public void setNavStateRequest(i03 view, ReadableMap value) {
        view.getClass();
        if (value == null) {
            ya.i("[RNScreens] navStateRequest must not be nullish");
            return;
        }
        String string = value.getString("selectedScreenKey");
        if (string == null) {
            ya.i("Required value was null.");
        } else {
            view.l.setPendingNavigationStateUpdate$react_native_screens_release(new q03(string, value.getInt("baseProvenance"), b03.i));
        }
    }

    public /* bridge */ void setRejectStaleNavStateUpdates(View view, boolean z) {
        setRejectStaleNavStateUpdates((i03) view, z);
    }

    public void setRejectStaleNavStateUpdates(i03 view, boolean value) {
        view.getClass();
        view.setRejectStaleNavigationStateUpdates$react_native_screens_release(value);
    }

    public /* bridge */ void setTabBarHidden(View view, boolean z) {
        setTabBarHidden((i03) view, z);
    }

    public void setTabBarHidden(i03 view, boolean value) {
        view.getClass();
        view.setTabBarHidden(value);
    }

    public /* bridge */ void setTabBarRespectsIMEInsets(View view, boolean z) {
        setTabBarRespectsIMEInsets((i03) view, z);
    }

    public void setTabBarRespectsIMEInsets(i03 view, boolean value) {
        view.getClass();
        view.setTabBarRespectsIMEInsets(value);
    }
}
