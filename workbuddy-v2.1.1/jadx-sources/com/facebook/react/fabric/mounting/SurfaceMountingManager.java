package com.facebook.react.fabric.mounting;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewManager;
import defpackage.a11;
import defpackage.a21;
import defpackage.bp1;
import defpackage.bu2;
import defpackage.by0;
import defpackage.ek1;
import defpackage.f00;
import defpackage.ga2;
import defpackage.ir0;
import defpackage.js1;
import defpackage.jv1;
import defpackage.ka1;
import defpackage.md3;
import defpackage.mj1;
import defpackage.mx2;
import defpackage.o32;
import defpackage.of2;
import defpackage.st2;
import defpackage.ub2;
import defpackage.v23;
import defpackage.va2;
import defpackage.w82;
import defpackage.wg0;
import defpackage.wu1;
import defpackage.wx0;
import defpackage.x21;
import defpackage.zk2;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 ©\u00012\u00020\u0001:\u0006ª\u0001«\u0001©\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0002H\u0007¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0002H\u0007¢\u0006\u0004\b%\u0010$JC\u00102\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0017H\u0001¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b5\u00104J\u001d\u00106\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b6\u00104J)\u00109\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\b>\u0010?J'\u0010>\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010;\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010@J\u001d\u0010B\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u0002¢\u0006\u0004\bB\u0010CJO\u0010J\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u0002H\u0007¢\u0006\u0004\bJ\u0010KJ7\u0010P\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u0002H\u0007¢\u0006\u0004\bP\u0010QJ7\u0010V\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u00022\u0006\u0010U\u001a\u00020\u0002H\u0007¢\u0006\u0004\bV\u0010QJ!\u0010W\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\bW\u0010XJ\u001f\u0010\\\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020-H\u0001¢\u0006\u0004\bZ\u0010[J'\u0010_\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010]\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\u0017H\u0007¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0002H\u0007¢\u0006\u0004\ba\u0010bJ9\u0010c\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010/\u001a\u00020\u0017H\u0007¢\u0006\u0004\bc\u0010dJ\u0019\u0010g\u001a\u0004\u0018\u00010-2\u0006\u0010(\u001a\u00020\u0002H\u0001¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0002H\u0007¢\u0006\u0004\bh\u0010iJ\u001f\u0010l\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010k\u001a\u00020jH\u0007¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u0013¢\u0006\u0004\bn\u0010 JA\u0010w\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010o\u001a\u00020&2\u0006\u0010p\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010q2\u0006\u0010r\u001a\u00020\u00022\u0006\u0010t\u001a\u00020sH\u0001¢\u0006\u0004\bu\u0010vJ\u0015\u0010x\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\bx\u0010bJ\u0015\u0010y\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\by\u0010bJ\u000f\u0010z\u001a\u00020\u0013H\u0003¢\u0006\u0004\bz\u0010 JC\u0010{\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0017H\u0003¢\u0006\u0004\b{\u00101J'\u00106\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\u0006\u0010|\u001a\u00020\u0017H\u0003¢\u0006\u0004\b6\u0010}J\u001a\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020~H\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u0004\u0018\u00010~2\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u0088\u0001\u0010\u008a\u0001R*\u0010\u008b\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0089\u0001\u001a\u0006\b\u008b\u0001\u0010\u008a\u0001R.\u0010\u008c\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0005\u0010\u0099\u0001R\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u009a\u0001R+\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u0003\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u000e\n\u0005\b\t\u0010\u009c\u0001\u0012\u0005\b\u009d\u0001\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010\u009e\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010¡\u0001R\u001e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001R\"\u0010¥\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R+\u0010¨\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010§\u00010¤\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001¨\u0006¬\u0001"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "", "", "surfaceId", "Lx21;", "jsResponderHandler", "Lmd3;", "viewManagerRegistry", "Lcom/facebook/react/uimanager/RootViewManager;", "rootViewManager", "Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "mountItemExecutor", "Lv23;", "reactContext", "<init>", "(ILx21;Lmd3;Lcom/facebook/react/uimanager/RootViewManager;Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;Lv23;)V", "Landroid/view/View;", "rootView", "themedReactContext", "", "attachRootView", "(Landroid/view/View;Lv23;)V", "tag", "", "getViewExists", "(I)Z", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "item", "scheduleMountItemOnViewAttach$ReactAndroid", "(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V", "scheduleMountItemOnViewAttach", "stopSurface", "()V", "parentTag", "index", "addViewAt", "(III)V", "removeViewAt", "", "componentName", "reactTag", "Lcom/facebook/react/bridge/ReadableMap;", "props", "Lmx2;", "stateWrapper", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "eventEmitterWrapper", "isLayoutable", "createView$ReactAndroid", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;Lmx2;Lcom/facebook/react/fabric/events/EventEmitterWrapper;Z)V", "createView", "storeSynchronousMountPropsOverride", "(ILcom/facebook/react/bridge/ReadableMap;)V", "updatePropsSynchronously", "updateProps", "Lmj1;", "params", "experimental_prefetchResources", "(ILjava/lang/String;Lmj1;)V", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "commandArgs", "receiveCommand", "(IILcom/facebook/react/bridge/ReadableArray;)V", "(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "eventType", "sendAccessibilityEvent", "(II)V", "x", "y", "width", "height", "displayType", "layoutDirection", "updateLayout", "(IIIIIIII)V", "left", "top", "right", "bottom", "updatePadding", "(IIIII)V", "overflowInsetLeft", "overflowInsetTop", "overflowInsetRight", "overflowInsetBottom", "updateOverflowInset", "updateState", "(ILmx2;)V", "eventEmitter", "updateEventEmitter$ReactAndroid", "(ILcom/facebook/react/fabric/events/EventEmitterWrapper;)V", "updateEventEmitter", "initialReactTag", "blockNativeResponder", "setJSResponder", "(IIZ)V", "deleteView", "(I)V", "preallocateView", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;Lmx2;Z)V", "getEventEmitter$ReactAndroid", "(I)Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "getEventEmitter", "getView", "(I)Landroid/view/View;", "Landroid/graphics/Bitmap;", "bitmap", "applyViewSnapshot", "(ILandroid/graphics/Bitmap;)V", "printSurfaceState", "eventName", "canCoalesceEvent", "Lcom/facebook/react/bridge/WritableMap;", "eventCategory", "", "eventTimestamp", "dispatchEvent$ReactAndroid", "(ILjava/lang/String;ZLcom/facebook/react/bridge/WritableMap;IJ)V", "dispatchEvent", "markActiveTouchForTag", "sweepActiveTouchForTag", "executeMountItemsOnViewAttach", "createViewUnsafe", "shouldSkipSynchronousMountPropsOverride", "(ILcom/facebook/react/bridge/ReadableMap;Z)V", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "viewState", "onViewStateDeleted", "(Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;)V", "getNullableViewState", "(I)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "I", "getSurfaceId", "()I", "value", "isStopped", "Z", "()Z", "isRootViewAttached", "context", "Lv23;", "getContext", "()Lv23;", "Lbp1;", "tagToViewState", "Lbp1;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "registryLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/Queue;", "onViewAttachMountItems", "Ljava/util/Queue;", "Lx21;", "Lmd3;", "Lcom/facebook/react/uimanager/ViewManager;", "Lcom/facebook/react/uimanager/ViewManager;", "getRootViewManager$annotations", "Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "", "erroneouslyReaddedReactTags", "Ljava/util/Set;", "viewsWithActiveTouches", "viewsToDeleteAfterTouchFinishes", "Lbu2;", "tagSetForStoppedSurface", "Lbu2;", "", "tagToSynchronousMountProps", "Companion", "ViewState", "PendingViewEvent", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SurfaceMountingManager {
    private static final String PROP_OPACITY = "opacity";
    private static final String PROP_TRANSFORM = "transform";
    private v23 context;
    private final Set<Integer> erroneouslyReaddedReactTags;
    private volatile boolean isRootViewAttached;
    private volatile boolean isStopped;
    private x21 jsResponderHandler;
    private MountingManager.MountItemExecutor mountItemExecutor;
    private final Queue<MountItem> onViewAttachMountItems;
    private final ReentrantReadWriteLock registryLock;
    private ViewManager<View, ?> rootViewManager;
    private final int surfaceId;
    private bu2 tagSetForStoppedSurface;
    private final bu2 tagToSynchronousMountProps;
    private final bp1 tagToViewState;
    private final md3 viewManagerRegistry;
    private final Set<Integer> viewsToDeleteAfterTouchFinishes;
    private final Set<Integer> viewsWithActiveTouches;
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "SurfaceMountingManager";
    private static final boolean SHOW_CHANGED_VIEW_HIERARCHIES = false;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010!¨\u0006&"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "recurse", "", "logViewHierarchy", "(Landroid/view/ViewGroup;Z)V", "", "", "patchMap", "Lcom/facebook/react/bridge/WritableMap;", "outputReadableMap", "overridePropsReadableMap", "(Ljava/util/Map;Lcom/facebook/react/bridge/WritableMap;)V", "Lcom/facebook/react/bridge/ReadableMap;", "readableMap", "", "getAnimatedPropsMap", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;", "outputMap", "clearAnimatedNullPropsMapKeys", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)V", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "viewState", "Lwx0;", "Landroid/view/View;", "getViewGroupManager", "(Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;)Lwx0;", "TAG", "Ljava/lang/String;", "SHOW_CHANGED_VIEW_HIERARCHIES", "Z", "PROP_TRANSFORM", "PROP_OPACITY", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearAnimatedNullPropsMapKeys(ReadableMap readableMap, Map<String, Object> outputMap) {
            if (readableMap.hasKey(SurfaceMountingManager.PROP_TRANSFORM) && readableMap.getType(SurfaceMountingManager.PROP_TRANSFORM) == ReadableType.Null) {
                outputMap.remove(SurfaceMountingManager.PROP_TRANSFORM);
            }
            if (readableMap.hasKey(SurfaceMountingManager.PROP_OPACITY) && readableMap.getType(SurfaceMountingManager.PROP_OPACITY) == ReadableType.Null) {
                outputMap.remove(SurfaceMountingManager.PROP_OPACITY);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> getAnimatedPropsMap(ReadableMap readableMap) {
            ReadableArray array;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (readableMap.hasKey(SurfaceMountingManager.PROP_TRANSFORM) && readableMap.getType(SurfaceMountingManager.PROP_TRANSFORM) == ReadableType.Array && (array = readableMap.getArray(SurfaceMountingManager.PROP_TRANSFORM)) != null) {
                ArrayList arrayList = new ArrayList(array.size());
                int size = array.size();
                for (int i = 0; i < size; i++) {
                    ReadableMap map = array.getMap(i);
                    if (map != null) {
                        arrayList.add(map.toHashMap());
                    }
                }
                linkedHashMap.put(SurfaceMountingManager.PROP_TRANSFORM, arrayList);
            }
            if (readableMap.hasKey(SurfaceMountingManager.PROP_OPACITY) && readableMap.getType(SurfaceMountingManager.PROP_OPACITY) == ReadableType.Number) {
                linkedHashMap.put(SurfaceMountingManager.PROP_OPACITY, Double.valueOf(readableMap.getDouble(SurfaceMountingManager.PROP_OPACITY)));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final wx0 getViewGroupManager(ViewState viewState) {
            NativeModule viewManager = viewState.getViewManager();
            if (viewManager != null) {
                return (wx0) viewManager;
            }
            ka1.i("Unable to find ViewManager for view: ", viewState);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logViewHierarchy(ViewGroup parent, boolean recurse) {
            int id = parent.getId();
            wg0.g(SurfaceMountingManager.TAG, "  <ViewGroup tag=" + id + " class=" + parent.getClass() + ">");
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                String str = SurfaceMountingManager.TAG;
                int id2 = parent.getChildAt(i).getId();
                Class<?> cls = parent.getChildAt(i).getClass();
                StringBuilder p = st2.p("     <View idx=", i, " tag=", id2, " class=");
                p.append(cls);
                p.append(">");
                wg0.g(str, p.toString());
            }
            wg0.g(SurfaceMountingManager.TAG, "  </ViewGroup tag=" + id + ">");
            if (recurse) {
                wg0.g(SurfaceMountingManager.TAG, "Displaying Ancestors:");
                for (ViewParent parent2 = parent.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                    ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    int id3 = viewGroup != null ? viewGroup.getId() : -1;
                    wg0.g(SurfaceMountingManager.TAG, "<ViewParent tag=" + id3 + " class=" + parent2.getClass() + ">");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void overridePropsReadableMap(Map<String, ? extends Object> patchMap, WritableMap outputReadableMap) {
            for (Map.Entry<String, ? extends Object> entry : patchMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (outputReadableMap.hasKey(key)) {
                    if (a21.h(key, SurfaceMountingManager.PROP_TRANSFORM)) {
                        ReadableType type = outputReadableMap.getType(key);
                        if (type == ReadableType.Array || type == ReadableType.Null) {
                            boolean z = value instanceof List;
                        }
                        WritableNativeArray writableNativeArray = new WritableNativeArray();
                        value.getClass();
                        for (Object obj : (List) value) {
                            if (obj instanceof Map) {
                                WritableNativeMap writableNativeMap = new WritableNativeMap();
                                for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                                    String str = (String) entry2.getKey();
                                    Object value2 = entry2.getValue();
                                    if (value2 instanceof String) {
                                        writableNativeMap.putString(str, (String) value2);
                                    } else if (value2 instanceof Number) {
                                        writableNativeMap.putDouble(str, ((Number) value2).doubleValue());
                                    }
                                }
                                writableNativeArray.pushMap(writableNativeMap);
                            }
                        }
                        outputReadableMap.putArray(key, writableNativeArray);
                    } else if (a21.h(key, SurfaceMountingManager.PROP_OPACITY)) {
                        ReadableType type2 = outputReadableMap.getType(key);
                        if (type2 == ReadableType.Number || type2 == ReadableType.Null) {
                            boolean z2 = value instanceof Number;
                        }
                        value.getClass();
                        outputReadableMap.putDouble(key, ((Number) value).doubleValue());
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$PendingViewEvent;", "", "eventName", "", "params", "Lcom/facebook/react/bridge/WritableMap;", "eventCategory", "", "canCoalesceEvent", "", "eventTimestamp", "", "<init>", "(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;IZJ)V", "dispatch", "", "eventEmitter", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PendingViewEvent {
        private final boolean canCoalesceEvent;
        private final int eventCategory;
        private final String eventName;
        private final long eventTimestamp;
        private final WritableMap params;

        public PendingViewEvent(String str, WritableMap writableMap, int i, boolean z, long j) {
            str.getClass();
            this.eventName = str;
            this.params = writableMap;
            this.eventCategory = i;
            this.canCoalesceEvent = z;
            this.eventTimestamp = j;
        }

        public final void dispatch(EventEmitterWrapper eventEmitter) {
            eventEmitter.getClass();
            boolean z = this.canCoalesceEvent;
            String str = this.eventName;
            if (z) {
                eventEmitter.dispatchUnique(str, this.params, this.eventTimestamp);
            } else {
                eventEmitter.dispatch(str, this.params, this.eventCategory, this.eventTimestamp);
            }
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\t\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "", "", "reactTag", "Landroid/view/View;", "view", "Lcom/facebook/react/uimanager/ViewManager;", "viewManager", "", "isRoot", "<init>", "(ILandroid/view/View;Lcom/facebook/react/uimanager/ViewManager;Z)V", "", "toString", "()Ljava/lang/String;", "I", "getReactTag", "()I", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "Lcom/facebook/react/uimanager/ViewManager;", "getViewManager", "()Lcom/facebook/react/uimanager/ViewManager;", "setViewManager", "(Lcom/facebook/react/uimanager/ViewManager;)V", "Z", "()Z", "Lub2;", "currentProps", "Lub2;", "getCurrentProps", "()Lub2;", "setCurrentProps", "(Lub2;)V", "Lmx2;", "stateWrapper", "Lmx2;", "getStateWrapper", "()Lmx2;", "setStateWrapper", "(Lmx2;)V", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "eventEmitter", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "getEventEmitter", "()Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "setEventEmitter", "(Lcom/facebook/react/fabric/events/EventEmitterWrapper;)V", "Ljava/util/Queue;", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$PendingViewEvent;", "pendingEventQueue", "Ljava/util/Queue;", "getPendingEventQueue", "()Ljava/util/Queue;", "setPendingEventQueue", "(Ljava/util/Queue;)V", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewState {
        private ub2 currentProps;
        private volatile EventEmitterWrapper eventEmitter;
        private final boolean isRoot;
        private volatile Queue<PendingViewEvent> pendingEventQueue;
        private final int reactTag;
        private mx2 stateWrapper;
        private View view;
        private ViewManager<View, ?> viewManager;

        public ViewState(int i, View view, ViewManager<View, ?> viewManager, boolean z) {
            this.reactTag = i;
            this.view = view;
            this.viewManager = viewManager;
            this.isRoot = z;
        }

        public /* synthetic */ ViewState(int i, View view, ViewManager viewManager, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : view, (i2 & 4) != 0 ? null : viewManager, (i2 & 8) != 0 ? false : z);
        }

        public final ub2 getCurrentProps() {
            return this.currentProps;
        }

        public final EventEmitterWrapper getEventEmitter() {
            return this.eventEmitter;
        }

        public final Queue<PendingViewEvent> getPendingEventQueue() {
            return this.pendingEventQueue;
        }

        public final int getReactTag() {
            return this.reactTag;
        }

        public final mx2 getStateWrapper() {
            return this.stateWrapper;
        }

        public final View getView() {
            return this.view;
        }

        public final ViewManager<View, ?> getViewManager() {
            return this.viewManager;
        }

        /* renamed from: isRoot, reason: from getter */
        public final boolean getIsRoot() {
            return this.isRoot;
        }

        public final void setCurrentProps(ub2 ub2Var) {
            this.currentProps = ub2Var;
        }

        public final void setEventEmitter(EventEmitterWrapper eventEmitterWrapper) {
            this.eventEmitter = eventEmitterWrapper;
        }

        public final void setPendingEventQueue(Queue<PendingViewEvent> queue) {
            this.pendingEventQueue = queue;
        }

        public final void setStateWrapper(mx2 mx2Var) {
            this.stateWrapper = mx2Var;
        }

        public final void setView(View view) {
            this.view = view;
        }

        public final void setViewManager(ViewManager<View, ?> viewManager) {
            this.viewManager = viewManager;
        }

        public String toString() {
            ViewManager<View, ?> viewManager = this.viewManager;
            boolean z = viewManager == null;
            return "ViewState [" + this.reactTag + "] - isRoot: " + this.isRoot + " - props: " + this.currentProps + " - viewManager: " + viewManager + " - isLayoutOnly: " + z;
        }
    }

    public SurfaceMountingManager(int i, x21 x21Var, md3 md3Var, RootViewManager rootViewManager, MountingManager.MountItemExecutor mountItemExecutor, v23 v23Var) {
        x21Var.getClass();
        md3Var.getClass();
        rootViewManager.getClass();
        mountItemExecutor.getClass();
        v23Var.getClass();
        this.surfaceId = i;
        this.context = v23Var;
        bp1 bp1Var = new bp1();
        bp1Var.a = wu1.d;
        bp1Var.b = a11.a;
        bp1Var.c = wu1.b;
        bp1Var.d(6);
        this.tagToViewState = bp1Var;
        this.registryLock = new ReentrantReadWriteLock();
        this.onViewAttachMountItems = new ArrayDeque();
        this.jsResponderHandler = x21Var;
        this.viewManagerRegistry = md3Var;
        this.rootViewManager = rootViewManager;
        this.mountItemExecutor = mountItemExecutor;
        this.erroneouslyReaddedReactTags = new HashSet();
        this.viewsWithActiveTouches = new HashSet();
        this.viewsToDeleteAfterTouchFinishes = new HashSet();
        this.tagToSynchronousMountProps = new bu2(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewAt$lambda$10(int i, int i2, int i3, View view) {
        String str = TAG;
        StringBuilder p = st2.p("addViewAt: [", i, "] -> [", i2, "] idx: ");
        p.append(i3);
        p.append(" AFTER");
        wg0.g(str, p.toString());
        Companion.logViewHierarchy((ViewGroup) view, false);
    }

    private final void createViewUnsafe(String componentName, int reactTag, ReadableMap props, mx2 stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean isLayoutable) {
        Trace.beginSection(f00.p0("SurfaceMountingManager::createViewUnsafe(" + componentName + ")"));
        try {
            ub2 ub2Var = new ub2(props);
            ViewState viewState = new ViewState(reactTag, null, null, false, 14, null);
            viewState.setCurrentProps(ub2Var);
            viewState.setStateWrapper(stateWrapper);
            viewState.setEventEmitter(eventEmitterWrapper);
            ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                this.tagToViewState.f(reactTag, viewState);
                while (i < readHoldCount) {
                    readLock.lock();
                    i++;
                }
                writeLock.unlock();
                if (isLayoutable) {
                    md3 md3Var = this.viewManagerRegistry;
                    ViewManager a = md3Var != null ? md3Var.a(componentName) : null;
                    a.getClass();
                    v23 v23Var = this.context;
                    if (v23Var == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    x21 x21Var = this.jsResponderHandler;
                    ViewManager viewManager = a;
                    viewState.setView(viewManager.createView(reactTag, v23Var, ub2Var, stateWrapper, x21Var));
                    viewState.setViewManager(viewManager);
                }
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    readLock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeMountItemsOnViewAttach() {
        MountingManager.MountItemExecutor mountItemExecutor = this.mountItemExecutor;
        if (mountItemExecutor != null) {
            mountItemExecutor.executeItems(this.onViewAttachMountItems);
        } else {
            w82.r("Required value was null.");
        }
    }

    private final ViewState getNullableViewState(int reactTag) {
        ReentrantReadWriteLock.ReadLock readLock = this.registryLock.readLock();
        readLock.lock();
        try {
            return (ViewState) this.tagToViewState.c(reactTag);
        } finally {
            readLock.unlock();
        }
    }

    private static /* synthetic */ void getRootViewManager$annotations() {
    }

    private final void onViewStateDeleted(ViewState viewState) {
        mx2 stateWrapper = viewState.getStateWrapper();
        if (stateWrapper != null) {
            stateWrapper.destroyState();
        }
        viewState.setStateWrapper(null);
        EventEmitterWrapper eventEmitter = viewState.getEventEmitter();
        if (eventEmitter != null) {
            eventEmitter.destroy();
        }
        viewState.setEventEmitter(null);
        ViewManager<View, ?> viewManager = viewState.getViewManager();
        if (viewState.getIsRoot() || viewManager == null) {
            return;
        }
        View view = viewState.getView();
        if (view != null) {
            viewManager.onDropViewInstance(view);
        } else {
            w82.r("Required value was null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeViewAt$lambda$12(int i, int i2, of2 of2Var, View view) {
        String str = TAG;
        int i3 = of2Var.h;
        StringBuilder p = st2.p("removeViewAt: [", i, "] -> [", i2, "] idx: ");
        p.append(i3);
        p.append(" AFTER");
        wg0.g(str, p.toString());
        Companion.logViewHierarchy((ViewGroup) view, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0194 A[LOOP:3: B:47:0x0192->B:48:0x0194, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void stopSurface$lambda$7(com.facebook.react.fabric.mounting.SurfaceMountingManager r24) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.fabric.mounting.SurfaceMountingManager.stopSurface$lambda$7(com.facebook.react.fabric.mounting.SurfaceMountingManager):void");
    }

    private final void updateProps(int reactTag, ReadableMap props, boolean shouldSkipSynchronousMountPropsOverride) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag ", reactTag, " for updateProps")));
            return;
        }
        if (ir0.d.overrideBySynchronousMountPropsAtMountingAndroid() && !shouldSkipSynchronousMountPropsOverride && this.tagToSynchronousMountProps.b(reactTag)) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.merge(props);
            Object c = this.tagToSynchronousMountProps.c(reactTag);
            if (c == null) {
                w82.r("Required value was null.");
                return;
            } else {
                Companion.overridePropsReadableMap((Map) c, writableNativeMap);
                nullableViewState.setCurrentProps(new ub2(writableNativeMap));
            }
        } else {
            nullableViewState.setCurrentProps(new ub2(props));
        }
        View view = nullableViewState.getView();
        if (view == null) {
            return;
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager != null) {
            viewManager.updateProperties(view, nullableViewState.getCurrentProps());
        } else {
            w82.r("Required value was null.");
        }
    }

    public final void addViewAt(final int parentTag, final int tag, final int index) {
        String str;
        boolean z;
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(parentTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag: [", parentTag, "] for addViewAt")));
            return;
        }
        final View view = nullableViewState.getView();
        if (view == null) {
            w82.d(jv1.d(parentTag, "Unable to find parentView for tag "));
            return;
        }
        if (!(view instanceof ViewGroup)) {
            String simpleName = view.getClass().getSimpleName();
            StringBuilder sb = new StringBuilder("Unable to add a view into a non-ViewGroup ");
            sb.append(simpleName);
            sb.append(" when inserting [");
            sb.append(tag);
            sb.append("] into parent [");
            String m = st2.m(sb, parentTag, "]");
            wg0.g(TAG, m);
            w82.r(m);
            return;
        }
        ViewState nullableViewState2 = getNullableViewState(tag);
        if (nullableViewState2 == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag: [", tag, "] for addViewAt")));
            return;
        }
        View view2 = nullableViewState2.getView();
        if (view2 == null) {
            throw new IllegalStateException(("Unable to find view for viewState " + nullableViewState2 + " and tag " + tag).toString());
        }
        boolean z2 = SHOW_CHANGED_VIEW_HIERARCHIES;
        if (z2) {
            String str2 = TAG;
            StringBuilder p = st2.p("addViewAt: [", tag, "] -> [", parentTag, "] idx: ");
            p.append(index);
            p.append(" BEFORE");
            wg0.g(str2, p.toString());
            Companion.logViewHierarchy((ViewGroup) view, false);
        }
        ViewParent parent = view2.getParent();
        if (parent != null) {
            boolean z3 = parent instanceof ViewGroup;
            int id = z3 ? ((ViewGroup) parent).getId() : -1;
            String str3 = TAG;
            z = z2;
            String simpleName2 = parent.getClass().getSimpleName();
            String simpleName3 = view2.getClass().getSimpleName();
            str = "] at index ";
            StringBuilder p2 = st2.p("addViewAt: cannot insert view [", tag, "] into parent [", parentTag, "]: View already has a parent: [");
            p2.append(id);
            p2.append("] Parent: ");
            p2.append(simpleName2);
            p2.append(" View: ");
            p2.append(simpleName3);
            ReactSoftExceptionLogger.logSoftException(str3, new IllegalStateException(p2.toString()));
            if (z3) {
                ((ViewGroup) parent).removeView(view2);
            }
            this.erroneouslyReaddedReactTags.add(Integer.valueOf(tag));
        } else {
            str = "] at index ";
            z = z2;
        }
        try {
            Companion.getViewGroupManager(nullableViewState).addView(view, view2, index);
            if (z) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: zy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SurfaceMountingManager.addViewAt$lambda$10(tag, parentTag, index, view);
                    }
                });
            }
        } catch (IllegalStateException e) {
            StringBuilder p3 = st2.p("addViewAt: failed to insert view [", tag, "] into parent [", parentTag, str);
            p3.append(index);
            throw new IllegalStateException(p3.toString(), e);
        } catch (IndexOutOfBoundsException e2) {
            StringBuilder p4 = st2.p("addViewAt: failed to insert view [", tag, "] into parent [", parentTag, str);
            p4.append(index);
            throw new IllegalStateException(p4.toString(), e2);
        }
    }

    public final void applyViewSnapshot(int tag, Bitmap bitmap) {
        View view;
        bitmap.getClass();
        ViewState nullableViewState = getNullableViewState(tag);
        if (nullableViewState == null || (view = nullableViewState.getView()) == null) {
            return;
        }
        Resources resources = view.getResources();
        resources.getClass();
        view.setBackground(new BitmapDrawable(resources, bitmap));
    }

    /* JADX WARN: Finally extract failed */
    public final void attachRootView(final View rootView, v23 themedReactContext) {
        rootView.getClass();
        themedReactContext.getClass();
        this.context = themedReactContext;
        if (this.isStopped) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to attach root view to a stopped surface"));
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            bp1 bp1Var = this.tagToViewState;
            int i3 = this.surfaceId;
            bp1Var.f(i3, new ViewState(i3, rootView, this.rootViewManager, true));
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
            final v23 v23Var = this.context;
            if (v23Var == null) {
                w82.r("Required value was null.");
                return;
            }
            GuardedRunnable guardedRunnable = new GuardedRunnable(v23Var) { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager$attachRootView$runnable$1
                @Override // com.facebook.react.bridge.GuardedRunnable
                public void runGuarded() {
                    if (SurfaceMountingManager.this.getIsStopped()) {
                        return;
                    }
                    if (rootView.getId() == SurfaceMountingManager.this.getSurfaceId()) {
                        ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new by0(st2.g("Race condition in addRootView detected. Trying to set an id of [", SurfaceMountingManager.this.getSurfaceId(), "] on the RootView, but that id has already been set. ")));
                    } else if (rootView.getId() != -1) {
                        wg0.g(SurfaceMountingManager.TAG, "Trying to add RootTag to RootView that already has a tag: existing tag: [" + rootView.getId() + "] new tag: [" + SurfaceMountingManager.this.getSurfaceId() + "]");
                        ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new by0("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
                    }
                    rootView.setId(SurfaceMountingManager.this.getSurfaceId());
                    View view = rootView;
                    if (view instanceof va2) {
                        ((va2) view).setRootViewTag(SurfaceMountingManager.this.getSurfaceId());
                    }
                    SurfaceMountingManager.this.executeMountItemsOnViewAttach();
                    SurfaceMountingManager.this.isRootViewAttached = true;
                }
            };
            if (UiThreadUtil.isOnUiThread()) {
                guardedRunnable.run();
            } else {
                UiThreadUtil.runOnUiThread(guardedRunnable);
            }
        } catch (Throwable th) {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void createView$ReactAndroid(String componentName, int reactTag, ReadableMap props, mx2 stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean isLayoutable) {
        componentName.getClass();
        props.getClass();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if ((nullableViewState != null ? nullableViewState.getView() : null) != null) {
            return;
        }
        createViewUnsafe(componentName, reactTag, props, stateWrapper, eventEmitterWrapper, isLayoutable);
    }

    /* JADX WARN: Finally extract failed */
    public final void deleteView(int reactTag) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        if (ir0.d.overrideBySynchronousMountPropsAtMountingAndroid() && this.tagToSynchronousMountProps.b(reactTag)) {
            bu2 bu2Var = this.tagToSynchronousMountProps;
            int d = wu1.d(bu2Var.k, reactTag, bu2Var.i);
            if (d >= 0) {
                Object[] objArr = bu2Var.j;
                Object obj = objArr[d];
                Object obj2 = zk2.g;
                if (obj != obj2) {
                    objArr[d] = obj2;
                    bu2Var.h = true;
                }
            }
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag ", reactTag, " for deleteView")));
            return;
        }
        if (this.viewsWithActiveTouches.contains(Integer.valueOf(reactTag))) {
            this.viewsToDeleteAfterTouchFinishes.add(Integer.valueOf(reactTag));
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
            onViewStateDeleted(nullableViewState);
        } catch (Throwable th) {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void dispatchEvent$ReactAndroid(int reactTag, String eventName, boolean canCoalesceEvent, WritableMap params, int eventCategory, long eventTimestamp) {
        eventName.getClass();
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            String str = TAG;
            Integer valueOf = Integer.valueOf(reactTag);
            wg0.a.getClass();
            if (js1.k(4)) {
                str.getClass();
                js1.n(str, 4, wg0.k("Unable to invoke event: %s for reactTag: %d", eventName, valueOf));
                return;
            }
            return;
        }
        EventEmitterWrapper eventEmitter = nullableViewState.getEventEmitter();
        if (eventEmitter == null) {
            synchronized (nullableViewState) {
                try {
                    eventEmitter = nullableViewState.getEventEmitter();
                    if (eventEmitter == null) {
                        Queue<PendingViewEvent> pendingEventQueue = nullableViewState.getPendingEventQueue();
                        if (pendingEventQueue == null) {
                            pendingEventQueue = new LinkedList<>();
                            nullableViewState.setPendingEventQueue(pendingEventQueue);
                        }
                        pendingEventQueue.add(new PendingViewEvent(eventName, params, eventCategory, canCoalesceEvent, eventTimestamp));
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        EventEmitterWrapper eventEmitterWrapper = eventEmitter;
        if (nullableViewState.getPendingEventQueue() != null) {
            synchronized (nullableViewState) {
            }
            nullableViewState.getPendingEventQueue();
        }
        if (canCoalesceEvent) {
            eventEmitterWrapper.dispatchUnique(eventName, params, eventTimestamp);
        } else {
            eventEmitterWrapper.dispatch(eventName, params, eventCategory, eventTimestamp);
        }
    }

    public final void experimental_prefetchResources(int surfaceId, String componentName, mj1 params) {
        md3 md3Var;
        componentName.getClass();
        if (this.isStopped || (md3Var = this.viewManagerRegistry) == null) {
            return;
        }
        ViewManager a = md3Var.a(componentName);
        v23 v23Var = this.context;
        if (v23Var != null) {
            a.experimental_prefetchResources(surfaceId, v23Var, params);
        } else {
            w82.r("Required value was null.");
        }
    }

    public final v23 getContext() {
        return this.context;
    }

    public final EventEmitterWrapper getEventEmitter$ReactAndroid(int reactTag) {
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState != null) {
            return nullableViewState.getEventEmitter();
        }
        return null;
    }

    public final int getSurfaceId() {
        return this.surfaceId;
    }

    public final View getView(int reactTag) {
        View view;
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState != null && (view = nullableViewState.getView()) != null) {
            return view;
        }
        int i = this.surfaceId;
        boolean z = this.isStopped;
        boolean z2 = this.isRootViewAttached;
        StringBuilder p = st2.p("Unable to find view for tag ", reactTag, ". Surface ", i, " stopped: ");
        p.append(z);
        p.append(", rootViewAttached: ");
        p.append(z2);
        throw new by0(p.toString());
    }

    public final boolean getViewExists(int tag) {
        bu2 bu2Var = this.tagSetForStoppedSurface;
        if (bu2Var != null && bu2Var.b(tag)) {
            return true;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.registryLock.readLock();
        readLock.lock();
        try {
            return this.tagToViewState.a(tag);
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: isRootViewAttached, reason: from getter */
    public final boolean getIsRootViewAttached() {
        return this.isRootViewAttached;
    }

    /* renamed from: isStopped, reason: from getter */
    public final boolean getIsStopped() {
        return this.isStopped;
    }

    public final void markActiveTouchForTag(int reactTag) {
        this.viewsWithActiveTouches.add(Integer.valueOf(reactTag));
    }

    public final void preallocateView(String componentName, int reactTag, ReadableMap props, mx2 stateWrapper, boolean isLayoutable) {
        componentName.getClass();
        props.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!this.isStopped && getNullableViewState(reactTag) == null) {
            createViewUnsafe(componentName, reactTag, props, stateWrapper, null, isLayoutable);
        }
    }

    public final void printSurfaceState() {
        int i;
        wg0.g(TAG, "Views created for surface " + this.surfaceId + ":");
        ReentrantReadWriteLock.ReadLock readLock = this.registryLock.readLock();
        readLock.lock();
        try {
            bp1 bp1Var = this.tagToViewState;
            Object[] objArr = bp1Var.c;
            long[] jArr = bp1Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((255 & j) < 128) {
                                ViewState viewState = (ViewState) objArr[(i2 << 3) + i5];
                                ViewManager<View, ?> viewManager = viewState.getViewManager();
                                String name = viewManager != null ? viewManager.getName() : null;
                                View view = viewState.getView();
                                View view2 = view != null ? (View) view.getParent() : null;
                                Integer valueOf = view2 != null ? Integer.valueOf(view2.getId()) : null;
                                String str = TAG;
                                int reactTag = viewState.getReactTag();
                                boolean isRoot = viewState.getIsRoot();
                                StringBuilder sb = new StringBuilder();
                                i = i3;
                                sb.append("<");
                                sb.append(name);
                                sb.append(" id=");
                                sb.append(reactTag);
                                sb.append(" parentTag=");
                                sb.append(valueOf);
                                sb.append(" isRoot=");
                                sb.append(isRoot);
                                sb.append(" />");
                                wg0.g(str, sb.toString());
                            } else {
                                i = i3;
                            }
                            j >>= i;
                            i5++;
                            i3 = i;
                        }
                        if (i4 != i3) {
                            break;
                        }
                    }
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            readLock.unlock();
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final void receiveCommand(int reactTag, int commandId, ReadableArray commandArgs) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            throw new RetryableMountingLayerException(st2.e(reactTag, commandId, "Unable to find viewState for tag ", " for commandId "));
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager == null) {
            throw new RetryableMountingLayerException(jv1.d(reactTag, "Unable to find viewManager for tag "));
        }
        View view = nullableViewState.getView();
        if (view == null) {
            throw new RetryableMountingLayerException(jv1.d(reactTag, "Unable to find viewState view for tag "));
        }
        viewManager.receiveCommand((ViewManager<View, ?>) view, commandId, commandArgs);
    }

    public final void receiveCommand(int reactTag, String commandId, ReadableArray commandArgs) {
        commandId.getClass();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            throw new RetryableMountingLayerException("Unable to find viewState for tag " + reactTag + " for commandId " + commandId);
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager == null) {
            throw new RetryableMountingLayerException(jv1.d(reactTag, "Unable to find viewState manager for tag "));
        }
        View view = nullableViewState.getView();
        if (view == null) {
            throw new RetryableMountingLayerException(jv1.d(reactTag, "Unable to find viewState view for tag "));
        }
        viewManager.receiveCommand((ViewManager<View, ?>) view, commandId, commandArgs);
    }

    public final void removeViewAt(int tag, int parentTag, int index) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        if (this.erroneouslyReaddedReactTags.contains(Integer.valueOf(tag))) {
            ReactSoftExceptionLogger.logSoftException(TAG, new by0(st2.g("removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [", tag, "]")));
            return;
        }
        ViewState nullableViewState = getNullableViewState(parentTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag: [", parentTag, "] for removeViewAt")));
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            w82.d(jv1.d(parentTag, "Unable to find parentView for tag "));
            return;
        }
        if (!(view instanceof ViewGroup)) {
            String str = TAG;
            String simpleName = view.getClass().getSimpleName();
            StringBuilder sb = new StringBuilder("Unable to remove a view from a non-ViewGroup ");
            sb.append(simpleName);
            sb.append(" when removing [");
            sb.append(tag);
            sb.append("] from parent [");
            ReactSoftExceptionLogger.logSoftException(str, new ReactNoCrashSoftException(st2.m(sb, parentTag, "]")));
            return;
        }
        int i = 0;
        if (SHOW_CHANGED_VIEW_HIERARCHIES) {
            String str2 = TAG;
            StringBuilder p = st2.p("removeViewAt: [", tag, "] -> [", parentTag, "] idx: ");
            p.append(index);
            p.append(" BEFORE");
            wg0.g(str2, p.toString());
            Companion.logViewHierarchy((ViewGroup) view, false);
        }
        wx0 viewGroupManager = Companion.getViewGroupManager(nullableViewState);
        View childAt = viewGroupManager.getChildAt(view, index);
        int id = childAt != null ? childAt.getId() : -1;
        of2 of2Var = new of2();
        of2Var.h = index;
        if (id != tag) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                } else if (viewGroup.getChildAt(i).getId() == tag) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                String str3 = TAG;
                StringBuilder p2 = st2.p("removeViewAt: [", tag, "] -> [", parentTag, "] @");
                p2.append(index);
                p2.append(": view already removed from parent! Children in parent: ");
                p2.append(childCount);
                wg0.g(str3, p2.toString());
                return;
            }
            Companion.logViewHierarchy(viewGroup, true);
            String str4 = TAG;
            StringBuilder p3 = st2.p("Tried to remove view [", tag, "] of parent [", parentTag, "] at index ");
            p3.append(index);
            p3.append(", but got view tag ");
            p3.append(id);
            p3.append(" - actual index of view: ");
            p3.append(i);
            ReactSoftExceptionLogger.logSoftException(str4, new ReactNoCrashSoftException(p3.toString()));
            of2Var.h = i;
        }
        try {
            viewGroupManager.removeViewAt(view, of2Var.h);
            if (SHOW_CHANGED_VIEW_HIERARCHIES) {
                UiThreadUtil.runOnUiThread(new o32(tag, parentTag, of2Var, view));
            }
        } catch (RuntimeException e) {
            int childCount2 = viewGroupManager.getChildCount(view);
            ViewGroup viewGroup2 = (ViewGroup) view;
            Companion.logViewHierarchy(viewGroup2, true);
            throw new IllegalStateException(st2.m(st2.p("Cannot remove child at index ", of2Var.h, " from parent ViewGroup [", viewGroup2.getId(), "], only "), childCount2, " children in parent. Warning: childCount may be incorrect!"), e);
        }
    }

    public final void scheduleMountItemOnViewAttach$ReactAndroid(MountItem item) {
        item.getClass();
        this.onViewAttachMountItems.add(item);
    }

    public final void sendAccessibilityEvent(int reactTag, int eventType) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        View view = nullableViewState != null ? nullableViewState.getView() : null;
        if (view == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag ", reactTag, " for sendAccessibilityEvent")));
        } else {
            view.sendAccessibilityEvent(eventType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void setJSResponder(int reactTag, int initialReactTag, boolean blockNativeResponder) {
        try {
            UiThreadUtil.assertOnUiThread();
            if (this.isStopped) {
                return;
            }
            x21 x21Var = this.jsResponderHandler;
            if (x21Var == null) {
                return;
            }
            if (!blockNativeResponder) {
                x21Var.a = initialReactTag;
                ViewParent viewParent = x21Var.b;
                if (viewParent != null) {
                    viewParent.requestDisallowInterceptTouchEvent(false);
                }
                x21Var.b = null;
                return;
            }
            ViewState nullableViewState = getNullableViewState(reactTag);
            View view = nullableViewState != null ? nullableViewState.getView() : 0;
            if (view == 0) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + reactTag + " for setJSResponder"));
                return;
            }
            if (initialReactTag != reactTag && (view instanceof ViewParent)) {
                ViewParent viewParent2 = (ViewParent) view;
                x21Var.a = initialReactTag;
                ViewParent viewParent3 = x21Var.b;
                if (viewParent3 != null) {
                    viewParent3.requestDisallowInterceptTouchEvent(false);
                }
                x21Var.b = null;
                viewParent2.requestDisallowInterceptTouchEvent(true);
                x21Var.b = viewParent2;
                return;
            }
            if (nullableViewState.getIsRoot()) {
                SoftAssertions.assertUnreachable("Cannot block native responder on [" + reactTag + "] that is a root view");
            }
            ViewParent parent = view.getParent();
            x21Var.a = initialReactTag;
            ViewParent viewParent4 = x21Var.b;
            if (viewParent4 != null) {
                viewParent4.requestDisallowInterceptTouchEvent(false);
            }
            x21Var.b = null;
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                x21Var.b = parent;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void stopSurface() {
        wg0.g(TAG, "Stopping surface [" + this.surfaceId + "]");
        if (this.isStopped) {
            return;
        }
        this.isStopped = true;
        ReentrantReadWriteLock.ReadLock readLock = this.registryLock.readLock();
        readLock.lock();
        try {
            bp1 bp1Var = this.tagToViewState;
            Object[] objArr = bp1Var.c;
            long[] jArr = bp1Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                ViewState viewState = (ViewState) objArr[(i << 3) + i3];
                                mx2 stateWrapper = viewState.getStateWrapper();
                                if (stateWrapper != null) {
                                    stateWrapper.destroyState();
                                }
                                viewState.setStateWrapper(null);
                                EventEmitterWrapper eventEmitter = viewState.getEventEmitter();
                                if (eventEmitter != null) {
                                    eventEmitter.destroy();
                                }
                                viewState.setEventEmitter(null);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            readLock.unlock();
            ek1 ek1Var = new ek1(18, this);
            if (UiThreadUtil.isOnUiThread()) {
                ek1Var.run();
            } else {
                UiThreadUtil.runOnUiThread(ek1Var);
            }
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final void storeSynchronousMountPropsOverride(int reactTag, ReadableMap props) {
        props.getClass();
        if (ir0.d.overrideBySynchronousMountPropsAtMountingAndroid()) {
            Companion companion = Companion;
            Map animatedPropsMap = companion.getAnimatedPropsMap(props);
            Map map = (Map) this.tagToSynchronousMountProps.c(reactTag);
            if (map == null) {
                map = new LinkedHashMap();
            }
            companion.clearAnimatedNullPropsMapKeys(props, map);
            map.putAll(animatedPropsMap);
            boolean isEmpty = map.isEmpty();
            bu2 bu2Var = this.tagToSynchronousMountProps;
            if (!isEmpty) {
                SurfaceMountingManagerKt.set(bu2Var, reactTag, map);
                return;
            }
            int d = wu1.d(bu2Var.k, reactTag, bu2Var.i);
            if (d >= 0) {
                Object[] objArr = bu2Var.j;
                Object obj = objArr[d];
                Object obj2 = zk2.g;
                if (obj != obj2) {
                    objArr[d] = obj2;
                    bu2Var.h = true;
                }
            }
        }
    }

    public final void sweepActiveTouchForTag(int reactTag) {
        this.viewsWithActiveTouches.remove(Integer.valueOf(reactTag));
        if (this.viewsToDeleteAfterTouchFinishes.contains(Integer.valueOf(reactTag))) {
            this.viewsToDeleteAfterTouchFinishes.remove(Integer.valueOf(reactTag));
            deleteView(reactTag);
        }
    }

    public final void updateEventEmitter$ReactAndroid(int reactTag, EventEmitterWrapper eventEmitter) {
        eventEmitter.getClass();
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            bp1 bp1Var = this.tagToViewState;
            Object c = bp1Var.c(reactTag);
            if (c == null) {
                ViewState viewState = new ViewState(reactTag, null, null, false, 14, null);
                bp1Var.f(reactTag, viewState);
                c = viewState;
            }
            ViewState viewState2 = (ViewState) c;
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
            EventEmitterWrapper eventEmitter2 = viewState2.getEventEmitter();
            synchronized (viewState2) {
                try {
                    viewState2.setEventEmitter(eventEmitter);
                    Queue<PendingViewEvent> pendingEventQueue = viewState2.getPendingEventQueue();
                    if (pendingEventQueue != null) {
                        Iterator<T> it = pendingEventQueue.iterator();
                        while (it.hasNext()) {
                            ((PendingViewEvent) it.next()).dispatch(eventEmitter);
                        }
                    }
                    viewState2.setPendingEventQueue(null);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (a21.h(eventEmitter2, eventEmitter) || eventEmitter2 == null) {
                return;
            }
            eventEmitter2.destroy();
        } finally {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateLayout(int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14) {
        /*
            r6 = this;
            boolean r0 = r6.isStopped
            if (r0 == 0) goto L6
            goto L90
        L6:
            com.facebook.react.fabric.mounting.SurfaceMountingManager$ViewState r0 = r6.getNullableViewState(r7)
            java.lang.String r1 = " for updateLayout"
            java.lang.String r2 = "Unable to find viewState for tag "
            java.lang.String r3 = "SurfaceMountingManager:MissingViewState"
            if (r0 != 0) goto L1f
            com.facebook.react.bridge.ReactNoCrashSoftException r6 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r7 = defpackage.st2.g(r2, r7, r1)
            r6.<init>(r7)
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r3, r6)
            return
        L1f:
            boolean r7 = r0.getIsRoot()
            if (r7 == 0) goto L27
            goto L90
        L27:
            android.view.View r7 = r0.getView()
            if (r7 != 0) goto L2e
            goto L90
        L2e:
            r0 = 0
            r4 = 1
            if (r14 == r4) goto L37
            r5 = 2
            if (r14 == r5) goto L38
            r4 = r5
            goto L38
        L37:
            r4 = r0
        L38:
            r7.setLayoutDirection(r4)
            r14 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r14)
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r14)
            r7.measure(r4, r14)
            android.view.ViewParent r14 = r7.getParent()
            boolean r4 = r14 instanceof defpackage.tj2
            if (r4 == 0) goto L53
            r14.requestLayout()
        L53:
            com.facebook.react.fabric.mounting.SurfaceMountingManager$ViewState r6 = r6.getNullableViewState(r8)
            if (r6 != 0) goto L66
            com.facebook.react.bridge.ReactNoCrashSoftException r6 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r8 = defpackage.st2.g(r2, r8, r1)
            r6.<init>(r8)
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r3, r6)
            goto L76
        L66:
            com.facebook.react.uimanager.ViewManager r8 = r6.getViewManager()
            if (r8 == 0) goto L76
            com.facebook.react.uimanager.ViewManager r6 = r6.getViewManager()
            r6.getClass()
            wx0 r6 = (defpackage.wx0) r6
            goto L77
        L76:
            r6 = 0
        L77:
            if (r6 == 0) goto L7f
            boolean r6 = r6.needsCustomLayoutForChildren()
            if (r6 != 0) goto L84
        L7f:
            int r11 = r11 + r9
            int r12 = r12 + r10
            r7.layout(r9, r10, r11, r12)
        L84:
            if (r13 != 0) goto L87
            r0 = 4
        L87:
            int r6 = r7.getVisibility()
            if (r6 == r0) goto L90
            r7.setVisibility(r0)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.fabric.mounting.SurfaceMountingManager.updateLayout(int, int, int, int, int, int, int, int):void");
    }

    public final void updateOverflowInset(int reactTag, int overflowInsetLeft, int overflowInsetTop, int overflowInsetRight, int overflowInsetBottom) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag ", reactTag, " for updateOverflowInset")));
            return;
        }
        if (nullableViewState.getIsRoot()) {
            return;
        }
        KeyEvent.Callback view = nullableViewState.getView();
        if (view == null) {
            w82.d(jv1.d(reactTag, "Unable to find View for tag: "));
        } else if (view instanceof ga2) {
            ((ga2) view).e(overflowInsetLeft, overflowInsetTop, overflowInsetRight, overflowInsetBottom);
        }
    }

    public final void updatePadding(int reactTag, int left, int top, int right, int bottom) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag ", reactTag, " for updatePadding")));
            return;
        }
        if (nullableViewState.getIsRoot()) {
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            w82.d(jv1.d(reactTag, "Unable to find View for tag: "));
            return;
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager != null) {
            viewManager.setPadding(view, left, top, right, bottom);
        } else {
            ka1.i("Unable to find ViewManager for view: ", nullableViewState);
        }
    }

    public final void updateProps(int reactTag, ReadableMap props) {
        props.getClass();
        updateProps(reactTag, props, false);
    }

    public final void updatePropsSynchronously(int reactTag, ReadableMap props) {
        props.getClass();
        updateProps(reactTag, props, true);
    }

    public final void updateState(int reactTag, mx2 stateWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(st2.g("Unable to find viewState for tag ", reactTag, " for updateState")));
            return;
        }
        mx2 stateWrapper2 = nullableViewState.getStateWrapper();
        nullableViewState.setStateWrapper(stateWrapper);
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager == null) {
            w82.d(jv1.d(reactTag, "Unable to find ViewManager for tag: "));
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            w82.r("Required value was null.");
            return;
        }
        Object updateState = viewManager.updateState(view, nullableViewState.getCurrentProps(), stateWrapper);
        if (updateState != null) {
            viewManager.updateExtraData(view, updateState);
        }
        if (stateWrapper2 != null) {
            stateWrapper2.destroyState();
        }
    }
}
