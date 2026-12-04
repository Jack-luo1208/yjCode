package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class f82 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ f82(ReactHostImpl reactHostImpl, String str, Function1 function1, int i) {
        this.a = i;
        this.b = reactHostImpl;
        this.c = str;
        this.d = function1;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        boolean z;
        int i = this.a;
        Function1 function1 = this.d;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                ReactInstance reactInstance = (ReactInstance) g13Var.d();
                if (reactInstance == null) {
                    reactHostImpl.h(jv1.g("callWithExistingReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null);
                    z = false;
                } else {
                    function1.invoke(reactInstance);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                r82 r82Var = (r82) function1;
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                ReactInstance reactInstance2 = (ReactInstance) g13Var.d();
                if (reactInstance2 == null) {
                    reactHostImpl.h(jv1.g("callAfterGetOrCreateReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null);
                } else {
                    r82Var.invoke(reactInstance2);
                }
                return null;
        }
    }
}
