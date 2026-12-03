package com.swmansion.worklets;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.soloader.SoLoader;
import com.swmansion.worklets.networking.Networking;
import com.swmansion.worklets.runloop.AnimationFrameCallback;
import com.swmansion.worklets.runloop.AnimationFrameQueue;
import defpackage.av0;
import defpackage.n20;
import defpackage.pi3;
import defpackage.t92;
import defpackage.w82;
import defpackage.zu0;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001LB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0013H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0013H\u0082 ¢\u0006\u0004\b\u0017\u0010\u0015J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0082 ¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0013H\u0082 ¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0013H\u0082 ¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0011\u0010 \u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0018H\u0017¢\u0006\u0004\b&\u0010#J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0018H\u0007¢\u0006\u0004\b+\u0010#J\u000f\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0013¢\u0006\u0004\b/\u0010\u0015J\u000f\u00100\u001a\u00020\u0018H\u0017¢\u0006\u0004\b0\u0010#J\u000f\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u0010\u0015J\u000f\u00102\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u0010\u0015J\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u0010\u0015J\u000f\u00104\u001a\u00020\u0013H\u0016¢\u0006\u0004\b4\u0010\u0015J\u000f\u00105\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u0010\u0015J\u0017\u00108\u001a\u00020\u00132\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00132\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109R\u001e\u0010;\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b;\u0010<\u0012\u0004\b=\u0010\u0015R\u0014\u0010>\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010F¨\u0006M"}, d2 = {"Lcom/swmansion/worklets/WorkletsModule;", "Lcom/swmansion/worklets/NativeWorkletsModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lav0;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "jsContext", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "jsCallInvokerHolder", "Lcom/swmansion/worklets/AndroidUIScheduler;", "androidUIScheduler", "Lcom/swmansion/worklets/networking/Networking;", "networking", "Lcom/facebook/jni/HybridData;", "initHybrid", "(JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;Lcom/swmansion/worklets/AndroidUIScheduler;Lcom/swmansion/worklets/networking/Networking;)Lcom/facebook/jni/HybridData;", "", "prepareProxyCpp", "()V", "beginBundleModeAOTCpp", "prepareBundleModeAOTCpp", "", "bundleModeEnabled", "installTurboModuleCpp", "(Z)V", "invalidateCpp", "startCpp", "updateAnimationFrameQueue", "createHybrid", "getHybridData", "()Lcom/facebook/jni/HybridData;", "prepareBundleMode", "()Z", "installTurboModule", "(Z)Z", "start", "Lcom/swmansion/worklets/runloop/AnimationFrameCallback;", "animationFrameCallback", "requestAnimationFrame", "(Lcom/swmansion/worklets/runloop/AnimationFrameCallback;)V", "isOnJSQueueThread", "Lcom/swmansion/worklets/ScriptBufferWrapper;", "createScriptBufferWrapper", "()Lcom/swmansion/worklets/ScriptBufferWrapper;", "toggleSlowAnimations", "toggleSlowAnimationsOnUIRuntime", "initialize", "invalidate", "onHostResume", "onHostPause", "onHostDestroy", "", "taskId", "onHeadlessJsTaskStart", "(I)V", "onHeadlessJsTaskFinish", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "mAndroidUIScheduler", "Lcom/swmansion/worklets/AndroidUIScheduler;", "Lcom/swmansion/worklets/runloop/AnimationFrameQueue;", "mAnimationFrameQueue", "Lcom/swmansion/worklets/runloop/AnimationFrameQueue;", "mNetworking", "Lcom/swmansion/worklets/networking/Networking;", "mSlowAnimationsEnabled", "Z", "mHostResumed", "", "mInvalidationLock", "Ljava/lang/Object;", "mInvalidated", "Companion", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "WorkletsModule", needsEagerInit = true)
/* loaded from: classes.dex */
public final class WorkletsModule extends NativeWorkletsModuleSpec implements LifecycleEventListener, av0 {
    public static final String NAME = "WorkletsModule";
    private final AndroidUIScheduler mAndroidUIScheduler;
    private final AnimationFrameQueue mAnimationFrameQueue;
    private boolean mHostResumed;
    private HybridData mHybridData;
    private boolean mInvalidated;
    private final Object mInvalidationLock;
    private final Networking mNetworking;
    private boolean mSlowAnimationsEnabled;

    static {
        SoLoader.m("worklets");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkletsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.mAndroidUIScheduler = new AndroidUIScheduler(reactApplicationContext);
        this.mAnimationFrameQueue = new AnimationFrameQueue(reactApplicationContext);
        this.mNetworking = new Networking();
        this.mInvalidationLock = new Object();
    }

    private final native void beginBundleModeAOTCpp();

