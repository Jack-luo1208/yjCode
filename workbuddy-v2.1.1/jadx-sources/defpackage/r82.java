package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class r82 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ ReactHostImpl i;
    public final /* synthetic */ String j;
    public final /* synthetic */ wb2 k;

    public /* synthetic */ r82(ReactHostImpl reactHostImpl, String str, wb2 wb2Var, int i) {
        this.h = i;
        this.i = reactHostImpl;
        this.j = str;
        this.k = wb2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        wb2 wb2Var = this.k;
        String str = this.j;
        ReactHostImpl reactHostImpl = this.i;
        ReactInstance reactInstance = (ReactInstance) obj;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                reactInstance.getClass();
                reactHostImpl.n.f(str, "Execute");
                reactInstance.h(wb2Var);
                break;
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                reactInstance.getClass();
                reactHostImpl.n.f(str, "Execute");
                reactInstance.g(wb2Var);
                break;
        }
        return Unit.INSTANCE;
    }
}
