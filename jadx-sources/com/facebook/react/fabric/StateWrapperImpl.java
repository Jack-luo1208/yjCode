package com.facebook.react.fabric;

import com.facebook.jni.HybridClassBase;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import defpackage.rf2;
import defpackage.wg0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0004J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0082 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0086 ¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\fR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u0016\u0010 \u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000f¨\u0006\""}, d2 = {"Lcom/facebook/react/fabric/StateWrapperImpl;", "Lcom/facebook/jni/HybridClassBase;", "Lrf2;", "<init>", "()V", "", "initHybrid", "Lcom/facebook/react/bridge/ReadableNativeMap;", "getStateDataImpl", "()Lcom/facebook/react/bridge/ReadableNativeMap;", "Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "getStateMapBufferDataImpl", "()Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "", "getStateDataReferenceImpl", "()Ljava/lang/Object;", "Lcom/facebook/react/bridge/NativeMap;", "map", "updateStateImpl", "(Lcom/facebook/react/bridge/NativeMap;)V", "Lcom/facebook/react/bridge/WritableMap;", "updateState", "(Lcom/facebook/react/bridge/WritableMap;)V", "destroyState", "", "toString", "()Ljava/lang/String;", "getStateDataMapBuffer", "stateDataMapBuffer", "getStateData", "stateData", "getStateDataReference", "stateDataReference", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class StateWrapperImpl extends HybridClassBase implements rf2 {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "StateWrapperImpl";

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/facebook/react/fabric/StateWrapperImpl$Companion;", "", "<init>", "()V", "TAG", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        FabricSoLoader.staticInit();
    }

    private StateWrapperImpl() {
        initHybrid();
    }

    private final native ReadableNativeMap getStateDataImpl();

    private final native Object getStateDataReferenceImpl();

    private final native ReadableMapBuffer getStateMapBufferDataImpl();

    private final native void initHybrid();

    @Override // defpackage.mx2
    public void destroyState() {
        if (isValid()) {
            resetNative();
        }
    }

    @Override // defpackage.mx2
    public ReadableNativeMap getStateData() {
        if (isValid()) {
            return getStateDataImpl();
        }
        wg0.g(TAG, "Race between StateWrapperImpl destruction and getState");
        return null;
    }

    @Override // defpackage.mx2
    public ReadableMapBuffer getStateDataMapBuffer() {
        if (isValid()) {
            return getStateMapBufferDataImpl();
        }
        wg0.g(TAG, "Race between StateWrapperImpl destruction and getState");
        return null;
    }

    @Override // defpackage.rf2
    public Object getStateDataReference() {
        if (isValid()) {
            return getStateDataReferenceImpl();
        }
        wg0.g(TAG, "Race between StateWrapperImpl destruction and getState");
        return null;
    }

    public String toString() {
        String nativeMap;
        if (!isValid()) {
            return "<destroyed>";
        }
        ReadableMapBuffer stateMapBufferDataImpl = getStateMapBufferDataImpl();
        if (stateMapBufferDataImpl != null) {
            return stateMapBufferDataImpl.toString();
        }
        ReadableNativeMap stateDataImpl = getStateDataImpl();
        return (stateDataImpl == null || (nativeMap = stateDataImpl.toString()) == null) ? "<unexpected null: stateDataImpl>" : nativeMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mx2
    public void updateState(WritableMap map) {
        map.getClass();
        if (isValid()) {
            updateStateImpl((NativeMap) map);
        } else {
            wg0.g(TAG, "Race between StateWrapperImpl destruction and updateState");
        }
    }

    public final native void updateStateImpl(NativeMap map);
}
