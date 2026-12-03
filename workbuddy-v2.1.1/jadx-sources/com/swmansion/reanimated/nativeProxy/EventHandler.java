package com.swmansion.reanimated.nativeProxy;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.swmansion.reanimated.EventNamesKt;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import defpackage.jr0;
import defpackage.xp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0013\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJI\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J2\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0014\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R4\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e\u0012\u0004\u0012\u00020\u00130%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swmansion/reanimated/nativeProxy/EventHandler;", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "Lcom/facebook/jni/HybridData;", "hybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "isInDrawPass", "()Z", "", "surfaceId", "targetTag", "", "eventName", "canCoalesceEvent", "customCoalesceKey", "Lcom/facebook/react/bridge/WritableMap;", "params", "category", "", "receiveEvent", "(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V", "handle$react_native_reanimated_release", "(Ljava/lang/String;ILcom/facebook/react/bridge/WritableMap;)V", "handle", "emitterReactTag", "event", "(Ljava/lang/String;ILcom/facebook/react/bridge/WritableMap;Z)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "Lkotlin/Function0;", "isInDrawPassProvider", "Ljr0;", "isInDrawPassProvider$react_native_reanimated_release", "()Ljr0;", "setInDrawPassProvider$react_native_reanimated_release", "(Ljr0;)V", "Lkotlin/Function1;", "nativeCallGuard", "Lkotlin/jvm/functions/Function1;", "getNativeCallGuard$react_native_reanimated_release", "()Lkotlin/jvm/functions/Function1;", "setNativeCallGuard$react_native_reanimated_release", "(Lkotlin/jvm/functions/Function1;)V", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EventHandler implements RCTModernEventEmitter {
    private jr0 isInDrawPassProvider;
    private final HybridData mHybridData;
    private Function1 nativeCallGuard = new xp(4);

    private EventHandler(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$1(EventHandler eventHandler, String str, int i, WritableMap writableMap) {
        eventHandler.receiveEvent(str, i, writableMap, eventHandler.isInDrawPass());
        return Unit.INSTANCE;
    }

    private final boolean isInDrawPass() {
        jr0 jr0Var = this.isInDrawPassProvider;
        return jr0Var != null && ((Boolean) jr0Var.invoke()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nativeCallGuard$lambda$0(jr0 jr0Var) {
        jr0Var.getClass();
        jr0Var.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: getNativeCallGuard$react_native_reanimated_release, reason: from getter */
    public final Function1 getNativeCallGuard() {
        return this.nativeCallGuard;
    }

    public final void handle$react_native_reanimated_release(String eventName, final int targetTag, final WritableMap params) {
        eventName.getClass();
        final String resolveCustomEventName = EventNamesKt.resolveCustomEventName(eventName);
        this.nativeCallGuard.invoke(new jr0() { // from class: re0
            @Override // defpackage.jr0
            public final Object invoke() {
                Unit handle$lambda$1;
                handle$lambda$1 = EventHandler.handle$lambda$1(EventHandler.this, resolveCustomEventName, targetTag, params);
                return handle$lambda$1;
            }
        });
    }

    /* renamed from: isInDrawPassProvider$react_native_reanimated_release, reason: from getter */
    public final jr0 getIsInDrawPassProvider() {
        return this.isInDrawPassProvider;
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int i, int i2, String str, WritableMap writableMap) {
        super.receiveEvent(i, i2, str, writableMap);
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int surfaceId, int targetTag, String eventName, boolean canCoalesceEvent, int customCoalesceKey, WritableMap params, int category) {
        eventName.getClass();
        handle$react_native_reanimated_release(eventName, targetTag, params);
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int i, int i2, String str, boolean z, int i3, WritableMap writableMap, int i4, long j) {
        super.receiveEvent(i, i2, str, z, i3, writableMap, i4, j);
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter, com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveEvent(int i, String str, WritableMap writableMap) {
        super.receiveEvent(i, str, writableMap);
    }

    public final native void receiveEvent(String eventName, int emitterReactTag, WritableMap event, boolean isInDrawPass);

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveTouches(String str, WritableArray writableArray, WritableArray writableArray2) {
        super.receiveTouches(str, writableArray, writableArray2);
    }

    public final void setInDrawPassProvider$react_native_reanimated_release(jr0 jr0Var) {
        this.isInDrawPassProvider = jr0Var;
    }

    public final void setNativeCallGuard$react_native_reanimated_release(Function1 function1) {
        function1.getClass();
        this.nativeCallGuard = function1;
    }
}
