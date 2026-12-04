package expo.modules.kotlin.jni.worklets;

import com.facebook.jni.HybridData;
import defpackage.e0;
import defpackage.hq2;
import defpackage.nd0;
import expo.modules.kotlin.jni.Destructible;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u0019\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b¨\u0006\n"}, d2 = {"Lexpo/modules/kotlin/jni/worklets/Serializable;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "mHybridData", "", "type", "<init>", "(Lcom/facebook/jni/HybridData;I)V", "Lcom/facebook/jni/HybridData;", "hq2", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Serializable implements Destructible {
    public final hq2 h;
    private final HybridData mHybridData;

    private Serializable(HybridData hybridData, int i) {
        this.mHybridData = hybridData;
        nd0 nd0Var = hq2.k;
        nd0Var.getClass();
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            hq2 hq2Var = (hq2) e0Var.next();
            if (hq2Var.h == i) {
                this.h = hq2Var;
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* renamed from: b, reason: from getter */
    public final HybridData getMHybridData() {
        return this.mHybridData;
    }

    public final void finalize() {
        this.mHybridData.resetNative();
    }
}
