package expo.modules.kotlin.jni.worklets;

import com.facebook.jni.HybridData;
import defpackage.qi3;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lexpo/modules/kotlin/jni/worklets/WorkletNativeRuntime;", "", "", "jsRuntimePointer", "Lcom/facebook/jni/HybridData;", "initHybrid", "(J)Lcom/facebook/jni/HybridData;", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WorkletNativeRuntime {
    private final HybridData mHybridData;

    static {
        qi3.a();
    }

    public WorkletNativeRuntime(long j) {
        this.mHybridData = initHybrid(j);
    }

    public final native HybridData initHybrid(long jsRuntimePointer);
}
