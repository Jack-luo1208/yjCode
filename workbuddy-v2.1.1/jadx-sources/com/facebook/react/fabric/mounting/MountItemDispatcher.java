package com.facebook.react.fabric.mounting;

import android.os.SystemClock;
import android.os.Trace;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.tracing.PerformanceTracer;
import defpackage.f00;
import defpackage.hg1;
import defpackage.ir0;
import defpackage.q;
import defpackage.st2;
import defpackage.us;
import defpackage.v92;
import defpackage.wg0;
import defpackage.ya;
import defpackage.yx2;
import defpackage.zc0;
import defpackage.zk2;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\b\u0000\u0018\u0000 *2\u00020\u0001:\u0002)*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\b\u0010\u001d\u001a\u00020\u0019H\u0007J\u0018\u0010\u001e\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0007J\b\u0010\u001e\u001a\u00020\u0019H\u0003J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0011H\u0007J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0011H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\fH\u0002J\u0010\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010&H\u0003J\u0010\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010&H\u0003J\u0010\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010&H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountItemDispatcher;", "", "mountingManager", "Lcom/facebook/react/fabric/mounting/MountingManager;", "itemDispatchListener", "Lcom/facebook/react/fabric/mounting/MountItemDispatcher$ItemDispatchListener;", "<init>", "(Lcom/facebook/react/fabric/mounting/MountingManager;Lcom/facebook/react/fabric/mounting/MountItemDispatcher$ItemDispatchListener;)V", "viewCommandMountItems", "Ljava/util/Queue;", "Lcom/facebook/react/fabric/mounting/mountitems/DispatchCommandMountItem;", "mountItems", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "preMountItems", "inDispatch", "", "value", "", "batchedExecutionTime", "getBatchedExecutionTime", "()J", "runStartTime", "getRunStartTime", "lastFrameTimeNanos", "addViewCommandMountItem", "", "mountItem", "addMountItem", "addPreAllocateMountItem", "tryDispatchMountItems", "dispatchMountItems", "dispatchPreMountItems", "frameTimeNanos", "dispatchPreMountItemsImpl", "deadline", "executeOrEnqueue", "item", "getAndResetViewCommandMountItems", "", "getAndResetMountItems", "getAndResetPreMountItems", "ItemDispatchListener", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MountItemDispatcher {
    private static final Companion Companion = new Companion(null);
    private static final long FRAME_TIME_NS = 16666666;
    private static final String TAG = "MountItemDispatcher";
    private long batchedExecutionTime;
    private boolean inDispatch;
    private final ItemDispatchListener itemDispatchListener;
    private long lastFrameTimeNanos;
    private final Queue<MountItem> mountItems;
    private final MountingManager mountingManager;
    private final Queue<MountItem> preMountItems;
    private long runStartTime;
    private final Queue<DispatchCommandMountItem> viewCommandMountItems;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\t\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountItemDispatcher$Companion;", "", "<init>", "()V", "TAG", "", "FRAME_TIME_NS", "", "drainConcurrentItemQueue", "", "E", "queue", "Ljava/util/Queue;", "printMountItem", "", "mountItem", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "prefix", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <E> List<E> drainConcurrentItemQueue(Queue<E> queue) {
            if (queue.isEmpty()) {
                return null;
            }
            hg1 g = zk2.g();
            do {
                E poll = queue.poll();
                if (poll != null) {
                    g.add(poll);
                }
            } while (!queue.isEmpty());
            hg1 b = zk2.b(g);
            if (b.isEmpty()) {
                return null;
            }
            return b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void printMountItem(MountItem mountItem, String prefix) {
            List list;
            List X0 = yx2.X0(mountItem.toString(), new String[]{"\n"});
            if (!X0.isEmpty()) {
                ListIterator listIterator = X0.listIterator(X0.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        list = us.D0(listIterator.nextIndex() + 1, X0);
                        break;
                    }
                }
            }
            list = zc0.h;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wg0.g(MountItemDispatcher.TAG, prefix + ": " + ((String) it.next()));
            }
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\b\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountItemDispatcher$ItemDispatchListener;", "", "willMountItems", "", "mountItems", "", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "didMountItems", "didDispatchMountItems", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ItemDispatchListener {
        void didDispatchMountItems();

        void didMountItems(List<? extends MountItem> mountItems);

        void willMountItems(List<? extends MountItem> mountItems);
    }

    public MountItemDispatcher(MountingManager mountingManager, ItemDispatchListener itemDispatchListener) {
        mountingManager.getClass();
        itemDispatchListener.getClass();
        this.mountingManager = mountingManager;
        this.itemDispatchListener = itemDispatchListener;
        this.viewCommandMountItems = new ConcurrentLinkedQueue();
        this.mountItems = new ConcurrentLinkedQueue();
        this.preMountItems = new ConcurrentLinkedQueue();
    }

    private final void dispatchMountItems() {
        this.batchedExecutionTime = 0L;
        this.runStartTime = SystemClock.uptimeMillis();
        List<DispatchCommandMountItem> andResetViewCommandMountItems = getAndResetViewCommandMountItems();
        List<MountItem> andResetMountItems = getAndResetMountItems();
        if (andResetMountItems == null && andResetViewCommandMountItems == null) {
            return;
        }
        this.itemDispatchListener.willMountItems(andResetMountItems);
        q qVar = new q(6, this);
        if (andResetViewCommandMountItems != null) {
            Trace.beginSection(f00.p0("MountItemDispatcher::mountViews viewCommandMountItems"));
            if (PerformanceTracer.isTracing()) {
                long nanoTime = System.nanoTime();
                try {
                    dispatchMountItems$lambda$3$lambda$2(andResetViewCommandMountItems, qVar);
                } finally {
                    PerformanceTracer.reportTimeStamp("view commands", nanoTime, System.nanoTime(), "Renderer", "⚛ Native", null);
                }
            } else {
                dispatchMountItems$lambda$3$lambda$2(andResetViewCommandMountItems, qVar);
            }
            Trace.endSection();
        }
        List<MountItem> andResetPreMountItems = getAndResetPreMountItems();
        if (andResetPreMountItems != null) {
            Trace.beginSection(f00.p0("MountItemDispatcher::mountViews preMountItems"));
            if (PerformanceTracer.isTracing()) {
                long nanoTime2 = System.nanoTime();
                try {
                    dispatchMountItems$lambda$5$lambda$4(andResetPreMountItems, this);
                } finally {
                    PerformanceTracer.reportTimeStamp("premount", nanoTime2, System.nanoTime(), "Renderer", "⚛ Native", null);
                }
            } else {
                dispatchMountItems$lambda$5$lambda$4(andResetPreMountItems, this);
            }
            Trace.endSection();
        }
        if (andResetMountItems != null) {
            Trace.beginSection(f00.p0("MountItemDispatcher::mountViews mountItems to execute"));
            if (PerformanceTracer.isTracing()) {
                long nanoTime3 = System.nanoTime();
                try {
                    dispatchMountItems$lambda$7$lambda$6(andResetMountItems, qVar, this);
                } finally {
                    PerformanceTracer.reportTimeStamp("mount", nanoTime3, System.nanoTime(), "Renderer", "⚛ Native", null);
                }
            } else {
                dispatchMountItems$lambda$7$lambda$6(andResetMountItems, qVar, this);
            }
            Trace.endSection();
        }
        this.itemDispatchListener.didMountItems(andResetMountItems);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchMountItems$lambda$1(MountItemDispatcher mountItemDispatcher, DispatchCommandMountItem dispatchCommandMountItem) {
        dispatchCommandMountItem.getClass();
        if (ir0.d.enableFabricLogs()) {
            Companion.printMountItem(dispatchCommandMountItem, "dispatchMountItems: Executing viewCommandMountItem");
        }
        try {
            mountItemDispatcher.executeOrEnqueue(dispatchCommandMountItem);
        } catch (RetryableMountingLayerException e) {
            if (dispatchCommandMountItem.getNumRetries() == 0) {
                dispatchCommandMountItem.incrementRetries();
                mountItemDispatcher.addViewCommandMountItem(dispatchCommandMountItem);
            } else {
                ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("Caught exception executing ViewCommand: " + dispatchCommandMountItem, e));
            }
        } catch (Throwable th) {
            ReactSoftExceptionLogger.logSoftException(TAG, new RuntimeException("Caught exception executing ViewCommand: " + dispatchCommandMountItem, th));
        }
        return Unit.INSTANCE;
    }

    private static final Unit dispatchMountItems$lambda$3$lambda$2(List list, Function1 function1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            function1.invoke((DispatchCommandMountItem) it.next());
        }
        return Unit.INSTANCE;
    }

    private static final Unit dispatchMountItems$lambda$5$lambda$4(List list, MountItemDispatcher mountItemDispatcher) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MountItem mountItem = (MountItem) it.next();
            if (ir0.d.enableFabricLogs()) {
                Companion.printMountItem(mountItem, "dispatchMountItems: Executing preMountItem");
            }
            mountItemDispatcher.executeOrEnqueue(mountItem);
        }
        return Unit.INSTANCE;
    }

    private static final Unit dispatchMountItems$lambda$7$lambda$6(List list, Function1 function1, MountItemDispatcher mountItemDispatcher) {
        boolean isIgnorable;
        v92 v92Var = ir0.d;
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MountItem mountItem = (MountItem) it.next();
            if (v92Var.enableFabricLogs()) {
                Companion.printMountItem(mountItem, "dispatchMountItems: Executing mountItem");
            }
            DispatchCommandMountItem dispatchCommandMountItem = mountItem instanceof DispatchCommandMountItem ? (DispatchCommandMountItem) mountItem : null;
            if (dispatchCommandMountItem != null) {
                function1.invoke(dispatchCommandMountItem);
            } else {
                try {
                    mountItemDispatcher.executeOrEnqueue(mountItem);
                } finally {
                    if (isIgnorable) {
                    }
                }
            }
        }
        mountItemDispatcher.batchedExecutionTime = (SystemClock.uptimeMillis() - uptimeMillis) + mountItemDispatcher.batchedExecutionTime;
        return Unit.INSTANCE;
    }

    private final void dispatchPreMountItemsImpl(long deadline) {
        Trace.beginSection(f00.p0("MountItemDispatcher::premountViews"));
        if (PerformanceTracer.isTracing()) {
            long nanoTime = System.nanoTime();
            try {
                dispatchPreMountItemsImpl$lambda$8(this, deadline);
            } finally {
                PerformanceTracer.reportTimeStamp("premount", nanoTime, System.nanoTime(), "Renderer", "⚛ Native", null);
            }
        } else {
            dispatchPreMountItemsImpl$lambda$8(this, deadline);
        }
        Trace.endSection();
    }

    /* JADX WARN: Finally extract failed */
    private static final Unit dispatchPreMountItemsImpl$lambda$8(MountItemDispatcher mountItemDispatcher, long j) {
        MountItem poll;
        mountItemDispatcher.inDispatch = true;
        while (System.nanoTime() <= j && (poll = mountItemDispatcher.preMountItems.poll()) != null) {
            try {
                if (ir0.d.enableFabricLogs()) {
                    Companion.printMountItem(poll, "dispatchPreMountItems");
                }
                mountItemDispatcher.executeOrEnqueue(poll);
            } catch (Throwable th) {
                mountItemDispatcher.inDispatch = false;
                throw th;
            }
        }
        mountItemDispatcher.inDispatch = false;
        return Unit.INSTANCE;
    }

    private final void executeOrEnqueue(MountItem item) {
        if (!this.mountingManager.isWaitingForViewAttach(item.getSurfaceId())) {
            item.execute(this.mountingManager);
            return;
        }
        if (ir0.d.enableFabricLogs()) {
            wg0.i(TAG, "executeOrEnqueue: Item execution delayed, surface %s is not ready yet", Integer.valueOf(item.getSurfaceId()));
        }
        this.mountingManager.getSurfaceManagerEnforced(item.getSurfaceId(), "MountItemDispatcher::executeOrEnqueue").scheduleMountItemOnViewAttach$ReactAndroid(item);
    }

    private final List<MountItem> getAndResetMountItems() {
        return Companion.drainConcurrentItemQueue(this.mountItems);
    }

    private final List<MountItem> getAndResetPreMountItems() {
        return Companion.drainConcurrentItemQueue(this.preMountItems);
    }

    private final List<DispatchCommandMountItem> getAndResetViewCommandMountItems() {
        return Companion.drainConcurrentItemQueue(this.viewCommandMountItems);
    }

    public final void addMountItem(MountItem mountItem) {
        mountItem.getClass();
        this.mountItems.add(mountItem);
    }

    public final void addPreAllocateMountItem(MountItem mountItem) {
        mountItem.getClass();
        if (!this.mountingManager.surfaceIsStopped(mountItem.getSurfaceId())) {
            this.preMountItems.add(mountItem);
        } else if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
            wg0.i(TAG, "Not queueing PreAllocateMountItem: surfaceId stopped: [%d] - %s", Integer.valueOf(mountItem.getSurfaceId()), mountItem.toString());
        }
    }

    public final void addViewCommandMountItem(DispatchCommandMountItem mountItem) {
        mountItem.getClass();
        if (ir0.d.disableEarlyViewCommandExecution()) {
            this.mountItems.add(mountItem);
        } else {
            this.viewCommandMountItems.add(mountItem);
        }
    }

    public final void dispatchMountItems(Queue<MountItem> mountItems) {
        mountItems.getClass();
        while (!mountItems.isEmpty()) {
            MountItem poll = mountItems.poll();
            if (poll == null) {
                ya.i("MountItem should not be null");
                return;
            }
            MountItem mountItem = poll;
            try {
                mountItem.execute(this.mountingManager);
            } catch (RetryableMountingLayerException e) {
                if (mountItem instanceof DispatchCommandMountItem) {
                    DispatchCommandMountItem dispatchCommandMountItem = (DispatchCommandMountItem) mountItem;
                    if (dispatchCommandMountItem.getNumRetries() == 0) {
                        dispatchCommandMountItem.incrementRetries();
                        addViewCommandMountItem(dispatchCommandMountItem);
                    }
                } else if (ir0.d.enableFabricLogs()) {
                    Companion.printMountItem(mountItem, st2.j("dispatchExternalMountItems: mounting failed with ", e.getMessage()));
                }
            }
        }
    }

    public final void dispatchPreMountItems(long frameTimeNanos) {
        this.lastFrameTimeNanos = frameTimeNanos;
        if (this.preMountItems.isEmpty()) {
            return;
        }
        dispatchPreMountItemsImpl(this.lastFrameTimeNanos + 8333333);
    }

    public final long getBatchedExecutionTime() {
        return this.batchedExecutionTime;
    }

    public final long getRunStartTime() {
        return this.runStartTime;
    }

    public final void tryDispatchMountItems() {
        if (this.inDispatch) {
            return;
        }
        this.inDispatch = true;
        try {
            dispatchMountItems();
            this.inDispatch = false;
            this.itemDispatchListener.didDispatchMountItems();
        } catch (Throwable th) {
            this.inDispatch = false;
            throw th;
        }
    }
}
