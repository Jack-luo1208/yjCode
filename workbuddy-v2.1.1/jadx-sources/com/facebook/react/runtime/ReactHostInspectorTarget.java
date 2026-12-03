package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.soloader.SoLoader;
import defpackage.p4;
import defpackage.t5;
import defpackage.w82;
import defpackage.ww1;
import defpackage.x82;
import defpackage.xw1;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0006\b\u0001\u0018\u0000 42\u00020\u0001:\u000256B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086 ¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0086 ¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013H\u0096 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086 ¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\rJ\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\rJ\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\rJ\r\u0010-\u001a\u00020\u000e¢\u0006\u0004\b-\u0010\u0010R\u001a\u0010.\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b.\u0010/\u0012\u0004\b0\u0010\rR\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\"018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "Ljava/io/Closeable;", "Lcom/facebook/react/runtime/ReactHostImpl;", "reactHostImpl", "<init>", "(Lcom/facebook/react/runtime/ReactHostImpl;)V", "Ljava/util/concurrent/Executor;", "executor", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/util/concurrent/Executor;)Lcom/facebook/jni/HybridData;", "", "sendDebuggerResumeCommand", "()V", "", "startBackgroundTrace", "()Z", "stopAndMaybeEmitBackgroundTrace", "stopTracing", "Lcom/facebook/react/devsupport/inspector/TracingState;", "getTracingState", "()Lcom/facebook/react/devsupport/inspector/TracingState;", "Lcom/facebook/react/devsupport/inspector/TracingStateListener;", "listener", "", "registerTracingStateListener", "(Lcom/facebook/react/devsupport/inspector/TracingStateListener;)J", "subscriptionId", "unregisterTracingStateListener", "(J)V", "Lcom/facebook/react/devsupport/inspector/FrameTimingSequence;", "frameTimingSequence", "recordFrameTimings", "(Lcom/facebook/react/devsupport/inspector/FrameTimingSequence;)V", "Lxw1;", "addPerfMonitorListener", "(Lxw1;)V", "pauseAndAnalyzeBackgroundTrace", "resumeBackgroundTrace", "stopBackgroundTrace", "", "name", "handleNativePerfIssueAdded", "(Ljava/lang/String;)V", "close", "isValid", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "", "perfMonitorListeners", "Ljava/util/Set;", "Companion", "x82", "p4", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReactHostInspectorTarget implements Closeable {
    private static final x82 Companion = new x82();
    private final HybridData mHybridData;
    private final Set<xw1> perfMonitorListeners;

    static {
        SoLoader.m("rninstance");
    }

    public ReactHostInspectorTarget(ReactHostImpl reactHostImpl) {
        reactHostImpl.getClass();
        this.mHybridData = initHybrid(reactHostImpl, new p4(4));
        this.perfMonitorListeners = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPerfMonitorListener$lambda$0(xw1 xw1Var, TracingState tracingState, boolean z) {
        tracingState.getClass();
        ((ww1) xw1Var).a(tracingState);
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(ReactHostImpl reactHostImpl, Executor executor);

    public void addPerfMonitorListener(xw1 listener) {
        listener.getClass();
        this.perfMonitorListeners.add(listener);
        registerTracingStateListener(new w82(listener));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mHybridData.resetNative();
    }

    public native TracingState getTracingState();

    public final void handleNativePerfIssueAdded(String name) {
        name.getClass();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        if (it.hasNext()) {
            ww1 ww1Var = (ww1) ((xw1) it.next());
            ww1Var.getClass();
            ww1Var.a++;
            UiThreadUtil.runOnUiThread(new t5(3, ww1Var));
            new t5(4, ww1Var);
            throw null;
        }
    }

    public final boolean isValid() {
        return this.mHybridData.isValid();
    }

    public boolean pauseAndAnalyzeBackgroundTrace() {
        return stopAndMaybeEmitBackgroundTrace();
    }

    public final native void recordFrameTimings(FrameTimingSequence frameTimingSequence);

    public final native long registerTracingStateListener(TracingStateListener listener);

    public void resumeBackgroundTrace() {
        startBackgroundTrace();
    }

    public final native void sendDebuggerResumeCommand();

    public final native boolean startBackgroundTrace();

    public final native boolean stopAndMaybeEmitBackgroundTrace();

    public void stopBackgroundTrace() {
        stopTracing();
    }

    public final native void stopTracing();

    public final native void unregisterTracingStateListener(long subscriptionId);
}
