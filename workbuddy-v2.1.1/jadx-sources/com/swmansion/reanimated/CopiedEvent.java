package com.swmansion.reanimated;

import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import defpackage.me0;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swmansion/reanimated/CopiedEvent;", "", "Lme0;", "event", "<init>", "(Lme0;)V", "", "value", "targetTag", "I", "getTargetTag", "()I", "", "eventName", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/WritableMap;", "payload", "Lcom/facebook/react/bridge/WritableMap;", "getPayload", "()Lcom/facebook/react/bridge/WritableMap;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CopiedEvent {
    private String eventName;
    private WritableMap payload;
    private int targetTag;

    public CopiedEvent(me0 me0Var) {
        me0Var.getClass();
        this.eventName = "";
        me0Var.c(new RCTModernEventEmitter() { // from class: com.swmansion.reanimated.CopiedEvent.1
            @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
            public void receiveEvent(int i, int i2, String str, WritableMap writableMap) {
                super.receiveEvent(i, i2, str, writableMap);
            }

            @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
            public void receiveEvent(int surfaceId, int targetTag, String eventName, boolean canCoalesceEvent, int customCoalesceKey, WritableMap params, int category) {
                eventName.getClass();
                CopiedEvent.this.targetTag = targetTag;
                CopiedEvent.this.eventName = eventName;
                CopiedEvent copiedEvent = CopiedEvent.this;
                params.getClass();
                copiedEvent.payload = params.copy();
            }

            @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
            public void receiveEvent(int i, int i2, String str, boolean z, int i3, WritableMap writableMap, int i4, long j) {
                super.receiveEvent(i, i2, str, z, i3, writableMap, i4, j);
            }

            @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter, com.facebook.react.uimanager.events.RCTEventEmitter
            public void receiveEvent(int i, String str, WritableMap writableMap) {
                super.receiveEvent(i, str, writableMap);
            }

            @Override // com.facebook.react.uimanager.events.RCTEventEmitter
            public void receiveTouches(String str, WritableArray writableArray, WritableArray writableArray2) {
                super.receiveTouches(str, writableArray, writableArray2);
            }
        });
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final WritableMap getPayload() {
        return this.payload;
    }

    public final int getTargetTag() {
        return this.targetTag;
    }
}