    private final void createHybrid() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        JavaScriptContextHolder javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder();
        if (javaScriptContextHolder == null) {
            w82.r("[Worklets] JavaScript context is not available yet.");
            return;
        }
        long context = javaScriptContextHolder.getContext();
        CallInvokerHolder jSCallInvokerHolder = reactApplicationContext.getJSCallInvokerHolder();
        jSCallInvokerHolder.getClass();
        this.mHybridData = initHybrid(context, (CallInvokerHolderImpl) jSCallInvokerHolder, this.mAndroidUIScheduler, this.mNetworking);
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(long jsContext, CallInvokerHolderImpl jsCallInvokerHolder, AndroidUIScheduler androidUIScheduler, Networking networking);

    private final native void installTurboModuleCpp(boolean bundleModeEnabled);

    private final native void invalidateCpp();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void prepareBundleModeAOTCpp();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void prepareProxyCpp();

    private final native void startCpp();

    private final void updateAnimationFrameQueue() {
        synchronized (this.mInvalidationLock) {
            try {
                if (this.mInvalidated) {
                    return;
                }
                WeakHashMap weakHashMap = zu0.e;
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                reactApplicationContext.getClass();
                boolean isEmpty = n20.G(reactApplicationContext).b.isEmpty();
                if (!this.mHostResumed && isEmpty) {
                    this.mAnimationFrameQueue.pause();
                }
                this.mAnimationFrameQueue.resume();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ScriptBufferWrapper createScriptBufferWrapper() {
        String sourceURL = getReactApplicationContext().getSourceURL();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        return new ScriptBufferWrapper(sourceURL, reactApplicationContext);
    }

    /* renamed from: getHybridData, reason: from getter */
    public final HybridData getMHybridData() {
        return this.mHybridData;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        getReactApplicationContext().addLifecycleEventListener(this);
        WeakHashMap weakHashMap = zu0.e;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        n20.G(reactApplicationContext).a(this);
        createHybrid();
        new Thread(new pi3(this, 0), "WorkletsProxyPrepare").start();
    }

    @Override // com.swmansion.worklets.NativeWorkletsModuleSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public boolean installTurboModule(boolean bundleModeEnabled) {
        getReactApplicationContext().assertOnJSQueueThread();
        installTurboModuleCpp(bundleModeEnabled);
        return true;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        synchronized (this.mInvalidationLock) {
            if (this.mInvalidated) {
                return;
            }
            this.mInvalidated = true;
            getReactApplicationContext().removeLifecycleEventListener(this);
            WeakHashMap weakHashMap = zu0.e;
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            reactApplicationContext.getClass();
            n20.G(reactApplicationContext).a.remove(this);
            this.mAnimationFrameQueue.invalidate();
            HybridData hybridData = this.mHybridData;
            if (hybridData != null && hybridData.isValid()) {
                invalidateCpp();
            }
            this.mAndroidUIScheduler.deactivate();
        }
    }

    public final boolean isOnJSQueueThread() {
        return getReactApplicationContext().isOnJSQueueThread();
    }

    @Override // defpackage.av0
    public void onHeadlessJsTaskFinish(int taskId) {
        updateAnimationFrameQueue();
    }

    @Override // defpackage.av0
    public void onHeadlessJsTaskStart(int taskId) {
        updateAnimationFrameQueue();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.mHostResumed = false;
        updateAnimationFrameQueue();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mHostResumed = true;
        updateAnimationFrameQueue();
    }

    @Override // com.swmansion.worklets.NativeWorkletsModuleSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public boolean prepareBundleMode() {
        getReactApplicationContext().assertOnJSQueueThread();
        beginBundleModeAOTCpp();
        new Thread(new pi3(this, 1), "WorkletsBundleModePrepare").start();
        return true;
    }

    public final void requestAnimationFrame(AnimationFrameCallback animationFrameCallback) {
        animationFrameCallback.getClass();
        this.mAnimationFrameQueue.requestAnimationFrame(animationFrameCallback);
    }

    @Override // com.swmansion.worklets.NativeWorkletsModuleSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public boolean start() {
        getReactApplicationContext().assertOnJSQueueThread();
        startCpp();
        return true;
    }

    public final void toggleSlowAnimations() {
        boolean z = !this.mSlowAnimationsEnabled;
        this.mSlowAnimationsEnabled = z;
        this.mAnimationFrameQueue.enableSlowAnimations(z, 10);
    }

    @Override // com.swmansion.worklets.NativeWorkletsModuleSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public boolean toggleSlowAnimationsOnUIRuntime() {
        toggleSlowAnimations();
        return this.mSlowAnimationsEnabled;
    }
}
