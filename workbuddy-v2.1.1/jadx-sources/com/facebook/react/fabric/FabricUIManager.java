package com.facebook.react.fabric;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.DevToolsReactPerfLogger;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.fabric.internal.interop.InteropUIBlockListener;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.facebook.react.fabric.mounting.LayoutMetricsConversions;
import com.facebook.react.fabric.mounting.MountItemDispatcher;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.fabric.mounting.mountitems.BatchMountItem;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItemFactory;
import com.facebook.react.fabric.mounting.mountitems.PrefetchResourcesMountItem;
import com.facebook.react.fabric.mounting.mountitems.PullTransactionMountItem;
import com.facebook.react.fabric.mounting.mountitems.SynchronousMountItem;
import com.facebook.react.internal.interop.InteropEventEmitter;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.PreparedLayout;
import defpackage.bh0;
import defpackage.by0;
import defpackage.ch0;
import defpackage.d23;
import defpackage.ek1;
import defpackage.f73;
import defpackage.hu0;
import defpackage.ij;
import defpackage.ir0;
import defpackage.j23;
import defpackage.jd3;
import defpackage.jo0;
import defpackage.js1;
import defpackage.jv1;
import defpackage.kd3;
import defpackage.kg;
import defpackage.kj3;
import defpackage.m01;
import defpackage.m23;
import defpackage.m83;
import defpackage.mc3;
import defpackage.md3;
import defpackage.mx2;
import defpackage.rz2;
import defpackage.st2;
import defpackage.tc3;
import defpackage.u62;
import defpackage.v23;
import defpackage.v62;
import defpackage.v92;
import defpackage.va2;
import defpackage.vc2;
import defpackage.w82;
import defpackage.wa2;
import defpackage.wg0;
import defpackage.wh3;
import defpackage.wu1;
import defpackage.x4;
import defpackage.ya;
import defpackage.yz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class FabricUIManager implements UIManager, LifecycleEventListener, UIBlockViewResolver, rz2 {
    private static final DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener FABRIC_PERF_LOGGER = new ch0();
    public static final boolean IS_DEVELOPMENT_ENVIRONMENT = false;
    public static final String TAG = "FabricUIManager";
    private final kg mBatchEventDispatchedListener;
    private FabricUIManagerBinding mBinding;
    public DevToolsReactPerfLogger mDevToolsReactPerfLogger;
    private final DispatchUIFrameCallback mDispatchUIFrameCallback;
    private final bh0 mEventDispatcher;
    private InteropUIBlockListener mInteropUIBlockListener;
    private final MountItemDispatcher mMountItemDispatcher;
    private final MountingManager.MountItemExecutor mMountItemExecutor;
    private final MountingManager mMountingManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final md3 mViewManagerRegistry;
    private ViewTransitionSnapshotManager mViewTransitionSnapshotManager;
    private final d23 mTextEffectRegistry = new d23();
    private final List<UIManagerListener> mListeners = new CopyOnWriteArrayList();
    private boolean mMountNotificationScheduled = false;
    private List<Integer> mSurfaceIdsWithPendingMountNotification = new ArrayList();
    private final Set<SynchronousEvent> mSynchronousEvents = new HashSet();
    private final ConcurrentLinkedQueue<Integer> mPendingReactRevisionMerges = new ConcurrentLinkedQueue<>();
    private volatile boolean mDestroyed = false;
    private boolean mDriveCxxAnimations = false;
    private long mDispatchViewUpdatesTime = 0;
    private long mCommitStartTime = 0;
    private long mLayoutTime = 0;
    private long mFinishTransactionTime = 0;
    private long mFinishTransactionCPPTime = 0;
    private int mCurrentSynchronousCommitNumber = 10000;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    public class DispatchUIFrameCallback extends hu0 {
        private volatile boolean mIsMountingEnabled;
        private boolean mIsScheduled;
        private boolean mShouldSchedule;

        public /* synthetic */ DispatchUIFrameCallback(FabricUIManager fabricUIManager, ReactApplicationContext reactApplicationContext) {
            this((ReactContext) reactApplicationContext);
        }

        private DispatchUIFrameCallback(ReactContext reactContext) {
            super(reactContext);
            this.mIsMountingEnabled = true;
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        private void schedule() {
            if (this.mIsScheduled || !this.mShouldSchedule) {
                return;
            }
            this.mIsScheduled = true;
            v62 v62Var = v62.f;
            if (v62Var != null) {
                v62Var.b(u62.i, this);
            } else {
                w82.r("ReactChoreographer needs to be initialized.");
            }
        }

        @Override // defpackage.hu0
        public void doFrameGuarded(long j) {
            FabricUIManagerBinding fabricUIManagerBinding;
            this.mIsScheduled = false;
            if (!this.mIsMountingEnabled) {
                wg0.t(FabricUIManager.TAG, "Not flushing pending UI operations: exception was previously thrown");
                return;
            }
            if (FabricUIManager.this.mDestroyed) {
                wg0.t(FabricUIManager.TAG, "Not flushing pending UI operations: FabricUIManager is destroyed");
                return;
            }
            if (ir0.d.enableFabricCommitBranching() && (fabricUIManagerBinding = FabricUIManager.this.mBinding) != null) {
                while (true) {
                    Integer num = (Integer) FabricUIManager.this.mPendingReactRevisionMerges.poll();
                    if (num == null) {
                        break;
                    } else {
                        fabricUIManagerBinding.mergeReactRevision(num.intValue());
                    }
                }
            }
            if ((FabricUIManager.this.mDriveCxxAnimations || ir0.d.cxxNativeAnimatedEnabled()) && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.driveCxxAnimations();
            }
            v92 v92Var = ir0.d;
            if (!v92Var.disableViewPreallocationAndroid() && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.drainPreallocateViewsQueue();
            }
            try {
                try {
                    FabricUIManager.this.mMountItemDispatcher.dispatchPreMountItems(j);
                    FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                    schedule();
                    if (v92Var.useSharedAnimatedBackend() && FabricUIManager.this.mBinding != null) {
                        FabricUIManager.this.mBinding.driveAnimationBackend(j);
                    }
                    FabricUIManager.this.mSynchronousEvents.clear();
                } catch (Exception e) {
                    wg0.h(FabricUIManager.TAG, "Exception thrown when executing UIFrameGuarded", e);
                    this.mIsMountingEnabled = false;
                    throw e;
                }
            } catch (Throwable th) {
                schedule();
                throw th;
            }
        }

        public void pause() {
            v62 v62Var = v62.f;
            if (v62Var == null) {
                w82.r("ReactChoreographer needs to be initialized.");
                return;
            }
            v62Var.d(u62.i, this);
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        public void resume() {
            this.mShouldSchedule = true;
            schedule();
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    public class MountItemDispatchListener implements MountItemDispatcher.ItemDispatchListener {
        private MountItemDispatchListener() {
        }

        public /* synthetic */ MountItemDispatchListener(FabricUIManager fabricUIManager, int i) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$didMountItems$0() {
            FabricUIManager.this.mMountNotificationScheduled = false;
            List list = FabricUIManager.this.mSurfaceIdsWithPendingMountNotification;
            FabricUIManager.this.mSurfaceIdsWithPendingMountNotification = new ArrayList();
            FabricUIManagerBinding fabricUIManagerBinding = FabricUIManager.this.mBinding;
            if (fabricUIManagerBinding == null || FabricUIManager.this.mDestroyed) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fabricUIManagerBinding.reportMount(((Integer) it.next()).intValue());
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didDispatchMountItems() {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didDispatchMountItems(FabricUIManager.this);
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didMountItems(List<? extends MountItem> list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didMountItems(FabricUIManager.this);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            for (MountItem mountItem : list) {
                if (mountItem != null && mountItem.getSurfaceId() != -1 && !FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.contains(Integer.valueOf(mountItem.getSurfaceId()))) {
                    FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.add(Integer.valueOf(mountItem.getSurfaceId()));
                }
            }
            if (FabricUIManager.this.mMountNotificationScheduled || FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.isEmpty()) {
                return;
            }
            FabricUIManager.this.mMountNotificationScheduled = true;
            UiThreadUtil.getUiThreadHandler().postAtFrontOfQueue(new Runnable() { // from class: com.facebook.react.fabric.a
                @Override // java.lang.Runnable
                public final void run() {
                    FabricUIManager.MountItemDispatchListener.this.lambda$didMountItems$0();
                }
            });
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void willMountItems(List<? extends MountItem> list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).willMountItems(FabricUIManager.this);
            }
        }
    }

    static {
        FabricSoLoader.staticInit();
    }

    public FabricUIManager(ReactApplicationContext reactApplicationContext, md3 md3Var, kg kgVar) {
        MountingManager.MountItemExecutor mountItemExecutor = new MountingManager.MountItemExecutor() { // from class: com.facebook.react.fabric.FabricUIManager.1
            @Override // com.facebook.react.fabric.mounting.MountingManager.MountItemExecutor
            public void executeItems(Queue<MountItem> queue) {
                FabricUIManager.this.mMountItemDispatcher.dispatchMountItems(queue);
            }
        };
        this.mMountItemExecutor = mountItemExecutor;
        this.mDispatchUIFrameCallback = new DispatchUIFrameCallback(this, reactApplicationContext);
        this.mReactApplicationContext = reactApplicationContext;
        MountingManager mountingManager = new MountingManager(md3Var, mountItemExecutor);
        this.mMountingManager = mountingManager;
        this.mMountItemDispatcher = new MountItemDispatcher(mountingManager, new MountItemDispatchListener(this, 0));
        this.mEventDispatcher = new bh0(reactApplicationContext, new FabricEventEmitter(this));
        this.mBatchEventDispatchedListener = kgVar;
        reactApplicationContext.addLifecycleEventListener(this);
        this.mViewManagerRegistry = md3Var;
        reactApplicationContext.registerComponentCallbacks(md3Var);
    }

    private void captureViewSnapshot(int i, int i2) {
        getViewTransitionSnapshotManager().captureViewSnapshot(i, i2);
    }

    private void clearPendingSnapshots() {
        getViewTransitionSnapshotManager().clearPendingSnapshots();
    }

    private MountItem createIntBufferBatchMountItem(int i, int[] iArr, Object[] objArr, int i2) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        return MountItemFactory.createIntBufferBatchMountItem(i, iArr, objArr, i2);
    }

    private void destroyUnmountedView(int i, int i2) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createDestroyViewMountItem(i, i2));
    }

    private long getEncodedScreenSizeWithoutVerticalInsets(int i) {
        Window window;
        View decorView;
        v23 context = this.mMountingManager.getSurfaceManagerEnforced(i, "getEncodedScreenSizeWithoutVerticalInsets").getContext();
        if (context == null) {
            wg0.v(TAG, "Couldn't get context from SurfaceMountingManager for surfaceId %d", Integer.valueOf(i));
            return 0L;
        }
        Activity currentActivity = context.a.getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            WeakHashMap weakHashMap = tc3.a;
            wh3 a = mc3.a(decorView);
            if (a != null) {
                m01 h = a.a.h(131);
                h.getClass();
                int i2 = h.b + h.d;
                if (f73.d != null) {
                    float b0 = jo0.b0(r4.widthPixels);
                    if (f73.d != null) {
                        return Float.floatToRawIntBits(jo0.b0(r3.heightPixels - i2)) | (Float.floatToRawIntBits(b0) << 32);
                    }
                    w82.r("Required value was null.");
                    return 0L;
                }
                w82.r("Required value was null.");
            }
        }
        return 0L;
    }

    private InteropUIBlockListener getInteropUIBlockListener() {
        if (this.mInteropUIBlockListener == null) {
            InteropUIBlockListener interopUIBlockListener = new InteropUIBlockListener();
            this.mInteropUIBlockListener = interopUIBlockListener;
            addUIManagerEventListener(interopUIBlockListener);
        }
        return this.mInteropUIBlockListener;
    }

    private synchronized ViewTransitionSnapshotManager getViewTransitionSnapshotManager() {
        try {
            if (this.mViewTransitionSnapshotManager == null) {
                this.mViewTransitionSnapshotManager = new ViewTransitionSnapshotManager(this, this.mMountingManager);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mViewTransitionSnapshotManager;
    }

    private boolean isOnMainThread() {
        return UiThreadUtil.isOnUiThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$0(DevToolsReactPerfLogger.FabricCommitPoint fabricCommitPoint) {
        long commitDuration = fabricCommitPoint.getCommitDuration();
        long layoutDuration = fabricCommitPoint.getLayoutDuration();
        long diffDuration = fabricCommitPoint.getDiffDuration();
        long transactionEndDuration = fabricCommitPoint.getTransactionEndDuration();
        long batchExecutionDuration = fabricCommitPoint.getBatchExecutionDuration();
        LongStreamingStats longStreamingStats = DevToolsReactPerfLogger.streamingCommitStats;
        longStreamingStats.add(commitDuration);
        LongStreamingStats longStreamingStats2 = DevToolsReactPerfLogger.streamingLayoutStats;
        longStreamingStats2.add(layoutDuration);
        LongStreamingStats longStreamingStats3 = DevToolsReactPerfLogger.streamingDiffStats;
        longStreamingStats3.add(diffDuration);
        LongStreamingStats longStreamingStats4 = DevToolsReactPerfLogger.streamingTransactionEndStats;
        longStreamingStats4.add(transactionEndDuration);
        LongStreamingStats longStreamingStats5 = DevToolsReactPerfLogger.streamingBatchExecutionStats;
        longStreamingStats5.add(batchExecutionDuration);
        String str = TAG;
        Object[] objArr = {Long.valueOf(fabricCommitPoint.getCommitNumber()), Long.valueOf(commitDuration), Double.valueOf(longStreamingStats.getAverage()), Double.valueOf(longStreamingStats.getMedian()), Long.valueOf(longStreamingStats.getMax()), Long.valueOf(layoutDuration), Double.valueOf(longStreamingStats2.getAverage()), Double.valueOf(longStreamingStats2.getMedian()), Long.valueOf(longStreamingStats2.getMax()), Long.valueOf(diffDuration), Double.valueOf(longStreamingStats3.getAverage()), Double.valueOf(longStreamingStats3.getMedian()), Long.valueOf(longStreamingStats3.getMax()), Long.valueOf(transactionEndDuration), Double.valueOf(longStreamingStats4.getAverage()), Double.valueOf(longStreamingStats4.getMedian()), Long.valueOf(longStreamingStats4.getMax()), Long.valueOf(batchExecutionDuration), Double.valueOf(longStreamingStats5.getAverage()), Double.valueOf(longStreamingStats5.getMedian()), Long.valueOf(longStreamingStats5.getMax())};
        wg0.a.getClass();
        if (js1.k(4)) {
            str.getClass();
            js1.n(str, 4, wg0.k("Statistics of Fabric commit #%d:\n - Total commit time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Layout time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Diffing time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - FinishTransaction (Diffing + JNI serialization): %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Mounting: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n", Arrays.copyOf(objArr, 21)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NativeArray measureLines(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2) {
        NativeModule a = this.mViewManagerRegistry.a("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int x = m83.x(this.mReactApplicationContext);
        float c0 = jo0.c0(f);
        float c02 = jo0.c0(f2);
        vc2 vc2Var = a instanceof vc2 ? (vc2) a : null;
        d23 d23Var = this.mTextEffectRegistry;
        yz yzVar = m23.a;
        assets.getClass();
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        kj3 kj3Var = kj3.i;
        Layout f3 = m23.f(assets, x, readableMapBuffer, readableMapBuffer2, c0, kj3Var, c02, kj3Var, vc2Var, d23Var);
        CharSequence text = f3.getText();
        text.getClass();
        DisplayMetrics D = f73.D();
        WritableArray createArray = Arguments.createArray();
        TextPaint textPaint = new TextPaint(f3.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        int i = 0;
        int i2 = 1;
        textPaint.getTextBounds("T", 0, 1, new Rect());
        float height = (r5.height() / 100.0f) / D.density;
        textPaint.getTextBounds("x", 0, 1, new Rect());
        float height2 = (r7.height() / 100.0f) / D.density;
        int lineCount = f3.getLineCount();
        while (i < lineCount) {
            float lineWidth = (text.length() <= 0 || text.charAt(f3.getLineEnd(i) - i2) != '\n') ? f3.getLineWidth(i) : f3.getLineMax(i);
            f3.getLineBounds(i, new Rect());
            WritableMap createMap = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
            readableMapBuilder.put("x", f3.getLineLeft(i) / D.density);
            readableMapBuilder.put("y", r11.top / D.density);
            readableMapBuilder.put("width", lineWidth / D.density);
            readableMapBuilder.put("height", r11.height() / D.density);
            readableMapBuilder.put("descender", f3.getLineDescent(i) / D.density);
            readableMapBuilder.put("ascender", (-f3.getLineAscent(i)) / D.density);
            readableMapBuilder.put("baseline", f3.getLineBaseline(i) / D.density);
            readableMapBuilder.put("capHeight", height);
            readableMapBuilder.put("xHeight", height2);
            readableMapBuilder.put("text", text.subSequence(f3.getLineStart(i), f3.getLineEnd(i)).toString());
            createArray.pushMap(createMap);
            i++;
            i2 = 1;
        }
        return (NativeArray) createArray;
    }

    private void preallocateView(int i, int i2, String str, Object obj, Object obj2, boolean z) {
        this.mMountItemDispatcher.addPreAllocateMountItem(MountItemFactory.createPreAllocateViewMountItem(i, i2, str, (ReadableMap) obj, (mx2) obj2, z));
    }

    private void scheduleMountItem(MountItem mountItem, int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, int i2, boolean z) {
        long uptimeMillis = SystemClock.uptimeMillis();
        boolean z2 = mountItem instanceof BatchMountItem;
        boolean z3 = true;
        if (z2) {
            z3 = !((BatchMountItem) mountItem).isBatchEmpty();
        } else if (mountItem == null) {
            z3 = false;
        }
        Iterator<UIManagerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().didScheduleMountItems(this);
        }
        if (z2) {
            this.mCommitStartTime = j;
            this.mLayoutTime = j5 - j4;
            this.mFinishTransactionCPPTime = j7 - j6;
            this.mFinishTransactionTime = uptimeMillis - j6;
            this.mDispatchViewUpdatesTime = SystemClock.uptimeMillis();
        }
        if (z3) {
            f73.j("MountItem is null", mountItem);
            if (!z) {
                this.mMountItemDispatcher.addMountItem(mountItem);
                if (UiThreadUtil.isOnUiThread()) {
                    new GuardedRunnable(this.mReactApplicationContext) { // from class: com.facebook.react.fabric.FabricUIManager.2
                        @Override // com.facebook.react.bridge.GuardedRunnable
                        public void runGuarded() {
                            FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                        }
                    }.run();
                }
            } else if (this.mMountingManager.isWaitingForViewAttach(mountItem.getSurfaceId())) {
                this.mMountItemDispatcher.addMountItem(mountItem);
            } else {
                mountItem.execute(this.mMountingManager);
            }
        }
        if (z2) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_START, null, i, j);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START, null, i, j6);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END, null, i, j7);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_START, null, i, j2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_END, null, i, j3);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_START, null, i, j4);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_END, null, i, j5);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES, null, i, j5, i2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_END, null, i);
        }
    }

    private void scheduleReactRevisionMerge(int i) {
        if (!UiThreadUtil.isOnUiThread()) {
            this.mPendingReactRevisionMerges.add(Integer.valueOf(i));
            return;
        }
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.mergeReactRevision(i);
        }
    }

    private void setViewSnapshot(int i, int i2, int i3) {
        getViewTransitionSnapshotManager().setViewSnapshot(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public <T extends View> int addRootView(T t, WritableMap writableMap) {
        String str = TAG;
        ReactSoftExceptionLogger.logSoftException(str, new by0("Do not call addRootView in Fabric; it is unsupported. Call startSurface instead."));
        va2 va2Var = (va2) t;
        int rootViewTag = va2Var.getRootViewTag();
        this.mMountingManager.startSurface(rootViewTag, new v23(this.mReactApplicationContext, t.getContext(), va2Var.getSurfaceID(), rootViewTag), t);
        String jSModuleName = va2Var.getJSModuleName();
        if (ir0.d.enableFabricLogs()) {
            wg0.c(str, "Starting surface for module: %s and reactTag: %d", jSModuleName, Integer.valueOf(rootViewTag));
        }
        f73.j("Binding in FabricUIManager is null", this.mBinding);
        this.mBinding.startSurface(rootViewTag, jSModuleName, (NativeMap) writableMap);
        return rootViewTag;
    }

    public void addUIBlock(UIBlock uIBlock) {
        if (ir0.d.useFabricInterop()) {
            getInteropUIBlockListener().addUIBlock(uIBlock);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.add(uIManagerListener);
    }

    public void attachRootView(SurfaceHandlerBinding surfaceHandlerBinding, View view) {
        this.mMountingManager.attachRootView(surfaceHandlerBinding.getSurfaceId(), view, new v23(this.mReactApplicationContext, view.getContext(), surfaceHandlerBinding.getModuleName(), surfaceHandlerBinding.getSurfaceId()));
        surfaceHandlerBinding.setMountable(true);
    }

    public void clearJSResponder() {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.4
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                mountingManager.clearJSResponder();
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return -1;
            }

            public String toString() {
                return "CLEAR_JS_RESPONDER";
            }
        });
    }

    public DispatchCommandMountItem createDispatchCommandMountItemForInterop(int i, int i2, String str, ReadableArray readableArray) {
        try {
            return MountItemFactory.createDispatchCommandMountItem(i, i2, Integer.parseInt(str), readableArray);
        } catch (NumberFormatException unused) {
            return MountItemFactory.createDispatchCommandMountItem(i, i2, str, readableArray);
        }
    }

    @Deprecated
    public void dispatchCommand(int i, int i2, int i3, ReadableArray readableArray) {
        this.mMountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(i, i2, i3, readableArray));
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, int i2, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    public void dispatchCommand(int i, int i2, String str, ReadableArray readableArray) {
        boolean useFabricInterop = ir0.d.useFabricInterop();
        MountItemDispatcher mountItemDispatcher = this.mMountItemDispatcher;
        if (useFabricInterop) {
            mountItemDispatcher.addViewCommandMountItem(createDispatchCommandMountItemForInterop(i, i2, str, readableArray));
        } else {
            mountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(i, i2, str, readableArray));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, String str, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    public void experimental_prefetchResources(int i, String str, ReadableMapBuffer readableMapBuffer) {
        this.mMountItemDispatcher.addMountItem(new PrefetchResourcesMountItem(i, str, readableMapBuffer));
    }

    public Integer findNextFocusableElement(int i, int i2, int i3) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return null;
        }
        int i4 = 1;
        if (i3 == 1) {
            i4 = 5;
        } else if (i3 == 2) {
            i4 = 4;
        } else if (i3 == 17) {
            i4 = 3;
        } else if (i3 != 33) {
            if (i3 == 66) {
                i4 = 2;
            } else {
                if (i3 != 130) {
                    return null;
                }
                i4 = 0;
            }
        }
        int findNextFocusableElement = fabricUIManagerBinding.findNextFocusableElement(i, i2, i4);
        if (findNextFocusableElement == -1) {
            return null;
        }
        return Integer.valueOf(findNextFocusableElement);
    }

    public Integer getColor(int i, String[] strArr) {
        v23 context = this.mMountingManager.getSurfaceManagerEnforced(i, "getColor").getContext();
        if (context == null) {
            return null;
        }
        for (String str : strArr) {
            Integer resolveResourcePath = ColorPropConverter.resolveResourcePath(context, str);
            if (resolveResourcePath != null) {
                return resolveResourcePath;
            }
        }
        return null;
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        HashMap hashMap = new HashMap();
        hashMap.put("CommitStartTime", Long.valueOf(this.mCommitStartTime));
        hashMap.put("LayoutTime", Long.valueOf(this.mLayoutTime));
        hashMap.put("DispatchViewUpdatesTime", Long.valueOf(this.mDispatchViewUpdatesTime));
        hashMap.put("RunStartTime", Long.valueOf(this.mMountItemDispatcher.getRunStartTime()));
        hashMap.put("BatchedExecutionTime", Long.valueOf(this.mMountItemDispatcher.getBatchedExecutionTime()));
        hashMap.put("FinishFabricTransactionTime", Long.valueOf(this.mFinishTransactionTime));
        hashMap.put("FinishFabricTransactionCPPTime", Long.valueOf(this.mFinishTransactionCPPTime));
        return hashMap;
    }

    public int[] getRelativeAncestorList(int i, int i2) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            return fabricUIManagerBinding.getRelativeAncestorList(i, i2);
        }
        return null;
    }

    public d23 getTextEffectRegistry() {
        return this.mTextEffectRegistry;
    }

    public boolean getThemeData(int i, float[] fArr) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        v23 context = surfaceManager != null ? surfaceManager.getContext() : null;
        if (context == null) {
            wg0.v(TAG, "Couldn't get context for surfaceId %d in getThemeData", Integer.valueOf(i));
            return false;
        }
        EditText editText = new EditText(context);
        WeakHashMap weakHashMap = tc3.a;
        float[] fArr2 = {jo0.b0(editText.getPaddingStart()), jo0.b0(editText.getPaddingEnd()), jo0.b0(editText.getPaddingTop()), jo0.b0(editText.getPaddingBottom())};
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[3];
        return true;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void initialize() {
        bh0 bh0Var = this.mEventDispatcher;
        kg kgVar = this.mBatchEventDispatchedListener;
        bh0Var.getClass();
        kgVar.getClass();
        bh0Var.k.add(kgVar);
        v92 v92Var = ir0.d;
        if (v92Var.enableFabricLogs()) {
            DevToolsReactPerfLogger devToolsReactPerfLogger = new DevToolsReactPerfLogger();
            this.mDevToolsReactPerfLogger = devToolsReactPerfLogger;
            devToolsReactPerfLogger.addDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.addFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (v92Var.useFabricInterop()) {
            this.mReactApplicationContext.internal_registerInteropModule(RCTEventEmitter.class, new InteropEventEmitter(this.mReactApplicationContext));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void invalidate() {
        ArrayList arrayList;
        String str = TAG;
        wg0.a.getClass();
        if (js1.k(4)) {
            str.getClass();
            js1.n(str, 4, "FabricUIManager.invalidate");
        }
        DevToolsReactPerfLogger devToolsReactPerfLogger = this.mDevToolsReactPerfLogger;
        if (devToolsReactPerfLogger != null) {
            devToolsReactPerfLogger.removeDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.removeFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (this.mDestroyed) {
            ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException("Cannot double-destroy FabricUIManager"));
            return;
        }
        this.mDestroyed = true;
        bh0 bh0Var = this.mEventDispatcher;
        kg kgVar = this.mBatchEventDispatchedListener;
        bh0Var.getClass();
        kgVar.getClass();
        bh0Var.k.remove(kgVar);
        bh0 bh0Var2 = this.mEventDispatcher;
        bh0Var2.getClass();
        UiThreadUtil.runOnUiThread(new x4(19, bh0Var2));
        this.mReactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        md3 md3Var = this.mViewManagerRegistry;
        synchronized (md3Var) {
            arrayList = new ArrayList(md3Var.h.values());
        }
        kd3 kd3Var = new kd3(arrayList, 0);
        if (UiThreadUtil.isOnUiThread()) {
            kd3Var.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new ek1(23, kd3Var));
        }
        this.mReactApplicationContext.removeLifecycleEventListener(this);
        onHostPause();
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.unregister();
        }
        this.mBinding = null;
        jd3.a();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i, int i2) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager != null) {
            surfaceManager.markActiveTouchForTag(i2);
        }
    }

    public long measure(int i, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, float f2, float f3, float f4) {
        ReactContext reactContext;
        if (i > 0) {
            SurfaceMountingManager surfaceManagerEnforced = this.mMountingManager.getSurfaceManagerEnforced(i, "measure");
            if (surfaceManagerEnforced.getIsStopped()) {
                return 0L;
            }
            reactContext = surfaceManagerEnforced.getContext();
            f73.j("Context in SurfaceMountingManager is null. surfaceId: " + i, reactContext);
        } else {
            reactContext = this.mReactApplicationContext;
        }
        return this.mMountingManager.measure(reactContext, str, readableMap, readableMap2, readableMap3, LayoutMetricsConversions.getYogaSize(f, f2), LayoutMetricsConversions.getYogaMeasureMode(f, f2), LayoutMetricsConversions.getYogaSize(f3, f4), LayoutMetricsConversions.getYogaMeasureMode(f3, f4), null);
    }

    public float[] measurePreparedLayout(PreparedLayout preparedLayout, float f, float f2, float f3, float f4) {
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        kj3 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        kj3 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        yz yzVar = m23.a;
        preparedLayout.getClass();
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        Layout layout = preparedLayout.a;
        CharSequence text = layout.getText();
        text.getClass();
        Spanned spanned = (Spanned) text;
        int c = m23.c(layout, preparedLayout.b);
        if (yogaMeasureMode != kj3.i) {
            yogaSize = layout.getWidth();
        }
        float b = m23.b(layout, yogaSize2, yogaMeasureMode2, c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf(jo0.b0(yogaSize)));
        arrayList.add(Float.valueOf(jo0.b0(b)));
        j23 j23Var = new j23();
        int i = 0;
        while (i < spanned.length()) {
            i = m23.p(layout, spanned, c, i, preparedLayout.c, j23Var);
            if (j23Var.a) {
                arrayList.add(Float.valueOf(jo0.b0(j23Var.b)));
                arrayList.add(Float.valueOf(jo0.b0(j23Var.c)));
                arrayList.add(Float.valueOf(jo0.b0(j23Var.d)));
                arrayList.add(Float.valueOf(jo0.b0(j23Var.e)));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            obj.getClass();
            fArr[i2] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    public long measureText(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2, float f3, float f4, float[] fArr) {
        NativeModule a = this.mViewManagerRegistry.a("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int x = m83.x(this.mReactApplicationContext);
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        kj3 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        kj3 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        vc2 vc2Var = a instanceof vc2 ? (vc2) a : null;
        d23 d23Var = this.mTextEffectRegistry;
        yz yzVar = m23.a;
        assets.getClass();
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        Layout f5 = m23.f(assets, x, readableMapBuffer, readableMapBuffer2, yogaSize, yogaMeasureMode, yogaSize2, yogaMeasureMode2, vc2Var, d23Var);
        int i = 0;
        int i2 = readableMapBuffer2.a(0) ? readableMapBuffer2.getInt(0) : -1;
        CharSequence text = f5.getText();
        text.getClass();
        Spanned spanned = (Spanned) text;
        int c = m23.c(f5, i2);
        if (yogaMeasureMode != kj3.i) {
            yogaSize = f5.getWidth();
        }
        float b = m23.b(f5, yogaSize2, yogaMeasureMode2, c);
        if (fArr != null) {
            j23 j23Var = new j23();
            int i3 = 0;
            while (i < spanned.length()) {
                i = m23.p(f5, spanned, c, i, 0.0f, j23Var);
                if (j23Var.a) {
                    fArr[i3] = jo0.b0(j23Var.b);
                    fArr[i3 + 1] = jo0.b0(j23Var.c);
                    i3 += 2;
                }
            }
        }
        float b0 = jo0.b0(yogaSize);
        return Float.floatToRawIntBits(jo0.b0(b)) | (Float.floatToRawIntBits(b0) << 32);
    }

    public void onAllAnimationsComplete() {
        this.mDriveCxxAnimations = false;
    }

    public void onAnimationStarted() {
        this.mDriveCxxAnimations = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.mDispatchUIFrameCallback.pause();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mDispatchUIFrameCallback.resume();
    }

    public void onRequestEventBeat() {
        this.mEventDispatcher.c();
    }

    public void onTransactionAvailable(int i) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return;
        }
        this.mMountItemDispatcher.addMountItem(new PullTransactionMountItem(i, fabricUIManagerBinding));
        if (UiThreadUtil.isOnUiThread()) {
            this.mMountItemDispatcher.tryDispatchMountItems();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d1, code lost:
    
        if (r13.equals("auto") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00da, code lost:
    
        if (r13.equals("top") == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.react.views.text.PreparedLayout prepareTextLayout(com.facebook.react.common.mapbuffer.ReadableMapBuffer r16, com.facebook.react.common.mapbuffer.ReadableMapBuffer r17, float r18, float r19, float r20, float r21) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.fabric.FabricUIManager.prepareTextLayout(com.facebook.react.common.mapbuffer.ReadableMapBuffer, com.facebook.react.common.mapbuffer.ReadableMapBuffer, float, float, float, float):com.facebook.react.views.text.PreparedLayout");
    }

    public void prependUIBlock(UIBlock uIBlock) {
        if (ir0.d.useFabricInterop()) {
            getInteropUIBlockListener().prependUIBlock(uIBlock);
        }
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int i, int i2, String str, WritableMap writableMap) {
        receiveEvent(i, i2, str, false, writableMap, 2);
    }

    @Deprecated
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3) {
        receiveEvent(i, i2, str, z, writableMap, i3, false, SystemClock.uptimeMillis());
    }

    @Deprecated
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3, boolean z2) {
        receiveEvent(i, i2, str, z, writableMap, i3, z2, SystemClock.uptimeMillis());
    }

    @Override // defpackage.rz2
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3, boolean z2, long j) {
        if (this.mDestroyed) {
            wg0.g(TAG, "Attempted to receiveEvent after destruction");
            return;
        }
        if (z2) {
            UiThreadUtil.assertOnUiThread();
            EventEmitterWrapper eventEmitter = this.mMountingManager.getEventEmitter(i, i2);
            if (eventEmitter != null) {
                if (this.mSynchronousEvents.add(new SynchronousEvent(i, i2, str))) {
                    eventEmitter.dispatchEventSynchronously(str, writableMap, j);
                    return;
                }
                return;
            }
        }
        this.mMountingManager.dispatchEvent(i, i2, str, z, writableMap, i3, j);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int i, String str, WritableMap writableMap) {
        receiveEvent(-1, i, str, false, writableMap, 2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("top") ? "on".concat(str.substring(3)) : str;
    }

    @Override // com.facebook.react.bridge.UIManager, com.facebook.react.fabric.interop.UIBlockViewResolver
    public View resolveView(int i) {
        UiThreadUtil.assertOnUiThread();
        SurfaceMountingManager surfaceManagerForView = this.mMountingManager.getSurfaceManagerForView(i);
        if (surfaceManagerForView == null || surfaceManagerForView.getIsStopped()) {
            return null;
        }
        return surfaceManagerForView.getView(i);
    }

    public PreparedLayout reusePreparedLayoutWithNewReactTags(PreparedLayout preparedLayout, int[] iArr) {
        return new PreparedLayout(preparedLayout.a, preparedLayout.b, preparedLayout.c, iArr, preparedLayout.e, preparedLayout.f);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sendAccessibilityEvent(int i, int i2) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(-1, i, i2));
    }

    public void sendAccessibilityEventFromJS(int i, int i2, String str) {
        int i3;
        if ("focus".equals(str)) {
            i3 = 8;
        } else if ("windowStateChange".equals(str)) {
            i3 = 32;
        } else if ("click".equals(str)) {
            i3 = 1;
        } else {
            if (!"viewHoverEnter".equals(str)) {
                ya.i(st2.j("sendAccessibilityEventFromJS: invalid eventType ", str));
                return;
            }
            i3 = 128;
        }
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(i, i2, i3));
    }

    public void setBinding(FabricUIManagerBinding fabricUIManagerBinding) {
        this.mBinding = fabricUIManagerBinding;
    }

    public void setJSResponder(final int i, final int i2, final int i3, final boolean z) {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.3
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(i);
                if (surfaceManager != null) {
                    surfaceManager.setJSResponder(i2, i3, z);
                    return;
                }
                wg0.g(FabricUIManager.TAG, "setJSResponder skipped, surface no longer available [" + i + "]");
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return i;
            }

            public String toString() {
                return String.format("SET_JS_RESPONDER [%d] [surface:%d]", Integer.valueOf(i2), Integer.valueOf(i));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t, String str, WritableMap writableMap, int i, int i2) {
        int rootViewTag = ((va2) t).getRootViewTag();
        Context context = t.getContext();
        v23 v23Var = new v23(this.mReactApplicationContext, context, str, rootViewTag);
        if (ir0.d.enableFabricLogs()) {
            wg0.c(TAG, "Starting surface for module: %s and reactTag: %d", str, Integer.valueOf(rootViewTag));
        }
        this.mMountingManager.startSurface(rootViewTag, v23Var, t);
        Point w = UiThreadUtil.isOnUiThread() ? ij.w(t) : new Point(0, 0);
        f73.j("Binding in FabricUIManager is null", this.mBinding);
        this.mBinding.startSurfaceWithConstraints(rootViewTag, str, (NativeMap) writableMap, LayoutMetricsConversions.getMinSize(i), LayoutMetricsConversions.getMaxSize(i), LayoutMetricsConversions.getMinSize(i2), LayoutMetricsConversions.getMaxSize(i2), w.x, w.y, wu1.D(context), context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true));
        return rootViewTag;
    }

    public void startSurface(SurfaceHandlerBinding surfaceHandlerBinding, Context context, View view) {
        int rootViewTag = view instanceof va2 ? ((va2) view).getRootViewTag() : wa2.v();
        this.mMountingManager.startSurface(rootViewTag, new v23(this.mReactApplicationContext, context, surfaceHandlerBinding.getModuleName(), rootViewTag), view);
        f73.j("Binding in FabricUIManager is null", this.mBinding);
        this.mBinding.startSurfaceWithSurfaceHandler(rootViewTag, surfaceHandlerBinding, view != null);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i) {
        this.mMountingManager.stopSurface(i);
        f73.j("Binding in FabricUIManager is null", this.mBinding);
        this.mBinding.stopSurface(i);
    }

    public void stopSurface(SurfaceHandlerBinding surfaceHandlerBinding) {
        if (!surfaceHandlerBinding.isRunning()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to stop surface that hasn't started yet"));
            return;
        }
        this.mMountingManager.stopSurface(surfaceHandlerBinding.getSurfaceId());
        f73.j("Binding in FabricUIManager is null", this.mBinding);
        this.mBinding.stopSurfaceWithSurfaceHandler(surfaceHandlerBinding);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i, int i2) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager != null) {
            surfaceManager.sweepActiveTouchForTag(i2);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        int i2 = this.mCurrentSynchronousCommitNumber;
        this.mCurrentSynchronousCommitNumber = i2 + 1;
        SynchronousMountItem synchronousMountItem = new SynchronousMountItem(i, readableMap);
        if (!this.mMountingManager.getViewExists(i)) {
            this.mMountItemDispatcher.addMountItem(synchronousMountItem);
            return;
        }
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START, null, i2);
        if (ir0.d.enableFabricLogs()) {
            wg0.c(TAG, "SynchronouslyUpdateViewOnUIThread for tag %d: %s", Integer.valueOf(i), IS_DEVELOPMENT_ENVIRONMENT ? readableMap.toHashMap().toString() : "<hidden>");
        }
        synchronousMountItem.execute(this.mMountingManager);
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END, null, i2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i, int i2, int i3, int i4, int i5) {
        boolean z;
        boolean z2;
        if (ir0.d.enableFabricLogs()) {
            wg0.b(TAG, "Updating Root Layout Specs for [%d]", Integer.valueOf(i));
        }
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new by0(jv1.d(i, "Cannot updateRootLayoutSpecs on surfaceId that does not exist: ")));
            return;
        }
        v23 context = surfaceManager.getContext();
        if (context != null) {
            boolean D = wu1.D(context);
            z2 = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
            z = D;
        } else {
            z = false;
            z2 = false;
        }
        f73.j("Binding in FabricUIManager is null", this.mBinding);
        this.mBinding.setConstraints(i, LayoutMetricsConversions.getMinSize(i2), LayoutMetricsConversions.getMaxSize(i2), LayoutMetricsConversions.getMinSize(i3), LayoutMetricsConversions.getMaxSize(i3), i4, i5, z, z2);
    }
}
