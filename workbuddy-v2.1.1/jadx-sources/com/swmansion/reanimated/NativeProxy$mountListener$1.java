package com.swmansion.reanimated;

import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.swmansion.reanimated.NativeProxy;
import com.swmansion.reanimated.NativeProxy$mountListener$1;
import com.swmansion.reanimated.a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/swmansion/reanimated/NativeProxy$mountListener$1", "Lcom/facebook/react/bridge/UIManagerListener;", "willDispatchViewUpdates", "", "uiManager", "Lcom/facebook/react/bridge/UIManager;", "willMountItems", "didMountItems", "didDispatchMountItems", "didScheduleMountItems", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NativeProxy$mountListener$1 implements UIManagerListener {
    final /* synthetic */ NativeProxy this$0;

    public NativeProxy$mountListener$1(NativeProxy nativeProxy) {
        this.this$0 = nativeProxy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeProxy.CarrierBatch didMountItems$lambda$3$lambda$1(Integer num, NativeProxy.CarrierBatch carrierBatch) {
        num.getClass();
        carrierBatch.getClass();
        return carrierBatch == NativeProxy.CarrierBatch.QUEUED ? NativeProxy.CarrierBatch.IN_NEXT_DISPATCH : carrierBatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeProxy.CarrierBatch didMountItems$lambda$3$lambda$2(Function2 function2, Object obj, Object obj2) {
        return (NativeProxy.CarrierBatch) function2.invoke(obj, obj2);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        uiManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        boolean z;
        ConcurrentHashMap concurrentHashMap;
        uiManager.getClass();
        NativeProxy nativeProxy = this.this$0;
        ReentrantReadWriteLock.ReadLock readLock = nativeProxy.mNativeStateLock.readLock();
        if (readLock.tryLock()) {
            try {
                if (nativeProxy.mInvalidated.get()) {
                    readLock.unlock();
                    return;
                }
                z = nativeProxy.tracksSynchronousWrites;
                if (z) {
                    nativeProxy.rewriteSynchronousProps();
                }
                concurrentHashMap = nativeProxy.pendingViewTransitionReleases;
                final a aVar = new a();
                concurrentHashMap.replaceAll(new BiFunction() { // from class: gq1
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        NativeProxy.CarrierBatch didMountItems$lambda$3$lambda$2;
                        didMountItems$lambda$3$lambda$2 = NativeProxy$mountListener$1.didMountItems$lambda$3$lambda$2(a.this, obj, obj2);
                        return didMountItems$lambda$3$lambda$2;
                    }
                });
                readLock.unlock();
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        uiManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        uiManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        uiManager.getClass();
        NativeProxy nativeProxy = this.this$0;
        ReentrantReadWriteLock.ReadLock readLock = nativeProxy.mNativeStateLock.readLock();
        if (readLock.tryLock()) {
            try {
                if (nativeProxy.mInvalidated.get()) {
                    return;
                }
                nativeProxy.releasePendingViewTransitions();
            } finally {
                readLock.unlock();
            }
        }
    }
}
