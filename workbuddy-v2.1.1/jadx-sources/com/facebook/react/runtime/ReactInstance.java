package com.facebook.react.runtime;

import android.content.res.AssetManager;
import android.os.Trace;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.MessageQueueThreadSpec;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.ComponentNameResolverBinding;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.soloader.SoLoader;
import defpackage.at;
import defpackage.by0;
import defpackage.e30;
import defpackage.f00;
import defpackage.f73;
import defpackage.f92;
import defpackage.g92;
import defpackage.h92;
import defpackage.hg0;
import defpackage.ir0;
import defpackage.jj1;
import defpackage.k60;
import defpackage.k82;
import defpackage.ka2;
import defpackage.l;
import defpackage.md3;
import defpackage.n20;
import defpackage.px;
import defpackage.u62;
import defpackage.us;
import defpackage.v10;
import defpackage.v62;
import defpackage.w82;
import defpackage.wb2;
import defpackage.wg0;
import defpackage.xb2;
import defpackage.zj;
import defpackage.zu0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001:\u0002DEJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J\\\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0083 ¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0082 ¢\u0006\u0004\b(\u0010)J \u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\bH\u0082 ¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/H\u0082 ¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b2\u0010\u0007J\u0010\u00104\u001a\u000203H\u0082 ¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206H\u0082 ¢\u0006\u0004\b7\u00108J \u0010<\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\bH\u0082 ¢\u0006\u0004\b<\u0010=J\u0018\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u000209H\u0082 ¢\u0006\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010\u0011¨\u0006F"}, d2 = {"Lcom/facebook/react/runtime/ReactInstance;", "", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getJSCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getBufferedRuntimeExecutor", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "", "moduleName", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "", "callFunctionOnModule", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)V", "unregisterFromInspector", "()V", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/bridge/queue/MessageQueueThread;", "jsMessageQueueThread", "nativeModulesMessageQueueThread", "Lcom/facebook/react/modules/core/JavaTimerManager;", "timerManager", "Lcom/facebook/react/runtime/JSTimerExecutor;", "jsTimerExecutor", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;", "jReactExceptionsManager", "Lcom/facebook/react/runtime/BindingsInstaller;", "jBindingsInstaller", "", "isProfiling", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;Lcom/facebook/react/runtime/BindingsInstaller;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)Lcom/facebook/jni/HybridData;", "fileName", "sourceURL", "loadJSBundleFromFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/res/AssetManager;", "assetManager", "assetURL", "loadJSBundleFromAssets", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getNativeMethodCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getUnbufferedRuntimeExecutor", "Lcom/facebook/react/bridge/RuntimeScheduler;", "getRuntimeScheduler", "()Lcom/facebook/react/bridge/RuntimeScheduler;", "", "getJavaScriptContext", "()J", "", "segmentId", "segmentPath", "registerSegmentNative", "(ILjava/lang/String;)V", "pressureLevel", "handleMemoryPressureJs", "(I)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "h92", "l", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReactInstance {
    public static final /* synthetic */ int h = 0;
    public final zj a;
    public final TurboModuleManager b;
    public final JavaTimerManager c;
    public final l d;
    public final ReactQueueConfigurationImpl e;
    public final FabricUIManager f;
    public final JavaScriptContextHolder g;
    private final HybridData mHybridData;

    static {
        SoLoader.m("rninstance");
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [n82] */
    public ReactInstance(zj zjVar, hg0 hg0Var, ComponentFactory componentFactory, k60 k60Var, k82 k82Var, ReactHostInspectorTarget reactHostInspectorTarget) {
        hg0Var.getClass();
        componentFactory.getClass();
        k60Var.getClass();
        this.a = zjVar;
        Trace.beginSection(f00.p0("ReactInstance.initialize"));
        MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.INSTANCE;
        ReactQueueConfigurationImpl create = ReactQueueConfigurationImpl.INSTANCE.create(new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), k82Var);
        this.e = create;
        wg0.a("ReactInstance", "Calling initializeMessageQueueThreads()");
        zjVar.initializeMessageQueueThreads(create);
        MessageQueueThread jSQueueThread = create.getJSQueueThread();
        MessageQueueThread nativeModulesQueueThread = create.getNativeModulesQueueThread();
        jj1 jj1Var = jj1.i;
        if (v62.f == null) {
            v62.f = new v62(jj1Var);
        }
        k60Var.p();
        JSTimerExecutor jSTimerExecutor = new JSTimerExecutor();
        v62 v62Var = v62.f;
        if (v62Var == null) {
            w82.r("ReactChoreographer needs to be initialized.");
            throw null;
        }
        JavaTimerManager javaTimerManager = new JavaTimerManager(zjVar, jSTimerExecutor, v62Var, k60Var);
        this.c = javaTimerManager;
        this.mHybridData = initHybrid(hg0Var.f, jSQueueThread, nativeModulesQueueThread, javaTimerManager, jSTimerExecutor, new h92(this, k82Var), null, InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.g = new JavaScriptContextHolder(getJavaScriptContext());
        Trace.beginSection(f00.p0("ReactInstance.initialize#initTurboModules"));
        ArrayList arrayList = new ArrayList();
        final ReactHostImpl reactHostImpl = zjVar.a;
        arrayList.add(new px(reactHostImpl.f, new v10() { // from class: n82
            @Override // defpackage.v10
            public final void c() {
                AtomicInteger atomicInteger = ReactHostImpl.x;
                UiThreadUtil.assertOnUiThread();
                v10 v10Var = ReactHostImpl.this.q;
                if (v10Var != null) {
                    v10Var.c();
                }
            }
        }));
        arrayList.addAll(hg0Var.b);
        ka2 ka2Var = hg0Var.d;
        ka2Var.getClass();
        List G0 = us.G0(arrayList);
        ka2Var.a = G0;
        ArrayList arrayList2 = ((e30) ka2Var).b;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            at.W(arrayList3, (Iterable) ((Function1) it.next()).invoke(zjVar));
        }
        DefaultTurboModuleManagerDelegate defaultTurboModuleManagerDelegate = new DefaultTurboModuleManagerDelegate(zjVar, G0, arrayList3, null);
        RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.b = new TurboModuleManager(unbufferedRuntimeExecutor, defaultTurboModuleManagerDelegate, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        Trace.endSection();
        Trace.beginSection(f00.p0("ReactInstance.initialize#initFabric"));
        l lVar = new l(arrayList, this.a);
        this.d = lVar;
        ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new g92(this));
        if (ir0.d.useNativeViewConfigsInBridgelessMode()) {
            HashMap hashMap = new HashMap();
            UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new w82(1), new f92(this, hashMap), new f92(this, hashMap));
        }
        EventBeatManager eventBeatManager = new EventBeatManager();
        FabricUIManager fabricUIManager = new FabricUIManager(this.a, new md3(lVar), eventBeatManager);
        this.f = fabricUIManager;
        f73.H(this.a);
        new FabricUIManagerBinding().register(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory);
        fabricUIManager.initialize();
        Trace.endSection();
        Trace.endSection();
    }

    private final native long getJavaScriptContext();

    private final native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native RuntimeScheduler getRuntimeScheduler();

    private final native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int pressureLevel);

    private final native HybridData initHybrid(JSRuntimeFactory jsRuntimeFactory, MessageQueueThread jsMessageQueueThread, MessageQueueThread nativeModulesMessageQueueThread, JavaTimerManager timerManager, JSTimerExecutor jsTimerExecutor, ReactJsExceptionHandler jReactExceptionsManager, BindingsInstaller jBindingsInstaller, boolean isProfiling, ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(AssetManager assetManager, String assetURL);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(String fileName, String sourceURL);

    private final native void registerSegmentNative(int segmentId, String segmentPath);

    public final void c() {
        wg0.a("ReactInstance", "ReactInstance.destroy() is called.");
        this.e.destroy();
        this.b.invalidate();
        this.f.invalidate();
        JavaTimerManager javaTimerManager = this.c;
        javaTimerManager.getClass();
        WeakHashMap weakHashMap = zu0.e;
        ReactApplicationContext reactApplicationContext = javaTimerManager.h;
        n20.G(reactApplicationContext).a.remove(javaTimerManager);
        reactApplicationContext.removeLifecycleEventListener(javaTimerManager);
        javaTimerManager.a();
        if (javaTimerManager.u) {
            javaTimerManager.j.d(u62.l, javaTimerManager.r);
            javaTimerManager.u = false;
        }
        this.mHybridData.resetNative();
        this.g.clear();
    }

    public final native void callFunctionOnModule(String moduleName, String methodName, NativeArray args);

    public final NativeModule d(String str) {
        NativeModule module;
        str.getClass();
        synchronized (this.b) {
            module = this.b.getModule(str);
        }
        return module;
    }

    public final void e(int i) {
        try {
            handleMemoryPressureJs(i);
        } catch (NullPointerException unused) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    public final void f(int i, String str) {
        registerSegmentNative(i, str);
    }

    public final void g(wb2 wb2Var) {
        wb2Var.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = wb2Var.a;
        wg0.a("ReactInstance", "startSurface() is called with surface: " + surfaceHandlerBinding.getSurfaceId());
        Trace.beginSection(f00.p0("ReactInstance.startSurface"));
        xb2 xb2Var = (xb2) wb2Var.c.get();
        if (xb2Var == null) {
            w82.r("Starting surface without a view is not supported, use prerenderSurface instead.");
            return;
        }
        if (xb2Var.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new by0("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            xb2Var.setId(-1);
        }
        boolean isRunning = surfaceHandlerBinding.isRunning();
        FabricUIManager fabricUIManager = this.f;
        if (isRunning) {
            fabricUIManager.attachRootView(surfaceHandlerBinding, xb2Var);
        } else {
            fabricUIManager.startSurface(surfaceHandlerBinding, wb2Var.b, xb2Var);
        }
        Trace.endSection();
    }

    public final native RuntimeExecutor getBufferedRuntimeExecutor();

    public final native CallInvokerHolderImpl getJSCallInvokerHolder();

    public final void h(wb2 wb2Var) {
        wb2Var.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = wb2Var.a;
        wg0.a("ReactInstance", "stopSurface() is called with surface: " + surfaceHandlerBinding.getSurfaceId());
        this.f.stopSurface(surfaceHandlerBinding);
    }

    public final native void unregisterFromInspector();
}
