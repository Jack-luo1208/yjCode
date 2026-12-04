package com.swmansion.reanimated;

import android.os.SystemClock;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import defpackage.a21;
import defpackage.hu0;
import defpackage.me0;
import defpackage.ne0;
import defpackage.u62;
import defpackage.v62;
import defpackage.w82;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001TB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\bJ\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010\"\u001a\u00020\u0006H\u0000¢\u0006\u0004\b!\u0010\bJ\u000f\u0010$\u001a\u00020\u0019H\u0000¢\u0006\u0004\b#\u0010\u001bJ\u0015\u0010&\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b(\u0010\u0010J\u0015\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020%0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00110F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/swmansion/reanimated/NodesManager;", "Lne0;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "stopUpdatingOnAnimationFrame", "()V", "", "frameTimeNanos", "onAnimationFrame", "(J)V", "Lme0;", "event", "handleEvent", "(Lme0;)V", "Lcom/swmansion/reanimated/CopiedEvent;", "copiedEvent", "(Lcom/swmansion/reanimated/CopiedEvent;)V", "Lcom/swmansion/reanimated/NativeProxy;", "getNativeProxy", "()Lcom/swmansion/reanimated/NativeProxy;", "invalidate", "onHostPause", "", "isAnimationRunning", "()Z", "onHostResume", "startUpdatingOnAnimationFrame", "performOperations", "performNonLayoutOperations$react_native_reanimated_release", "performNonLayoutOperations", "performOperationsRespectingDrawPass$react_native_reanimated_release", "performOperationsRespectingDrawPass", "isInDrawPass$react_native_reanimated_release", "isInDrawPass", "Lcom/swmansion/reanimated/NodesManager$OnAnimationFrame;", "postOnAnimation", "(Lcom/swmansion/reanimated/NodesManager$OnAnimationFrame;)V", "onEventDispatch", "Lcom/swmansion/reanimated/nativeProxy/EventHandler;", "handler", "registerEventHandler", "(Lcom/swmansion/reanimated/nativeProxy/EventHandler;)V", "slowAnimationsEnabled", "", "animationsDragFactor", "enableSlowAnimations", "(ZI)V", "mFirstUptime", "J", "mSlowAnimationsEnabled", "Z", "mAnimationsDragFactor", "I", "Lv62;", "mReactChoreographer", "Lv62;", "Lhu0;", "mChoreographerCallback", "Lhu0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mCallbackPosted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mCustomEventHandler", "Lcom/swmansion/reanimated/nativeProxy/EventHandler;", "", "mFrameCallbacks", "Ljava/util/List;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "mEventQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "", "lastFrameTimeMs", "D", "Lcom/facebook/react/fabric/FabricUIManager;", "mFabricUIManager", "Lcom/facebook/react/fabric/FabricUIManager;", "Lcom/swmansion/reanimated/DrawPassDetector;", "mDrawPassDetector", "Lcom/swmansion/reanimated/DrawPassDetector;", "mNativeProxy", "Lcom/swmansion/reanimated/NativeProxy;", "OnAnimationFrame", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NodesManager implements ne0 {
    private double lastFrameTimeMs;
    private int mAnimationsDragFactor;
    private final AtomicBoolean mCallbackPosted;
    private final hu0 mChoreographerCallback;
    private EventHandler mCustomEventHandler;
    private final DrawPassDetector mDrawPassDetector;
    private final ConcurrentLinkedQueue<CopiedEvent> mEventQueue;
    private final FabricUIManager mFabricUIManager;
    private long mFirstUptime;
    private List<OnAnimationFrame> mFrameCallbacks;
    private NativeProxy mNativeProxy;
    private final v62 mReactChoreographer;
    private boolean mSlowAnimationsEnabled;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/swmansion/reanimated/NodesManager$OnAnimationFrame;", "", "onAnimationFrame", "", "timestampMs", "", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnAnimationFrame {
        void onAnimationFrame(double timestampMs);
    }

    public NodesManager(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        this.mFirstUptime = SystemClock.uptimeMillis();
        this.mCallbackPosted = new AtomicBoolean();
        this.mFrameCallbacks = new ArrayList();
        this.mEventQueue = new ConcurrentLinkedQueue<>();
        UIManager E = a21.E(reactApplicationContext);
        E.getClass();
        FabricUIManager fabricUIManager = (FabricUIManager) E;
        this.mFabricUIManager = fabricUIManager;
        reactApplicationContext.assertOnJSQueueThread();
        this.mDrawPassDetector = new DrawPassDetector(reactApplicationContext);
        v62 v62Var = v62.f;
        if (v62Var == null) {
            w82.r("ReactChoreographer needs to be initialized.");
            throw null;
        }
        this.mReactChoreographer = v62Var;
        this.mChoreographerCallback = new hu0(reactApplicationContext) { // from class: com.swmansion.reanimated.NodesManager.1
            @Override // defpackage.hu0
            public void doFrameGuarded(long frameTimeNanos) {
                this.onAnimationFrame(frameTimeNanos);
            }
        };
        this.mNativeProxy = new NativeProxy(reactApplicationContext, this);
        fabricUIManager.getEventDispatcher().b(this);
    }

    private final void handleEvent(CopiedEvent copiedEvent) {
        EventHandler eventHandler = this.mCustomEventHandler;
        if (eventHandler != null) {
            eventHandler.handle$react_native_reanimated_release(copiedEvent.getEventName(), copiedEvent.getTargetTag(), copiedEvent.getPayload());
        }
    }

    private final void handleEvent(me0 event) {
        EventHandler eventHandler = this.mCustomEventHandler;
        if (eventHandler != null) {
            event.c(eventHandler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAnimationFrame(long frameTimeNanos) {
        UiThreadUtil.assertOnUiThread();
        this.mDrawPassDetector.initialize();
        double d = frameTimeNanos / 1000000.0d;
        if (this.mSlowAnimationsEnabled) {
            long j = this.mFirstUptime;
            d = ((d - j) / this.mAnimationsDragFactor) + j;
        }
        if (d > this.lastFrameTimeMs) {
            this.lastFrameTimeMs = d;
            while (!this.mEventQueue.isEmpty()) {
                CopiedEvent poll = this.mEventQueue.poll();
                poll.getClass();
                handleEvent(poll);
            }
            if (!this.mFrameCallbacks.isEmpty()) {
                List<OnAnimationFrame> list = this.mFrameCallbacks;
                this.mFrameCallbacks = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).onAnimationFrame(d);
                }
            }
            performOperations();
        }
        this.mCallbackPosted.set(false);
        if (this.mFrameCallbacks.isEmpty() && this.mEventQueue.isEmpty()) {
            return;
        }
        startUpdatingOnAnimationFrame();
    }

    private final void stopUpdatingOnAnimationFrame() {
        if (this.mCallbackPosted.getAndSet(false)) {
            this.mReactChoreographer.d(u62.j, this.mChoreographerCallback);
        }
    }

    public final void enableSlowAnimations(boolean slowAnimationsEnabled, int animationsDragFactor) {
        this.mSlowAnimationsEnabled = slowAnimationsEnabled;
        this.mAnimationsDragFactor = animationsDragFactor;
        if (slowAnimationsEnabled) {
            this.mFirstUptime = SystemClock.uptimeMillis();
        }
    }

    /* renamed from: getNativeProxy, reason: from getter */
    public final NativeProxy getMNativeProxy() {
        return this.mNativeProxy;
    }

    public final void invalidate() {
        NativeProxy nativeProxy = this.mNativeProxy;
        if (nativeProxy != null) {
            nativeProxy.invalidate();
            this.mNativeProxy = null;
        }
        this.mDrawPassDetector.invalidate();
        this.mFabricUIManager.getEventDispatcher().d(this);
    }

    public final boolean isAnimationRunning() {
        return this.mCallbackPosted.get();
    }

    public final boolean isInDrawPass$react_native_reanimated_release() {
        return this.mDrawPassDetector.getMIsInDrawPass();
    }

    @Override // defpackage.ne0
    public void onEventDispatch(me0 event) {
        event.getClass();
        NativeProxy nativeProxy = this.mNativeProxy;
        if (nativeProxy == null) {
            return;
        }
        if (UiThreadUtil.isOnUiThread()) {
            this.mDrawPassDetector.initialize();
            handleEvent(event);
            performOperationsRespectingDrawPass$react_native_reanimated_release();
        } else {
            if (nativeProxy.isAnyHandlerWaitingForEvent(EventNamesKt.resolveCustomEventName(event.i()), event.b)) {
                this.mEventQueue.offer(new CopiedEvent(event));
            }
            startUpdatingOnAnimationFrame();
        }
    }

    public final void onHostPause() {
        if (this.mCallbackPosted.get()) {
            stopUpdatingOnAnimationFrame();
            this.mCallbackPosted.set(true);
        }
    }

    public final void onHostResume() {
        if (this.mCallbackPosted.getAndSet(false)) {
            startUpdatingOnAnimationFrame();
        }
    }

    public final void performNonLayoutOperations$react_native_reanimated_release() {
        UiThreadUtil.assertOnUiThread();
        NativeProxy nativeProxy = this.mNativeProxy;
        if (nativeProxy != null) {
            nativeProxy.performNonLayoutOperations();
        }
    }

    public final void performOperations() {
        UiThreadUtil.assertOnUiThread();
        NativeProxy nativeProxy = this.mNativeProxy;
        if (nativeProxy != null) {
            nativeProxy.performOperations();
        }
    }

    public final void performOperationsRespectingDrawPass$react_native_reanimated_release() {
        this.mDrawPassDetector.initialize();
        if (!isInDrawPass$react_native_reanimated_release()) {
            performOperations();
        } else {
            performNonLayoutOperations$react_native_reanimated_release();
            startUpdatingOnAnimationFrame();
        }
    }

    public final void postOnAnimation(OnAnimationFrame onAnimationFrame) {
        onAnimationFrame.getClass();
        this.mFrameCallbacks.add(onAnimationFrame);
        startUpdatingOnAnimationFrame();
    }

    public final void registerEventHandler(EventHandler handler) {
        handler.getClass();
        this.mCustomEventHandler = handler;
    }

    public final void startUpdatingOnAnimationFrame() {
        if (this.mCallbackPosted.getAndSet(true)) {
            return;
        }
        this.mReactChoreographer.b(u62.j, this.mChoreographerCallback);
    }
}
