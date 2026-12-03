package com.facebook.react.fabric.mounting;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.RootViewManager;
import defpackage.js1;
import defpackage.kj3;
import defpackage.md3;
import defpackage.st2;
import defpackage.v23;
import defpackage.w82;
import defpackage.wg0;
import defpackage.x21;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 b2\u00020\u0001:\u0002cbB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020 2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b$\u0010\u001bJ\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b%\u0010\u001bJ\u0015\u0010&\u001a\u00020 2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b&\u0010\"J/\u0010*\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J/\u0010*\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u001c2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010,J%\u0010.\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0015H\u0007¢\u0006\u0004\b5\u00106J!\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b8\u00109Jo\u0010G\u001a\u00020F2\b\u0010\u001d\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010\u001c2\b\u0010<\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001002\b\u0010=\u001a\u0004\u0018\u0001002\u0006\u0010?\u001a\u00020>2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010B\u001a\u00020>2\b\u0010C\u001a\u0004\u0018\u00010@2\b\u0010E\u001a\u0004\u0018\u00010DH\u0007¢\u0006\u0004\bG\u0010HJG\u0010O\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020 2\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020F¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\b0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Y\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountingManager;", "", "Lmd3;", "viewManagerRegistry", "Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "mountItemExecutor", "<init>", "(Lmd3;Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;)V", "", "surfaceId", "reactTag", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "getSurfaceMountingManager", "(II)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "Lv23;", "reactContext", "Landroid/view/View;", "rootView", "startSurface", "(ILv23;Landroid/view/View;)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "themedReactContext", "", "attachRootView", "(ILandroid/view/View;Lv23;)V", "stopSurface", "(I)V", "getSurfaceManager", "(I)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "", "context", "getSurfaceManagerEnforced", "(ILjava/lang/String;)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "", "surfaceIsStopped", "(I)Z", "isWaitingForViewAttach", "getSurfaceManagerForView", "getSurfaceManagerForViewEnforced", "getViewExists", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "commandArgs", "receiveCommand", "(IIILcom/facebook/react/bridge/ReadableArray;)V", "(IILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "eventType", "sendAccessibilityEvent", "(III)V", "Lcom/facebook/react/bridge/ReadableMap;", "props", "storeSynchronousMountPropsOverride", "(ILcom/facebook/react/bridge/ReadableMap;)V", "updatePropsSynchronously", "clearJSResponder", "()V", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "getEventEmitter", "(II)Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "Lcom/facebook/react/bridge/ReactContext;", "componentName", "localData", "state", "", "width", "Lkj3;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLkj3;FLkj3;[F)J", "eventName", "canCoalesceEvent", "Lcom/facebook/react/bridge/WritableMap;", "params", "eventCategory", "eventTimestamp", "dispatchEvent", "(IILjava/lang/String;ZLcom/facebook/react/bridge/WritableMap;IJ)V", "Lmd3;", "Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "Ljava/util/concurrent/ConcurrentHashMap;", "surfaceIdToManager", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "stoppedSurfaceIds", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mostRecentSurfaceMountingManager", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "lastQueriedSurfaceMountingManager", "Lx21;", "jsResponderHandler", "Lx21;", "Lcom/facebook/react/uimanager/RootViewManager;", "rootViewManager", "Lcom/facebook/react/uimanager/RootViewManager;", "Companion", "MountItemExecutor", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MountingManager {
    private static final int MAX_STOPPED_SURFACE_IDS_LENGTH = 15;
    private final x21 jsResponderHandler;
    private SurfaceMountingManager lastQueriedSurfaceMountingManager;
    private SurfaceMountingManager mostRecentSurfaceMountingManager;
    private final MountItemExecutor mountItemExecutor;
    private final RootViewManager rootViewManager;
    private final CopyOnWriteArrayList<Integer> stoppedSurfaceIds;
    private final ConcurrentHashMap<Integer, SurfaceMountingManager> surfaceIdToManager;
    private final md3 viewManagerRegistry;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MountingManager";

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountingManager$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "MAX_STOPPED_SURFACE_IDS_LENGTH", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return MountingManager.TAG;
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "", "executeItems", "", "items", "Ljava/util/Queue;", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MountItemExecutor {
        void executeItems(Queue<MountItem> items);
    }

    public MountingManager(md3 md3Var, MountItemExecutor mountItemExecutor) {
        md3Var.getClass();
        mountItemExecutor.getClass();
        this.viewManagerRegistry = md3Var;
        this.mountItemExecutor = mountItemExecutor;
        this.surfaceIdToManager = new ConcurrentHashMap<>();
        this.stoppedSurfaceIds = new CopyOnWriteArrayList<>();
        x21 x21Var = new x21();
        x21Var.a = -1;
        this.jsResponderHandler = x21Var;
        this.rootViewManager = new RootViewManager();
    }

    private final SurfaceMountingManager getSurfaceMountingManager(int surfaceId, int reactTag) {
        return surfaceId == -1 ? getSurfaceManagerForView(reactTag) : getSurfaceManager(surfaceId);
    }

    public final void attachRootView(int surfaceId, View rootView, v23 themedReactContext) {
        rootView.getClass();
        themedReactContext.getClass();
        getSurfaceManagerEnforced(surfaceId, "attachView").attachRootView(rootView, themedReactContext);
    }

    public final void clearJSResponder() {
        x21 x21Var = this.jsResponderHandler;
        x21Var.a = -1;
        ViewParent viewParent = x21Var.b;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(false);
        }
        x21Var.b = null;
    }

    public final void dispatchEvent(int surfaceId, int reactTag, String eventName, boolean canCoalesceEvent, WritableMap params, int eventCategory, long eventTimestamp) {
        eventName.getClass();
        SurfaceMountingManager surfaceMountingManager = getSurfaceMountingManager(surfaceId, reactTag);
        if (surfaceMountingManager != null) {
            surfaceMountingManager.dispatchEvent$ReactAndroid(reactTag, eventName, canCoalesceEvent, params, eventCategory, eventTimestamp);
            return;
        }
        String str = TAG;
        Integer valueOf = Integer.valueOf(reactTag);
        Integer valueOf2 = Integer.valueOf(surfaceId);
        wg0.a.getClass();
        if (js1.k(4)) {
            str.getClass();
            js1.n(str, 4, wg0.k("Unable to invoke event %s for tag [%d] in surfaceId [%d]", eventName, valueOf, valueOf2));
        }
    }

    public final EventEmitterWrapper getEventEmitter(int surfaceId, int reactTag) {
        SurfaceMountingManager surfaceMountingManager = getSurfaceMountingManager(surfaceId, reactTag);
        if (surfaceMountingManager != null) {
            return surfaceMountingManager.getEventEmitter$ReactAndroid(reactTag);
        }
        return null;
    }

    public final SurfaceMountingManager getSurfaceManager(int surfaceId) {
        SurfaceMountingManager surfaceMountingManager = this.lastQueriedSurfaceMountingManager;
        if (surfaceMountingManager != null && surfaceMountingManager.getSurfaceId() == surfaceId) {
            return this.lastQueriedSurfaceMountingManager;
        }
        SurfaceMountingManager surfaceMountingManager2 = this.mostRecentSurfaceMountingManager;
        if (surfaceMountingManager2 != null && surfaceMountingManager2.getSurfaceId() == surfaceId) {
            return this.mostRecentSurfaceMountingManager;
        }
        SurfaceMountingManager surfaceMountingManager3 = this.surfaceIdToManager.get(Integer.valueOf(surfaceId));
        this.lastQueriedSurfaceMountingManager = surfaceMountingManager3;
        return surfaceMountingManager3;
    }

    public final SurfaceMountingManager getSurfaceManagerEnforced(int surfaceId, String context) {
        context.getClass();
        SurfaceMountingManager surfaceManager = getSurfaceManager(surfaceId);
        if (surfaceManager != null) {
            return surfaceManager;
        }
        throw new RetryableMountingLayerException("Unable to find SurfaceMountingManager for surfaceId: [" + surfaceId + "]. Context: " + context);
    }

    public final SurfaceMountingManager getSurfaceManagerForView(int reactTag) {
        SurfaceMountingManager surfaceMountingManager = this.mostRecentSurfaceMountingManager;
        if (surfaceMountingManager != null && surfaceMountingManager.getViewExists(reactTag)) {
            return this.mostRecentSurfaceMountingManager;
        }
        Iterator<Map.Entry<Integer, SurfaceMountingManager>> it = this.surfaceIdToManager.entrySet().iterator();
        while (it.hasNext()) {
            SurfaceMountingManager value = it.next().getValue();
            if (value != this.mostRecentSurfaceMountingManager && value.getViewExists(reactTag)) {
                if (this.mostRecentSurfaceMountingManager == null) {
                    this.mostRecentSurfaceMountingManager = value;
                }
                return value;
            }
        }
        return null;
    }

    public final SurfaceMountingManager getSurfaceManagerForViewEnforced(int reactTag) {
        SurfaceMountingManager surfaceManagerForView = getSurfaceManagerForView(reactTag);
        if (surfaceManagerForView != null) {
            return surfaceManagerForView;
        }
        throw new RetryableMountingLayerException(st2.g("Unable to find SurfaceMountingManager for tag: [", reactTag, "]"));
    }

    public final boolean getViewExists(int reactTag) {
        return getSurfaceManagerForView(reactTag) != null;
    }

    public final boolean isWaitingForViewAttach(int surfaceId) {
        SurfaceMountingManager surfaceManager = getSurfaceManager(surfaceId);
        if (surfaceManager == null || surfaceManager.getIsStopped()) {
            return false;
        }
        return !surfaceManager.getIsRootViewAttached();
    }

    public final long measure(ReactContext context, String componentName, ReadableMap localData, ReadableMap props, ReadableMap state, float width, kj3 widthMode, float height, kj3 heightMode, float[] attachmentsPositions) {
        md3 md3Var = this.viewManagerRegistry;
        if (componentName != null) {
            return md3Var.a(componentName).measure(context, localData, props, state, width, widthMode, height, heightMode, attachmentsPositions);
        }
        w82.r("Required value was null.");
        return 0L;
    }

    public final void receiveCommand(int surfaceId, int reactTag, int commandId, ReadableArray commandArgs) {
        commandArgs.getClass();
        UiThreadUtil.assertOnUiThread();
        getSurfaceManagerEnforced(surfaceId, "receiveCommand:int").receiveCommand(reactTag, commandId, commandArgs);
    }

    public final void receiveCommand(int surfaceId, int reactTag, String commandId, ReadableArray commandArgs) {
        commandArgs.getClass();
        UiThreadUtil.assertOnUiThread();
        SurfaceMountingManager surfaceManagerEnforced = getSurfaceManagerEnforced(surfaceId, "receiveCommand:string");
        if (commandId != null) {
            surfaceManagerEnforced.receiveCommand(reactTag, commandId, commandArgs);
        } else {
            w82.r("Required value was null.");
        }
    }

    public final void sendAccessibilityEvent(int surfaceId, int reactTag, int eventType) {
        UiThreadUtil.assertOnUiThread();
        if (surfaceId == -1) {
            getSurfaceManagerForViewEnforced(reactTag).sendAccessibilityEvent(reactTag, eventType);
        } else {
            getSurfaceManagerEnforced(surfaceId, "sendAccessibilityEvent").sendAccessibilityEvent(reactTag, eventType);
        }
    }

    public final SurfaceMountingManager startSurface(int surfaceId, v23 reactContext, View rootView) {
        x21 x21Var = this.jsResponderHandler;
        md3 md3Var = this.viewManagerRegistry;
        RootViewManager rootViewManager = this.rootViewManager;
        MountItemExecutor mountItemExecutor = this.mountItemExecutor;
        if (reactContext == null) {
            w82.r("Required value was null.");
            return null;
        }
        SurfaceMountingManager surfaceMountingManager = new SurfaceMountingManager(surfaceId, x21Var, md3Var, rootViewManager, mountItemExecutor, reactContext);
        this.surfaceIdToManager.putIfAbsent(Integer.valueOf(surfaceId), surfaceMountingManager);
        if (this.surfaceIdToManager.get(Integer.valueOf(surfaceId)) != surfaceMountingManager) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException(st2.g("Called startSurface more than once for the SurfaceId [", surfaceId, "]")));
        }
        this.mostRecentSurfaceMountingManager = this.surfaceIdToManager.get(Integer.valueOf(surfaceId));
        if (rootView != null) {
            surfaceMountingManager.attachRootView(rootView, reactContext);
        }
        return surfaceMountingManager;
    }

    public final void stopSurface(int surfaceId) {
        SurfaceMountingManager surfaceMountingManager = this.surfaceIdToManager.get(Integer.valueOf(surfaceId));
        if (surfaceMountingManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException(st2.g("Cannot call stopSurface on non-existent surface: [", surfaceId, "]")));
            return;
        }
        while (true) {
            int size = this.stoppedSurfaceIds.size();
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.stoppedSurfaceIds;
            if (size < 15) {
                copyOnWriteArrayList.add(Integer.valueOf(surfaceId));
                surfaceMountingManager.stopSurface();
                if (this.mostRecentSurfaceMountingManager == surfaceMountingManager) {
                    this.mostRecentSurfaceMountingManager = null;
                }
                if (this.lastQueriedSurfaceMountingManager == surfaceMountingManager) {
                    this.lastQueriedSurfaceMountingManager = null;
                    return;
                }
                return;
            }
            Integer num = copyOnWriteArrayList.get(0);
            if (num == null) {
                w82.r("Required value was null.");
                return;
            } else {
                this.surfaceIdToManager.remove(num);
                this.stoppedSurfaceIds.remove(num);
                wg0.b(TAG, "Removing stale SurfaceMountingManager: [%d]", num);
            }
        }
    }

    public final void storeSynchronousMountPropsOverride(int reactTag, ReadableMap props) {
        SurfaceMountingManager surfaceManagerForView;
        UiThreadUtil.assertOnUiThread();
        if (props == null || (surfaceManagerForView = getSurfaceManagerForView(reactTag)) == null) {
            return;
        }
        surfaceManagerForView.storeSynchronousMountPropsOverride(reactTag, props);
    }

    public final boolean surfaceIsStopped(int surfaceId) {
        if (this.stoppedSurfaceIds.contains(Integer.valueOf(surfaceId))) {
            return true;
        }
        SurfaceMountingManager surfaceManager = getSurfaceManager(surfaceId);
        return surfaceManager != null && surfaceManager.getIsStopped();
    }

    public final void updatePropsSynchronously(int reactTag, ReadableMap props) {
        SurfaceMountingManager surfaceManagerForView;
        UiThreadUtil.assertOnUiThread();
        if (props == null || (surfaceManagerForView = getSurfaceManagerForView(reactTag)) == null) {
            return;
        }
        surfaceManagerForView.updatePropsSynchronously(reactTag, props);
    }
}
