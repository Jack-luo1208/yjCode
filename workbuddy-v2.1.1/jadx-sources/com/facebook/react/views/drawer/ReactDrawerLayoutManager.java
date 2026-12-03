package com.facebook.react.views.drawer;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.ba0;
import defpackage.fd3;
import defpackage.j72;
import defpackage.jo0;
import defpackage.k72;
import defpackage.l72;
import defpackage.n4;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.st2;
import defpackage.t92;
import defpackage.tc3;
import defpackage.tj1;
import defpackage.uj1;
import defpackage.v23;
import defpackage.w82;
import defpackage.wg0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0012\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b \u0010\u0013J!\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0*H\u0016¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010-\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002020*H\u0016¢\u0006\u0004\b3\u0010,J\u001b\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002020*H\u0016¢\u0006\u0004\b4\u0010,J'\u00109\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00022\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020!H\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0013R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/facebook/react/views/drawer/ReactDrawerLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lj72;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "view", "", "addEventEmitters", "(Lv23;Lj72;)V", "context", "createViewInstance", "(Lv23;)Lj72;", "value", "setDrawerPosition", "(Lj72;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "drawerPosition", "(Lj72;Lcom/facebook/react/bridge/Dynamic;)V", "", "width", "setDrawerWidth", "(Lj72;F)V", "(Lj72;Ljava/lang/Float;)V", "setDrawerLockMode", ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER, "(Lj72;)V", ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER, "setKeyboardDismissMode", "", "setDrawerBackgroundColor", "(Lj72;Ljava/lang/Integer;)V", "setStatusBarBackgroundColor", "elevation", "setElevation", "", "needsCustomLayoutForChildren", "()Z", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lj72;ILcom/facebook/react/bridge/ReadableArray;)V", "", "getExportedViewConstants", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", "index", "addView", "(Lj72;Landroid/view/View;I)V", "Lfd3;", "getDelegate", "()Lfd3;", "setDrawerPositionInternal", "delegate", "Lfd3;", "Companion", "l72", "k72", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactDrawerLayoutManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactDrawerLayoutManager extends ViewGroupManager<j72> implements pd3 {
    public static final int CLOSE_DRAWER = 2;
    public static final String COMMAND_CLOSE_DRAWER = "closeDrawer";
    public static final String COMMAND_OPEN_DRAWER = "openDrawer";
    public static final k72 Companion = new k72();
    private static final String DRAWER_POSITION = "DrawerPosition";
    private static final String DRAWER_POSITION_LEFT = "Left";
    private static final String DRAWER_POSITION_RIGHT = "Right";
    public static final int OPEN_DRAWER = 1;
    public static final String REACT_CLASS = "AndroidDrawerLayout";
    private final fd3 delegate;

    public ReactDrawerLayoutManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 0);
    }

    private final void setDrawerPositionInternal(j72 view, String drawerPosition) {
        if (a21.h(drawerPosition, "left")) {
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        if (a21.h(drawerPosition, "right")) {
            view.setDrawerPosition$ReactAndroid(8388613);
            return;
        }
        wg0.t("ReactNative", "drawerPosition must be 'left' or 'right', received" + drawerPosition);
        view.setDrawerPosition$ReactAndroid(8388611);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, j72 view) {
        reactContext.getClass();
        view.getClass();
        l72 l72Var = new l72(view, a21.x(reactContext));
        if (view.z == null) {
            view.z = new ArrayList();
        }
        view.z.add(l72Var);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(j72 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (getChildCount((ReactDrawerLayoutManager) parent) >= 2) {
            w82.g("The Drawer cannot have more than two children");
        } else if (index != 0 && index != 1) {
            w82.g(st2.g("The only valid indices for drawer's child are 0 or 1. Got ", index, " instead."));
        } else {
            parent.addView(child, index);
            parent.s();
        }
    }

    public /* bridge */ void closeDrawer(View view) {
        closeDrawer((j72) view);
    }

    public void closeDrawer(j72 view) {
        view.getClass();
        view.q();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public j72 createViewInstance(v23 context) {
        context.getClass();
        j72 j72Var = new j72(context);
        j72Var.M = 8388611;
        j72Var.N = -1;
        tc3.p(j72Var, new ba0(5));
        return j72Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return tj1.n0(new Pair(COMMAND_OPEN_DRAWER, 1), new Pair(COMMAND_CLOSE_DRAWER, 2));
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
        exportedCustomDirectEventTypeConstants.put("topDrawerSlide", uj1.k0(new Pair("registrationName", "onDrawerSlide")));
        exportedCustomDirectEventTypeConstants.put("topDrawerOpen", uj1.k0(new Pair("registrationName", "onDrawerOpen")));
        exportedCustomDirectEventTypeConstants.put("topDrawerClose", uj1.k0(new Pair("registrationName", "onDrawerClose")));
        exportedCustomDirectEventTypeConstants.put("topDrawerStateChanged", uj1.k0(new Pair("registrationName", "onDrawerStateChanged")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return uj1.k0(new Pair(DRAWER_POSITION, tj1.n0(new Pair(DRAWER_POSITION_LEFT, 8388611), new Pair(DRAWER_POSITION_RIGHT, 8388613))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    public /* bridge */ void openDrawer(View view) {
        openDrawer((j72) view);
    }

    public void openDrawer(j72 view) {
        view.getClass();
        view.r();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(j72 view, int commandId, ReadableArray args) {
        view.getClass();
        if (commandId == 1) {
            view.r();
        } else {
            if (commandId != 2) {
                return;
            }
            view.q();
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setDrawerBackgroundColor(View view, Integer num) {
        setDrawerBackgroundColor((j72) view, num);
    }

    @qa2(customType = "Color", name = "drawerBackgroundColor")
    public void setDrawerBackgroundColor(j72 view, Integer value) {
        view.getClass();
    }

    public /* bridge */ void setDrawerLockMode(View view, String str) {
        setDrawerLockMode((j72) view, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r4.equals("unlocked") != false) goto L25;
     */
    @defpackage.qa2(name = "drawerLockMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setDrawerLockMode(defpackage.j72 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            r2 = 0
            if (r4 == 0) goto L4d
            int r0 = r4.hashCode()
            r1 = -1292600945(0xffffffffb2f4798f, float:-2.8460617E-8)
            if (r0 == r1) goto L31
            r1 = -210949405(0xfffffffff36d2ae3, float:-1.8790347E31)
            if (r0 == r1) goto L28
            r1 = 168848173(0xa106b2d, float:6.953505E-33)
            if (r0 == r1) goto L1a
            goto L39
        L1a:
            java.lang.String r0 = "locked-open"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L23
            goto L39
        L23:
            r2 = 2
            r3.setDrawerLockMode(r2)
            return
        L28:
            java.lang.String r0 = "unlocked"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            goto L4d
        L31:
            java.lang.String r0 = "locked-closed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
        L39:
            java.lang.String r0 = "Unknown drawerLockMode "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r4)
            r3.setDrawerLockMode(r2)
            return
        L48:
            r2 = 1
            r3.setDrawerLockMode(r2)
            return
        L4d:
            r3.setDrawerLockMode(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.drawer.ReactDrawerLayoutManager.setDrawerLockMode(j72, java.lang.String):void");
    }

    public /* bridge */ void setDrawerPosition(View view, String str) {
        setDrawerPosition((j72) view, str);
    }

    @qa2(name = "drawerPosition")
    public final void setDrawerPosition(j72 view, Dynamic drawerPosition) {
        view.getClass();
        drawerPosition.getClass();
        if (drawerPosition.isNull()) {
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        if (drawerPosition.getType() == ReadableType.Number) {
            int asInt = drawerPosition.asInt();
            if (8388611 == asInt || 8388613 == asInt) {
                view.setDrawerPosition$ReactAndroid(asInt);
                return;
            }
            wg0.t("ReactNative", "Unknown drawerPosition " + asInt);
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        if (drawerPosition.getType() != ReadableType.String) {
            wg0.t("ReactNative", "drawerPosition must be a string or int");
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        String asString = drawerPosition.asString();
        if (asString != null) {
            setDrawerPositionInternal(view, asString);
        } else {
            w82.r("Required value was null.");
        }
    }

    public void setDrawerPosition(j72 view, String value) {
        view.getClass();
        if (value == null) {
            view.setDrawerPosition$ReactAndroid(8388611);
        } else {
            setDrawerPositionInternal(view, value);
        }
    }

    public /* bridge */ void setDrawerWidth(View view, Float f) {
        setDrawerWidth((j72) view, f);
    }

    @qa2(defaultFloat = Float.NaN, name = "drawerWidth")
    public final void setDrawerWidth(j72 view, float width) {
        view.getClass();
        view.setDrawerWidth$ReactAndroid(Float.isNaN(width) ? -1 : Math.round(jo0.c0(width)));
    }

    public void setDrawerWidth(j72 view, Float value) {
        view.getClass();
        view.setDrawerWidth$ReactAndroid(value != null ? Math.round(jo0.c0(value.floatValue())) : -1);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setElevation(j72 view, float elevation) {
        view.getClass();
        view.setDrawerElevation(jo0.c0(elevation));
    }

    public /* bridge */ void setKeyboardDismissMode(View view, String str) {
        setKeyboardDismissMode((j72) view, str);
    }

    @qa2(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(j72 view, String value) {
        view.getClass();
    }

    public /* bridge */ void setStatusBarBackgroundColor(View view, Integer num) {
        setStatusBarBackgroundColor((j72) view, num);
    }

    @qa2(customType = "Color", name = "statusBarBackgroundColor")
    public void setStatusBarBackgroundColor(j72 view, Integer value) {
        view.getClass();
    }
}
