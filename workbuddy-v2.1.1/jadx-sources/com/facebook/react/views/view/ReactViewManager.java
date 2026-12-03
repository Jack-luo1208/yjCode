package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.modules.appstate.AppStateModule;
import defpackage.a21;
import defpackage.ad2;
import defpackage.ay1;
import defpackage.bd2;
import defpackage.bq1;
import defpackage.cd2;
import defpackage.f00;
import defpackage.fr;
import defpackage.i72;
import defpackage.ij;
import defpackage.ir0;
import defpackage.jj1;
import defpackage.jo0;
import defpackage.ks1;
import defpackage.ls1;
import defpackage.nb0;
import defpackage.ni;
import defpackage.pi;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.t92;
import defpackage.te;
import defpackage.tj1;
import defpackage.v23;
import defpackage.ve;
import defpackage.w82;
import defpackage.we;
import defpackage.wg0;
import defpackage.xe;
import defpackage.z90;
import defpackage.zc2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010%\n\u0002\b\u0012\b\u0017\u0018\u0000 o2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0019\u0010\u0014J!\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001b\u0010\u0014J!\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001c\u0010\u0014J!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001e\u0010\u0014J!\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001f\u0010\u0014J!\u0010!\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b!\u0010\u0014J!\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\"\u0010\u0014J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b(\u0010&J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b)\u0010&J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b*\u0010&J'\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/J'\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\u0006\u00101\u001a\u000200H\u0017¢\u0006\u0004\b.\u00102J!\u00105\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u00107\u001a\u00020,H\u0017¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\b;\u00106J!\u0010>\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010<H\u0017¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010<H\u0017¢\u0006\u0004\bA\u0010?J\u001f\u0010C\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\rH\u0017¢\u0006\u0004\bC\u0010\u0010J'\u0010E\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\u0006\u0010D\u001a\u000200H\u0017¢\u0006\u0004\bE\u00102J)\u0010G\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\b\u0010F\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\rH\u0017¢\u0006\u0004\bJ\u0010\u0010J\u001f\u0010L\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\rH\u0017¢\u0006\u0004\bL\u0010\u0010J\u001f\u0010N\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\rH\u0017¢\u0006\u0004\bN\u0010\u0010J!\u0010P\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010O\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\bP\u00106J\u001f\u0010R\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010Q\u001a\u000203H\u0017¢\u0006\u0004\bR\u00106J\u001f\u0010T\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010S\u001a\u000200H\u0016¢\u0006\u0004\bT\u0010UJ+\u0010X\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00112\b\u0010W\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u000203H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u0005H\u0016¢\u0006\u0004\b]\u0010^J\u001b\u0010`\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020#0_H\u0016¢\u0006\u0004\b`\u0010aJ)\u0010e\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\u0006\u0010c\u001a\u00020#2\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\be\u0010fJ)\u0010e\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\u0006\u0010c\u001a\u0002032\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\be\u0010gJ\u001b\u0010i\u001a\u00020#*\u00020<2\u0006\u0010h\u001a\u000203H\u0002¢\u0006\u0004\bi\u0010jJ!\u0010k\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bk\u0010\u0014J!\u0010l\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bl\u0010\u0014J\u0017\u0010m\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u0002H\u0002¢\u0006\u0004\bm\u0010\fJ\u0017\u0010n\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u0002H\u0002¢\u0006\u0004\bn\u0010\f¨\u0006q"}, d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lad2;", "<init>", "()V", "Lv23;", "reactContext", "view", "prepareToRecycleView", "(Lv23;Lad2;)Lad2;", "", "onDropViewInstance", "(Lad2;)V", "", "accessible", "setAccessible", "(Lad2;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "nativeIds", "setAccessibilityOrder", "(Lad2;Lcom/facebook/react/bridge/ReadableArray;)V", "hasTVPreferredFocus", "setTVPreferredFocus", "backgroundImage", "setBackgroundImage", "setExperimentalBackgroundImage", "backgroundSize", "setBackgroundSize", "setExperimentalBackgroundSize", "backgroundPosition", "setBackgroundPosition", "setExperimentalBackgroundPosition", "backgroundRepeat", "setBackgroundRepeat", "setExperimentalBackgroundRepeat", "", "viewId", "nextFocusDown", "(Lad2;I)V", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", "index", "Lcom/facebook/react/bridge/Dynamic;", "rawBorderRadius", "setBorderRadius", "(Lad2;ILcom/facebook/react/bridge/Dynamic;)V", "", "borderRadius", "(Lad2;IF)V", "", "borderStyle", "setBorderStyle", "(Lad2;Ljava/lang/String;)V", "hitSlop", "setHitSlop", "(Lad2;Lcom/facebook/react/bridge/Dynamic;)V", "pointerEventsStr", "setPointerEvents", "Lcom/facebook/react/bridge/ReadableMap;", AppStateModule.APP_STATE_BACKGROUND, "setNativeBackground", "(Lad2;Lcom/facebook/react/bridge/ReadableMap;)V", "foreground", "setNativeForeground", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", "width", "setBorderWidth", "color", "setBorderColor", "(Lad2;ILjava/lang/Integer;)V", "collapsable", "setCollapsable", "collapsableChildren", "setCollapsableChildren", "focusable", "setFocusable", "overflow", "setOverflow", "backfaceVisibility", "setBackfaceVisibility", "opacity", "setOpacity", "(Lad2;F)V", "transforms", "transformOrigin", "setTransformProperty", "(Lad2;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lv23;)Lad2;", "", "getCommandsMap", "()Ljava/util/Map;", "root", "commandId", "args", "receiveCommand", "(Lad2;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lad2;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "key", "px", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I", "handleSetPressed", "handleHotspotUpdate", "handleFocus", "handleBlur", "Companion", "bd2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public class ReactViewManager extends ReactClippingViewManager<ad2> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    public static final bd2 Companion = new bd2();
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    public ReactViewManager() {
        if (ir0.d.enableViewRecyclingForView() && getClass().equals(ReactViewManager.class)) {
            setupViewRecycling();
        }
    }

    private final void handleBlur(ad2 root) {
        if (ir0.d.enableImperativeFocus()) {
            root.g();
        }
    }

    private final void handleFocus(ad2 root) {
        if (ir0.d.enableImperativeFocus()) {
            root.l();
        }
    }

    private final void handleHotspotUpdate(ad2 root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            w82.g("Illegal number of arguments for 'updateHotspot' command");
        } else {
            root.drawableHotspotChanged(jo0.c0((float) args.getDouble(0)), jo0.c0((float) args.getDouble(1)));
        }
    }

    private final void handleSetPressed(ad2 root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            w82.g("Illegal number of arguments for 'setPressed' command");
        } else {
            root.setPressed(args.getBoolean(0));
        }
    }

    private final int px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) jo0.c0((float) readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$3(ad2 ad2Var, View view) {
        Context context = ad2Var.getContext();
        context.getClass();
        a21.x((ReactContext) context).a(new z90(a21.C(ad2Var.getContext()), ad2Var.getId(), 28));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ad2 createViewInstance(v23 context) {
        context.getClass();
        return new ad2(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return tj1.o0(new Pair(HOTSPOT_UPDATE_KEY, 1), new Pair("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @qa2(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(ad2 view, int viewId) {
        view.getClass();
        view.setNextFocusDownId(viewId);
    }

    @qa2(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(ad2 view, int viewId) {
        view.getClass();
        view.setNextFocusForwardId(viewId);
    }

    @qa2(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(ad2 view, int viewId) {
        view.getClass();
        view.setNextFocusLeftId(viewId);
    }

    @qa2(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(ad2 view, int viewId) {
        view.getClass();
        view.setNextFocusRightId(viewId);
    }

    @qa2(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(ad2 view, int viewId) {
        view.getClass();
        view.setNextFocusUpId(viewId);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ad2 view) {
        zc2 zc2Var;
        view.getClass();
        super.onDropViewInstance((ReactViewManager) view);
        Object systemService = view.getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && (zc2Var = view.x) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(zc2Var);
        }
        view.x = null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ad2 prepareToRecycleView(v23 reactContext, ad2 view) {
        reactContext.getClass();
        view.getClass();
        view.setRemoveClippedSubviews(false);
        ad2 ad2Var = (ad2) super.prepareToRecycleView(reactContext, (v23) view);
        if (ad2Var != null) {
            ad2Var.j();
        }
        return ad2Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ad2 root, int commandId, ReadableArray args) {
        root.getClass();
        if (commandId == 1) {
            handleHotspotUpdate(root, args);
        } else {
            if (commandId != 2) {
                return;
            }
            handleSetPressed(root, args);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ad2 root, String commandId, ReadableArray args) {
        root.getClass();
        commandId.getClass();
        switch (commandId.hashCode()) {
            case -1639565984:
                if (commandId.equals("setPressed")) {
                    handleSetPressed(root, args);
                    break;
                }
                break;
            case -399823752:
                if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
                    handleHotspotUpdate(root, args);
                    break;
                }
                break;
            case 3027047:
                if (commandId.equals("blur")) {
                    handleBlur(root);
                    break;
                }
                break;
            case 97604824:
                if (commandId.equals("focus")) {
                    handleFocus(root);
                    break;
                }
                break;
        }
    }

    @qa2(name = "experimental_accessibilityOrder")
    public void setAccessibilityOrder(ad2 view, ReadableArray nativeIds) {
        view.getClass();
        if (ir0.d.enableAccessibilityOrder()) {
            int childCount = view.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = view.getChildAt(i);
                childAt.getClass();
                bq1.h(childAt);
            }
            if (nativeIds == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = nativeIds.size();
            for (int i2 = 0; i2 < size; i2++) {
                String string = nativeIds.getString(i2);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @qa2(name = "accessible")
    public void setAccessible(ad2 view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @qa2(name = "backfaceVisibility")
    public void setBackfaceVisibility(ad2 view, String backfaceVisibility) {
        view.getClass();
        backfaceVisibility.getClass();
        view.setBackfaceVisibility(backfaceVisibility);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0169  */
    @defpackage.qa2(customType = "BackgroundImage", name = "backgroundImage")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setBackgroundImage(defpackage.ad2 r23, com.facebook.react.bridge.ReadableArray r24) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.view.ReactViewManager.setBackgroundImage(ad2, com.facebook.react.bridge.ReadableArray):void");
    }

    @qa2(customType = "BackgroundPosition", name = "backgroundPosition")
    public void setBackgroundPosition(ad2 view, ReadableArray backgroundPosition) {
        view.getClass();
        if (backgroundPosition == null || backgroundPosition.size() <= 0) {
            te v = f00.v(view);
            if (a21.h(v.j, null)) {
                return;
            }
            v.j = null;
            v.invalidateSelf();
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundPosition.size());
        int size = backgroundPosition.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = backgroundPosition.getMap(i);
            ve veVar = map == null ? null : new ve((!map.hasKey("top") || map.getType("top") == ReadableType.Null) ? null : jj1.u(map.getDynamic("top"), true), (!map.hasKey("left") || map.getType("left") == ReadableType.Null) ? null : jj1.u(map.getDynamic("left"), true), (!map.hasKey("right") || map.getType("right") == ReadableType.Null) ? null : jj1.u(map.getDynamic("right"), true), (!map.hasKey("bottom") || map.getType("bottom") == ReadableType.Null) ? null : jj1.u(map.getDynamic("bottom"), true));
            if (veVar != null) {
                arrayList.add(veVar);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        te v2 = f00.v(view);
        if (a21.h(v2.j, arrayList2)) {
            return;
        }
        v2.j = arrayList2;
        v2.invalidateSelf();
    }

    @qa2(customType = "BackgroundRepeat", name = "backgroundRepeat")
    public void setBackgroundRepeat(ad2 view, ReadableArray backgroundRepeat) {
        we weVar;
        view.getClass();
        if (backgroundRepeat == null || backgroundRepeat.size() <= 0) {
            te v = f00.v(view);
            if (a21.h(v.k, null)) {
                return;
            }
            v.k = null;
            v.invalidateSelf();
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundRepeat.size());
        int size = backgroundRepeat.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = backgroundRepeat.getMap(i);
            if (map == null) {
                weVar = null;
            } else {
                xe G = ij.G(map, "x");
                xe xeVar = xe.h;
                if (G == null) {
                    G = xeVar;
                }
                xe G2 = ij.G(map, "y");
                if (G2 != null) {
                    xeVar = G2;
                }
                weVar = new we(G, xeVar);
            }
            if (weVar != null) {
                arrayList.add(weVar);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        te v2 = f00.v(view);
        if (a21.h(v2.k, arrayList2)) {
            return;
        }
        v2.k = arrayList2;
        v2.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    @defpackage.qa2(customType = "BackgroundSize", name = "backgroundSize")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setBackgroundSize(defpackage.ad2 r14, com.facebook.react.bridge.ReadableArray r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.view.ReactViewManager.setBackgroundSize(ad2, com.facebook.react.bridge.ReadableArray):void");
    }

    @ra2(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public void setBorderColor(ad2 view, int index, Integer color) {
        view.getClass();
        int i = SPACING_TYPES[index];
        qi1.h.getClass();
        f00.b0(view, nb0.n(i), color);
    }

    public void setBorderRadius(ad2 view, int index, float borderRadius) {
        view.getClass();
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }

    @ra2(names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"})
    public void setBorderRadius(ad2 view, int index, Dynamic rawBorderRadius) {
        view.getClass();
        rawBorderRadius.getClass();
        f00.c0(view, ni.values()[index], jj1.u(rawBorderRadius, false));
    }

    @qa2(name = "borderStyle")
    public void setBorderStyle(ad2 view, String borderStyle) {
        pi k;
        view.getClass();
        if (borderStyle == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(borderStyle);
        }
        f00.d0(view, k);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public void setBorderWidth(ad2 view, int index, float width) {
        view.getClass();
        f00.e0(view, qi1.values()[index], Float.valueOf(width));
    }

    @qa2(name = "collapsable")
    public void setCollapsable(ad2 view, boolean collapsable) {
        view.getClass();
    }

    @qa2(name = "collapsableChildren")
    public void setCollapsableChildren(ad2 view, boolean collapsableChildren) {
        view.getClass();
    }

    @qa2(customType = "BackgroundImage", name = "experimental_backgroundImage")
    public void setExperimentalBackgroundImage(ad2 view, ReadableArray backgroundImage) {
        view.getClass();
        setBackgroundImage(view, backgroundImage);
    }

    @qa2(customType = "BackgroundPosition", name = "experimental_backgroundPosition")
    public void setExperimentalBackgroundPosition(ad2 view, ReadableArray backgroundPosition) {
        view.getClass();
        setBackgroundPosition(view, backgroundPosition);
    }

    @qa2(customType = "BackgroundRepeat", name = "experimental_backgroundRepeat")
    public void setExperimentalBackgroundRepeat(ad2 view, ReadableArray backgroundRepeat) {
        view.getClass();
        setBackgroundRepeat(view, backgroundRepeat);
    }

    @qa2(customType = "BackgroundSize", name = "experimental_backgroundSize")
    public void setExperimentalBackgroundSize(ad2 view, ReadableArray backgroundSize) {
        view.getClass();
        setBackgroundSize(view, backgroundSize);
    }

    @qa2(name = "focusable")
    public void setFocusable(ad2 view, boolean focusable) {
        view.getClass();
        if (focusable) {
            view.setOnClickListener(new fr(7, view));
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @qa2(name = "hitSlop")
    public void setHitSlop(ad2 view, Dynamic hitSlop) {
        view.getClass();
        hitSlop.getClass();
        int i = cd2.a[hitSlop.getType().ordinal()];
        if (i == 1) {
            ReadableMap asMap = hitSlop.asMap();
            if (asMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(px(asMap, "left"), px(asMap, "top"), px(asMap, "right"), px(asMap, "bottom")));
                return;
            }
        }
        if (i == 2) {
            int c0 = (int) jo0.c0((float) hitSlop.asDouble());
            view.setHitSlopRect(new Rect(c0, c0, c0, c0));
        } else {
            if (i == 3) {
                view.setHitSlopRect(null);
                return;
            }
            wg0.t("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @qa2(name = "nativeBackgroundAndroid")
    public void setNativeBackground(ad2 view, ReadableMap background) {
        Drawable drawable;
        view.getClass();
        view.z = background;
        if (background != null) {
            Context context = view.getContext();
            context.getClass();
            drawable = i72.a(context, background);
        } else {
            drawable = null;
        }
        f00.g0(view, drawable);
    }

    @qa2(name = "nativeForegroundAndroid")
    public void setNativeForeground(ad2 view, ReadableMap foreground) {
        Drawable drawable;
        view.getClass();
        view.A = foreground;
        if (foreground != null) {
            Context context = view.getContext();
            context.getClass();
            drawable = i72.a(context, foreground);
        } else {
            drawable = null;
        }
        view.setForeground(drawable);
    }

    @qa2(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(ad2 view, boolean needsOffscreenAlphaCompositing) {
        view.getClass();
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(ad2 view, float opacity) {
        view.getClass();
        view.setOpacityIfPossible(opacity);
    }

    @qa2(name = "overflow")
    public void setOverflow(ad2 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @qa2(name = "pointerEvents")
    public void setPointerEvents(ad2 view, String pointerEventsStr) {
        view.getClass();
        ay1.h.getClass();
        view.setPointerEvents(ls1.J(pointerEventsStr));
    }

    @qa2(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(ad2 view, boolean hasTVPreferredFocus) {
        view.getClass();
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(ad2 view, ReadableArray transforms, ReadableArray transformOrigin) {
        view.getClass();
        super.setTransformProperty((ReactViewManager) view, transforms, transformOrigin);
        view.n();
    }
}
