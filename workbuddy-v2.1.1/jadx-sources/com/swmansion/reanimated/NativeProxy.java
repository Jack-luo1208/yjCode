package com.swmansion.reanimated;

import android.content.ContentResolver;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.soloader.SoLoader;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.css.CSSPlatformTransitionsManager;
import com.swmansion.reanimated.keyboard.KeyboardAnimationManager;
import com.swmansion.reanimated.keyboard.KeyboardWorkletWrapper;
import com.swmansion.reanimated.nativeProxy.AnimationFrameCallback;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import com.swmansion.reanimated.nativeProxy.SensorSetter;
import com.swmansion.reanimated.nativeProxy.SynchronousPropsBufferParser;
import com.swmansion.reanimated.pseudoSelectors.ExtraWindowObserverBridge;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import com.swmansion.reanimated.sensor.ReanimatedSensorContainer;
import com.swmansion.reanimated.sensor.ReanimatedSensorType;
import defpackage.a21;
import defpackage.bq2;
import defpackage.by0;
import defpackage.cj2;
import defpackage.e0;
import defpackage.f00;
import defpackage.fq1;
import defpackage.gy2;
import defpackage.jo0;
import defpackage.jr0;
import defpackage.ka1;
import defpackage.q;
import defpackage.qz2;
import defpackage.rs0;
import defpackage.st2;
import defpackage.wa2;
import defpackage.wk0;
import defpackage.x42;
import defpackage.xp;
import defpackage.xt0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0002Ã\u0001\b\u0016\u0018\u0000 Õ\u00012\u00020\u0001:\u0004Õ\u0001Ö\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086 ¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\b2\u0006\u0010 \u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0004¢\u0006\u0004\b*\u0010\nJ\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u001d\u001a\u00020\u0010H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020+H\u0007¢\u0006\u0004\b2\u00103J/\u00109\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0010H\u0007¢\u0006\u0004\b;\u0010<JO\u0010E\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00102\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020?2\u0006\u00104\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u0012H\u0007¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u0010H\u0007¢\u0006\u0004\bG\u0010$J\u001f\u0010J\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u0010H\u0007¢\u0006\u0004\bJ\u0010$J\u000f\u0010L\u001a\u00020KH\u0007¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020NH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u0010H\u0007¢\u0006\u0004\bS\u0010TJ'\u0010X\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00102\u0006\u0010W\u001a\u00020VH\u0007¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\u0010H\u0007¢\u0006\u0004\b[\u0010<J'\u0010`\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u0012H\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\b2\u0006\u0010b\u001a\u00020\u0010H\u0007¢\u0006\u0004\bc\u0010<J\u000f\u0010d\u001a\u00020\u0012H\u0007¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\bH\u0007¢\u0006\u0004\bf\u0010\nJ(\u0010l\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020K2\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020jH\u0082 ¢\u0006\u0004\bl\u0010mJ \u0010n\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\bn\u0010\u0014J\u0010\u0010o\u001a\u00020\bH\u0082 ¢\u0006\u0004\bo\u0010\nJ\u0010\u0010p\u001a\u00020\bH\u0082 ¢\u0006\u0004\bp\u0010\nJ\u0010\u0010q\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\bq\u0010eJ\u0010\u0010r\u001a\u00020\bH\u0082 ¢\u0006\u0004\br\u0010\nJ\u0010\u0010s\u001a\u00020\bH\u0082 ¢\u0006\u0004\bs\u0010\nJ\u0010\u0010t\u001a\u00020\bH\u0082 ¢\u0006\u0004\bt\u0010\nJ,\u0010y\u001a\u00028\u0000\"\u0004\b\u0000\u0010u2\u0006\u0010v\u001a\u00028\u00002\f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00000wH\u0082\b¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\bH\u0002¢\u0006\u0004\b{\u0010\nJ\u000f\u0010|\u001a\u00020\bH\u0002¢\u0006\u0004\b|\u0010\nJ\u000f\u0010}\u001a\u00020\bH\u0002¢\u0006\u0004\b}\u0010\nJ\u001a\u0010\u007f\u001a\u0004\u0018\u00010~2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020~H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J.\u0010\u0082\u0001\u001a\u00020\b2\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0081\u0001\u001a\u00020~2\u0007\u0010\u0086\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0087\u0001J\u001b\u0010\u0088\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020~H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001f\u0010\u0090\u0001\u001a\u00020j8\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R&\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0094\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0019\u0010ª\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0017\u0010¬\u0001\u001a\u00020\u00108\u0002X\u0082D¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R<\u0010¯\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010®\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@EX\u0084\u000e¢\u0006\u001e\n\u0006\b¯\u0001\u0010°\u0001\u0012\u0005\b´\u0001\u0010\n\u001a\u0005\b±\u0001\u0010)\"\u0006\b²\u0001\u0010³\u0001R\u0018\u0010¶\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010¹\u0001\u001a\u00030¸\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001e\u0010»\u0001\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u000f\n\u0006\b»\u0001\u0010¼\u0001\u0012\u0005\b½\u0001\u0010\nR\u0017\u0010¾\u0001\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010«\u0001R%\u0010Á\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030À\u00010¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001f\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bÄ\u0001\u0010Å\u0001\u0012\u0005\bÆ\u0001\u0010\nR \u0010Ë\u0001\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R+\u0010Ñ\u0001\u001a\r Í\u0001*\u0005\u0018\u00010Ì\u00010Ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010È\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R#\u0010Ô\u0001\u001a\u0005\u0018\u00010Ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÒ\u0001\u0010È\u0001\u001a\u0006\bÓ\u0001\u0010Ð\u0001¨\u0006×\u0001"}, d2 = {"Lcom/swmansion/reanimated/NativeProxy;", "", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "Lcom/swmansion/reanimated/NodesManager;", "nodesManager", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/swmansion/reanimated/NodesManager;)V", "", "installJSIBindings", "()V", "Lcom/facebook/jni/HybridData;", "getHybridData", "()Lcom/facebook/jni/HybridData;", "", "eventName", "", "emitterReactTag", "", "isAnyHandlerWaitingForEvent", "(Ljava/lang/String;I)Z", "performOperations", "performNonLayoutOperations", "invalidate", "", "tags", "isBatchQueued", "releaseViewTransitions", "([IZ)V", "tag", "selector", "Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;", "callback", "attachPseudoSelector", "(IILcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;)V", "detachPseudoSelector", "(II)V", "Lcom/swmansion/reanimated/nativeProxy/AnimationFrameCallback;", "requestRender", "(Lcom/swmansion/reanimated/nativeProxy/AnimationFrameCallback;)V", "getReanimatedJavaVersion", "()Ljava/lang/String;", "checkCppVersion", "", "obtainMountedViewProps", "(I)[D", "preserveMountedTags", "([I)Z", "intBuffer", "doubleBuffer", "synchronouslyUpdateUIProps", "([I[D)V", "easingId", "easingType", "", "easingPointsX", "easingPointsY", "cssDefineEasing", "(II[F[F)V", "cssUndefineEasing", "(I)V", "viewTag", "propertyId", "", "fromValue", "toValue", "durationMs", "startTimestampMs", "persistent", "cssAnimateTransition", "(IIDDDDIZ)Z", "cssRemoveTransition", "handlerTag", "newState", "setGestureState", "", "getAnimationTimestamp", "()J", "Lcom/swmansion/reanimated/nativeProxy/EventHandler;", "handler", "registerEventHandler", "(Lcom/swmansion/reanimated/nativeProxy/EventHandler;)V", "sensorType", "isSensorAvailable", "(I)Z", "interval", "Lcom/swmansion/reanimated/nativeProxy/SensorSetter;", "setter", "registerSensor", "(IILcom/swmansion/reanimated/nativeProxy/SensorSetter;)I", "sensorId", "unregisterSensor", "Lcom/swmansion/reanimated/keyboard/KeyboardWorkletWrapper;", "keyboardWorkletWrapper", "isStatusBarTranslucent", "isNavigationBarTranslucent", "subscribeForKeyboardEvents", "(Lcom/swmansion/reanimated/keyboard/KeyboardWorkletWrapper;ZZ)I", "listenerId", "unsubscribeFromKeyboardEvents", "getIsReducedMotion", "()Z", "maybeFlushUIUpdatesQueue", "jsContext", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "jsCallInvokerHolder", "Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "initHybrid", "(JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;Lcom/facebook/react/fabric/FabricUIManager;)Lcom/facebook/jni/HybridData;", "isAnyHandlerWaitingForEventCpp", "performOperationsCpp", "performNonLayoutOperationsCpp", "hasSynchronousWritesTracker", "rewriteSynchronousProps", "invalidateCpp", "toggleSlowAnimationsOnUIRuntime", "T", "fallback", "Lkotlin/Function0;", "block", "ifNotInvalidated", "(Ljava/lang/Object;Ljr0;)Ljava/lang/Object;", "toggleSlowAnimations", "addDevMenuOption", "releasePendingViewTransitions", "Landroid/view/View;", "resolveViewOrNull", "(I)Landroid/view/View;", "view", "endViewTransitions", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "parent", "maxHolds", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "isScreenContainer", "(Landroid/view/View;)Z", "mNodesManager", "Lcom/swmansion/reanimated/NodesManager;", "getMNodesManager", "()Lcom/swmansion/reanimated/NodesManager;", "setMNodesManager", "(Lcom/swmansion/reanimated/NodesManager;)V", "mFabricUIManager", "Lcom/facebook/react/fabric/FabricUIManager;", "getMFabricUIManager", "()Lcom/facebook/react/fabric/FabricUIManager;", "Ljava/lang/ref/WeakReference;", "mContext", "Ljava/lang/ref/WeakReference;", "getMContext", "()Ljava/lang/ref/WeakReference;", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorContainer;", "reanimatedSensorContainer", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorContainer;", "Lxt0;", "gestureHandlerStateManager", "Lxt0;", "Lcom/swmansion/reanimated/keyboard/KeyboardAnimationManager;", "keyboardAnimationManager", "Lcom/swmansion/reanimated/keyboard/KeyboardAnimationManager;", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager;", "pseudoSelectorManager", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager;", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager;", "cssPlatformTransitionsManager", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager;", "firstUptime", "J", "slowAnimationsEnabled", "Z", "animationsDragFactor", "I", "value", "cppVersion", "Ljava/lang/String;", "getCppVersion", "setCppVersion", "(Ljava/lang/String;)V", "getCppVersion$annotations", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mInvalidated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "mNativeStateLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "tracksSynchronousWrites", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/swmansion/reanimated/NativeProxy$CarrierBatch;", "pendingViewTransitionReleases", "Ljava/util/concurrent/ConcurrentHashMap;", "com/swmansion/reanimated/NativeProxy$mountListener$1", "mountListener", "Lcom/swmansion/reanimated/NativeProxy$mountListener$1;", "getMountListener$annotations", "mountingManager$delegate", "Lkotlin/Lazy;", "getMountingManager", "()Ljava/lang/Object;", "mountingManager", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "updatePropsSynchronouslyMethod$delegate", "getUpdatePropsSynchronouslyMethod", "()Ljava/lang/reflect/Method;", "updatePropsSynchronouslyMethod", "getViewExistsMethod$delegate", "getGetViewExistsMethod", "getViewExistsMethod", "Companion", "CarrierBatch", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class NativeProxy {
    private final int animationsDragFactor;
    private String cppVersion;
    private final CSSPlatformTransitionsManager cssPlatformTransitionsManager;
    private long firstUptime;
    private final xt0 gestureHandlerStateManager;

    /* renamed from: getViewExistsMethod$delegate, reason: from kotlin metadata */
    private final Lazy getViewExistsMethod;
    private final KeyboardAnimationManager keyboardAnimationManager;
    private final WeakReference<ReactApplicationContext> mContext;
    private final FabricUIManager mFabricUIManager;
    private final HybridData mHybridData;
    private final AtomicBoolean mInvalidated;
    private final ReentrantReadWriteLock mNativeStateLock;
    private NodesManager mNodesManager;
    private final NativeProxy$mountListener$1 mountListener;

    /* renamed from: mountingManager$delegate, reason: from kotlin metadata */
    private final Lazy mountingManager;
    private final ConcurrentHashMap<Integer, CarrierBatch> pendingViewTransitionReleases;
    private final PseudoSelectorManager pseudoSelectorManager;
    private final ReanimatedSensorContainer reanimatedSensorContainer;
    private boolean slowAnimationsEnabled;
    private final boolean tracksSynchronousWrites;

    /* renamed from: updatePropsSynchronouslyMethod$delegate, reason: from kotlin metadata */
    private final Lazy updatePropsSynchronouslyMethod;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.swmansion.reanimated.NativeProxy$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends rs0 implements jr0 {
        public AnonymousClass1(Object obj) {
            super(0, obj, NativeProxy.class, "getAnimationTimestamp", "getAnimationTimestamp()J", 0);
        }

        @Override // defpackage.jr0
        public final Long invoke() {
            return Long.valueOf(((NativeProxy) this.receiver).getAnimationTimestamp());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/swmansion/reanimated/NativeProxy$CarrierBatch;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_QUEUED", "QUEUED", "IN_NEXT_DISPATCH", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CarrierBatch {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CarrierBatch[] $VALUES;
        public static final CarrierBatch NOT_QUEUED = new CarrierBatch("NOT_QUEUED", 0);
        public static final CarrierBatch QUEUED = new CarrierBatch("QUEUED", 1);
        public static final CarrierBatch IN_NEXT_DISPATCH = new CarrierBatch("IN_NEXT_DISPATCH", 2);

        private static final /* synthetic */ CarrierBatch[] $values() {
            return new CarrierBatch[]{NOT_QUEUED, QUEUED, IN_NEXT_DISPATCH};
        }

        static {
            CarrierBatch[] $values = $values();
            $VALUES = $values;
            $ENTRIES = wa2.q($values);
        }

        private CarrierBatch(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CarrierBatch valueOf(String str) {
            return (CarrierBatch) Enum.valueOf(CarrierBatch.class, str);
        }

        public static CarrierBatch[] values() {
            return (CarrierBatch[]) $VALUES.clone();
        }
    }

    static {
        SoLoader.m("reanimated");
    }

    public NativeProxy(ReactApplicationContext reactApplicationContext, NodesManager nodesManager) {
        reactApplicationContext.getClass();
        nodesManager.getClass();
        this.firstUptime = SystemClock.uptimeMillis();
        this.animationsDragFactor = 10;
        this.mInvalidated = new AtomicBoolean(false);
        this.mNativeStateLock = new ReentrantReadWriteLock();
        this.pendingViewTransitionReleases = new ConcurrentHashMap<>();
        this.mountListener = new NativeProxy$mountListener$1(this);
        this.mountingManager = new qz2(new fq1(this, 0));
        this.updatePropsSynchronouslyMethod = new qz2(new fq1(this, 1));
        this.getViewExistsMethod = new qz2(new fq1(this, 2));
        reactApplicationContext.assertOnJSQueueThread();
        WeakReference<ReactApplicationContext> weakReference = new WeakReference<>(reactApplicationContext);
        this.mContext = weakReference;
        this.reanimatedSensorContainer = new ReanimatedSensorContainer(weakReference);
        this.keyboardAnimationManager = new KeyboardAnimationManager(weakReference);
        addDevMenuOption();
        try {
            x42 x42Var = RNGestureHandlerModule.Companion;
        } catch (ClassCastException | ClassNotFoundException unused) {
        }
        if (reactApplicationContext.getNativeModule(RNGestureHandlerModule.class) != null) {
            throw new ClassCastException();
        }
        this.mNodesManager = nodesManager;
        UIManager E = a21.E(reactApplicationContext);
        E.getClass();
        FabricUIManager fabricUIManager = (FabricUIManager) E;
        this.mFabricUIManager = fabricUIManager;
        this.pseudoSelectorManager = new PseudoSelectorManager(fabricUIManager, this.mContext);
        this.cssPlatformTransitionsManager = new CSSPlatformTransitionsManager(fabricUIManager, this.mContext, new AnonymousClass1(this));
        CallInvokerHolder jSCallInvokerHolder = reactApplicationContext.getJSCallInvokerHolder();
        jSCallInvokerHolder.getClass();
        JavaScriptContextHolder javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder();
        javaScriptContextHolder.getClass();
        this.mHybridData = initHybrid(javaScriptContextHolder.getContext(), (CallInvokerHolderImpl) jSCallInvokerHolder, fabricUIManager);
        this.tracksSynchronousWrites = hasSynchronousWritesTracker();
        fabricUIManager.addUIManagerEventListener(this.mountListener);
    }

    private final void addDevMenuOption() {
        ReactApplicationContext reactApplicationContext = this.mContext.get();
        reactApplicationContext.getClass();
        DevMenuUtils.addDevMenuOption(reactApplicationContext, new ka1(this));
    }

    private final void endViewTransitions(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        endViewTransitions(viewGroup, view, bq2.O(bq2.S(viewGroup, new xp(13))));
    }

    private final void endViewTransitions(ViewGroup parent, View view, int maxHolds) {
        for (int i = 0; i < maxHolds; i++) {
            try {
                parent.endViewTransition(view);
            } catch (RuntimeException e) {
                Log.e(ExtraWindowObserverBridge.TAG, "Failed to end the view transition of " + view.getId() + " in " + parent.getClass().getName(), e);
            }
        }
        if (!(view instanceof ViewGroup) || isScreenContainer(view)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        e0 e0Var = new e0(3, viewGroup);
        while (e0Var.hasNext()) {
            endViewTransitions(viewGroup, (View) e0Var.next(), maxHolds);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewParent endViewTransitions$lambda$9(ViewParent viewParent) {
        viewParent.getClass();
        return viewParent.getParent();
    }

    public static /* synthetic */ void getCppVersion$annotations() {
    }

    private final Method getGetViewExistsMethod() {
        return (Method) this.getViewExistsMethod.getValue();
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    private static /* synthetic */ void getMountListener$annotations() {
    }

    private final Object getMountingManager() {
        Object value = this.mountingManager.getValue();
        value.getClass();
        return value;
    }

    private final Method getUpdatePropsSynchronouslyMethod() {
        return (Method) this.updatePropsSynchronouslyMethod.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method getViewExistsMethod_delegate$lambda$20(NativeProxy nativeProxy) {
        Object cj2Var;
        try {
            cj2Var = nativeProxy.getMountingManager().getClass().getMethod("getViewExists", Integer.TYPE);
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (cj2Var instanceof cj2) {
            cj2Var = null;
        }
        return (Method) cj2Var;
    }

    private final native boolean hasSynchronousWritesTracker();

    private final <T> T ifNotInvalidated(T fallback, jr0 block) {
        ReentrantReadWriteLock.ReadLock readLock = this.mNativeStateLock.readLock();
        if (!readLock.tryLock()) {
            return fallback;
        }
        try {
            return this.mInvalidated.get() ? fallback : (T) block.invoke();
        } finally {
            readLock.unlock();
        }
    }

    private final native HybridData initHybrid(long jsContext, CallInvokerHolderImpl jsCallInvokerHolder, FabricUIManager fabricUIManager);

    private final native void invalidateCpp();

    private final native boolean isAnyHandlerWaitingForEventCpp(String eventName, int emitterReactTag);

    private final boolean isScreenContainer(View view) {
        Iterator it = bq2.S(view.getClass(), new xp(14)).iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).getName().equals("com.swmansion.rnscreens.ScreenContainer")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class isScreenContainer$lambda$12(Class cls) {
        cls.getClass();
        return cls.getSuperclass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object mountingManager_delegate$lambda$15(NativeProxy nativeProxy) {
        Field declaredField = FabricUIManager.class.getDeclaredField("mMountingManager");
        declaredField.setAccessible(true);
        return declaredField.get(nativeProxy.mFabricUIManager);
    }

    private final native void performNonLayoutOperationsCpp();

    private final native void performOperationsCpp();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerEventHandler$lambda$22(NativeProxy nativeProxy) {
        NodesManager nodesManager = nativeProxy.mNodesManager;
        nodesManager.getClass();
        return nodesManager.isInDrawPass$react_native_reanimated_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerEventHandler$lambda$23(NativeProxy nativeProxy, jr0 jr0Var) {
        jr0Var.getClass();
        ReentrantReadWriteLock.ReadLock readLock = nativeProxy.mNativeStateLock.readLock();
        if (readLock.tryLock()) {
            try {
                if (!nativeProxy.mInvalidated.get()) {
                    jr0Var.invoke();
                }
            } finally {
                readLock.unlock();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releasePendingViewTransitions() {
        for (Map.Entry<Integer, CarrierBatch> entry : this.pendingViewTransitionReleases.entrySet()) {
            entry.getClass();
            Map.Entry<Integer, CarrierBatch> entry2 = entry;
            Integer key = entry2.getKey();
            key.getClass();
            Integer num = key;
            CarrierBatch value = entry2.getValue();
            value.getClass();
            CarrierBatch carrierBatch = value;
            View resolveViewOrNull = resolveViewOrNull(num.intValue());
            if (resolveViewOrNull != null) {
                endViewTransitions(resolveViewOrNull);
            }
            if (resolveViewOrNull == null || carrierBatch == CarrierBatch.IN_NEXT_DISPATCH) {
                this.pendingViewTransitionReleases.remove(num, carrierBatch);
            }
        }
    }

    private final View resolveViewOrNull(int tag) {
        try {
            return this.mFabricUIManager.resolveView(tag);
        } catch (by0 unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void rewriteSynchronousProps();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synchronouslyUpdateUIProps$lambda$21(NativeProxy nativeProxy, int i, JavaOnlyMap javaOnlyMap) {
        Method getViewExistsMethod;
        javaOnlyMap.getClass();
        try {
            getViewExistsMethod = nativeProxy.getGetViewExistsMethod();
        } catch (Exception e) {
            e = e;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            Log.w(ExtraWindowObserverBridge.TAG, "synchronouslyUpdateUIProps failed for tag " + i + ": " + e);
        }
        if (getViewExistsMethod != null ? a21.h(getViewExistsMethod.invoke(nativeProxy.getMountingManager(), Integer.valueOf(i)), Boolean.FALSE) : false) {
            return Unit.INSTANCE;
        }
        nativeProxy.getUpdatePropsSynchronouslyMethod().invoke(nativeProxy.getMountingManager(), Integer.valueOf(i), javaOnlyMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleSlowAnimations() {
        boolean z = this.slowAnimationsEnabled;
        this.slowAnimationsEnabled = !z;
        if (!z) {
            this.firstUptime = SystemClock.uptimeMillis();
        }
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        nodesManager.enableSlowAnimations(this.slowAnimationsEnabled, this.animationsDragFactor);
        this.cssPlatformTransitionsManager.enableSlowAnimations(this.slowAnimationsEnabled, this.animationsDragFactor);
        ReentrantReadWriteLock.ReadLock readLock = this.mNativeStateLock.readLock();
        if (readLock.tryLock()) {
            try {
                if (this.mInvalidated.get()) {
                    return;
                }
                toggleSlowAnimationsOnUIRuntime();
            } finally {
                readLock.unlock();
            }
        }
    }

    private final native void toggleSlowAnimationsOnUIRuntime();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method updatePropsSynchronouslyMethod_delegate$lambda$18(NativeProxy nativeProxy) {
        Method[] methods = nativeProxy.getMountingManager().getClass().getMethods();
        methods.getClass();
        for (Method method : methods) {
            String name = method.getName();
            name.getClass();
            if (gy2.D0(name, "updatePropsSynchronously", false) && method.getParameterTypes().length == 2) {
                method.setAccessible(true);
                return method;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void attachPseudoSelector(int tag, int selector, PseudoSelectorCallback callback) {
        callback.getClass();
        this.pseudoSelectorManager.attach(tag, selector, callback);
    }

    public final void checkCppVersion() {
        if (this.cppVersion == null) {
            ka1.d("[Reanimated] Java side failed to resolve C++ code version. See https://docs.swmansion.com/react-native-reanimated/docs/guides/troubleshooting#java-side-failed-to-resolve-c-code-version for more information.");
            return;
        }
        String reanimatedJavaVersion = getReanimatedJavaVersion();
        if (a21.h(this.cppVersion, reanimatedJavaVersion)) {
            return;
        }
        ka1.d(st2.l("[Reanimated] Mismatch between Java code version and C++ code version (", reanimatedJavaVersion, " vs. ", this.cppVersion, " respectively). See https://docs.swmansion.com/react-native-reanimated/docs/guides/troubleshooting#mismatch-between-java-code-version-and-c-code-version for more information."));
    }

    public final boolean cssAnimateTransition(int viewTag, int propertyId, double fromValue, double toValue, double durationMs, double startTimestampMs, int easingId, boolean persistent) {
        return this.cssPlatformTransitionsManager.animateTransition(viewTag, propertyId, fromValue, toValue, durationMs, startTimestampMs, easingId, persistent);
    }

    public final void cssDefineEasing(int easingId, int easingType, float[] easingPointsX, float[] easingPointsY) {
        easingPointsX.getClass();
        easingPointsY.getClass();
        this.cssPlatformTransitionsManager.defineEasing(easingId, easingType, easingPointsX, easingPointsY);
    }

    public final void cssRemoveTransition(int viewTag, int propertyId) {
        this.cssPlatformTransitionsManager.removeTransition(viewTag, propertyId);
    }

    public final void cssUndefineEasing(int easingId) {
        this.cssPlatformTransitionsManager.undefineEasing(easingId);
    }

    public final void detachPseudoSelector(int tag, int selector) {
        this.pseudoSelectorManager.detach(tag, selector);
    }

    public final long getAnimationTimestamp() {
        if (!this.slowAnimationsEnabled) {
            return SystemClock.uptimeMillis();
        }
        return ((SystemClock.uptimeMillis() - this.firstUptime) / this.animationsDragFactor) + this.firstUptime;
    }

    public final String getCppVersion() {
        return this.cppVersion;
    }

    /* renamed from: getHybridData, reason: from getter */
    public final HybridData getMHybridData() {
        return this.mHybridData;
    }

    public final boolean getIsReducedMotion() {
        ReactApplicationContext reactApplicationContext = this.mContext.get();
        reactApplicationContext.getClass();
        ContentResolver contentResolver = reactApplicationContext.getContentResolver();
        contentResolver.getClass();
        return Settings.Global.getFloat(contentResolver, "transition_animation_scale", 1.0f) == 0.0f;
    }

    public final WeakReference<ReactApplicationContext> getMContext() {
        return this.mContext;
    }

    public final FabricUIManager getMFabricUIManager() {
        return this.mFabricUIManager;
    }

    public final NodesManager getMNodesManager() {
        return this.mNodesManager;
    }

    public final String getReanimatedJavaVersion() {
        return BuildConfig.REANIMATED_VERSION_JAVA;
    }

    public final native void installJSIBindings();

    public final void invalidate() {
        if (this.mInvalidated.getAndSet(true)) {
            return;
        }
        this.mFabricUIManager.removeUIManagerEventListener(this.mountListener);
        this.pseudoSelectorManager.invalidate();
        this.cssPlatformTransitionsManager.invalidate();
        ReentrantReadWriteLock reentrantReadWriteLock = this.mNativeStateLock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.mHybridData.isValid()) {
                invalidateCpp();
            }
        } finally {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final boolean isAnyHandlerWaitingForEvent(String eventName, int emitterReactTag) {
        eventName.getClass();
        ReentrantReadWriteLock.ReadLock readLock = this.mNativeStateLock.readLock();
        if (!readLock.tryLock()) {
            return false;
        }
        try {
            if (this.mInvalidated.get()) {
                return false;
            }
            return isAnyHandlerWaitingForEventCpp(eventName, emitterReactTag);
        } finally {
            readLock.unlock();
        }
    }

    public final boolean isSensorAvailable(int sensorType) {
        return this.reanimatedSensorContainer.isSensorAvailable(ReanimatedSensorType.INSTANCE.getInstanceById(sensorType));
    }

    public final void maybeFlushUIUpdatesQueue() {
        UiThreadUtil.assertOnUiThread();
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        if (nodesManager.isAnimationRunning()) {
            return;
        }
        NodesManager nodesManager2 = this.mNodesManager;
        nodesManager2.getClass();
        nodesManager2.performOperationsRespectingDrawPass$react_native_reanimated_release();
    }

    public final double[] obtainMountedViewProps(int tag) {
        View view;
        if (UiThreadUtil.isOnUiThread()) {
            try {
                view = this.mFabricUIManager.resolveView(tag);
            } catch (by0 unused) {
                view = null;
            }
            if (view != null && view.isAttachedToWindow()) {
                return new double[]{jo0.b0(view.getLeft()), jo0.b0(view.getTop()), jo0.b0(view.getWidth()), jo0.b0(view.getHeight()), view.getAlpha(), f00.B(view) != null ? r12.intValue() : 0};
            }
        }
        return null;
    }

    public final void performNonLayoutOperations() {
        ReentrantReadWriteLock.ReadLock readLock = this.mNativeStateLock.readLock();
        if (readLock.tryLock()) {
            try {
                if (this.mInvalidated.get()) {
                    return;
                }
                performNonLayoutOperationsCpp();
            } finally {
                readLock.unlock();
            }
        }
    }

    public final void performOperations() {
        ReentrantReadWriteLock.ReadLock readLock = this.mNativeStateLock.readLock();
        if (readLock.tryLock()) {
            try {
                if (this.mInvalidated.get()) {
                    return;
                }
                performOperationsCpp();
            } finally {
                readLock.unlock();
            }
        }
    }

    public final boolean preserveMountedTags(int[] tags) {
        tags.getClass();
        if (!UiThreadUtil.isOnUiThread()) {
            return false;
        }
        int length = tags.length;
        for (int i = 0; i < length; i++) {
            try {
                if (this.mFabricUIManager.resolveView(tags[i]) == null) {
                    tags[i] = -1;
                }
            } catch (by0 unused) {
                tags[i] = -1;
            }
        }
        return true;
    }

    public final void registerEventHandler(EventHandler handler) {
        handler.getClass();
        handler.setInDrawPassProvider$react_native_reanimated_release(new fq1(this, 3));
        handler.setNativeCallGuard$react_native_reanimated_release(new q(9, this));
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        nodesManager.registerEventHandler(handler);
    }

    public final int registerSensor(int sensorType, int interval, SensorSetter setter) {
        setter.getClass();
        return this.reanimatedSensorContainer.registerSensor(ReanimatedSensorType.INSTANCE.getInstanceById(sensorType), interval, setter);
    }

    public final void releaseViewTransitions(int[] tags, boolean isBatchQueued) {
        tags.getClass();
        boolean isOnUiThread = UiThreadUtil.isOnUiThread();
        for (int i : tags) {
            this.pendingViewTransitionReleases.put(Integer.valueOf(i), (isBatchQueued || isOnUiThread) ? CarrierBatch.QUEUED : CarrierBatch.NOT_QUEUED);
        }
        if (isOnUiThread) {
            for (int i2 : tags) {
                View resolveViewOrNull = resolveViewOrNull(i2);
                if (resolveViewOrNull != null) {
                    endViewTransitions(resolveViewOrNull);
                }
            }
        }
    }

    public final void requestRender(final AnimationFrameCallback callback) {
        callback.getClass();
        NodesManager.OnAnimationFrame onAnimationFrame = new NodesManager.OnAnimationFrame() { // from class: com.swmansion.reanimated.NativeProxy$requestRender$guardedCallback$1
            @Override // com.swmansion.reanimated.NodesManager.OnAnimationFrame
            public void onAnimationFrame(double timestampMs) {
                NativeProxy nativeProxy = NativeProxy.this;
                AnimationFrameCallback animationFrameCallback = callback;
                ReentrantReadWriteLock.ReadLock readLock = nativeProxy.mNativeStateLock.readLock();
                if (readLock.tryLock()) {
                    try {
                        if (nativeProxy.mInvalidated.get()) {
                            return;
                        }
                        animationFrameCallback.onAnimationFrame(timestampMs);
                    } finally {
                        readLock.unlock();
                    }
                }
            }
        };
        UiThreadUtil.assertOnUiThread();
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        nodesManager.postOnAnimation(onAnimationFrame);
    }

    public final void setCppVersion(String str) {
        this.cppVersion = str;
    }

    public final void setGestureState(int handlerTag, int newState) {
    }

    public final void setMNodesManager(NodesManager nodesManager) {
        this.mNodesManager = nodesManager;
    }

    public final int subscribeForKeyboardEvents(KeyboardWorkletWrapper keyboardWorkletWrapper, boolean isStatusBarTranslucent, boolean isNavigationBarTranslucent) {
        keyboardWorkletWrapper.getClass();
        return this.keyboardAnimationManager.subscribeForKeyboardUpdates(keyboardWorkletWrapper, isStatusBarTranslucent, isNavigationBarTranslucent);
    }

    public final void synchronouslyUpdateUIProps(int[] intBuffer, double[] doubleBuffer) {
        intBuffer.getClass();
        doubleBuffer.getClass();
        this.cssPlatformTransitionsManager.onPropsWrittenSynchronously();
        SynchronousPropsBufferParser.INSTANCE.parse(intBuffer, doubleBuffer, new wk0(2, this));
    }

    public final void unregisterSensor(int sensorId) {
        this.reanimatedSensorContainer.unregisterSensor(sensorId);
    }

    public final void unsubscribeFromKeyboardEvents(int listenerId) {
        this.keyboardAnimationManager.unsubscribeFromKeyboardUpdates(listenerId);
    }
}
