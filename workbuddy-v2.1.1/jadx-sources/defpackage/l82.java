package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class l82 implements Function2 {
    public final /* synthetic */ ReactHostImpl h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;

    public /* synthetic */ l82(ReactHostImpl reactHostImpl, String str, String str2, String str3) {
        this.h = reactHostImpl;
        this.i = str;
        this.j = str2;
        this.k = str3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        String str = (String) obj2;
        AtomicInteger atomicInteger = ReactHostImpl.x;
        g13Var.getClass();
        str.getClass();
        ReactInstance reactInstance = (ReactInstance) g13Var.d();
        ReactHostImpl reactHostImpl = this.h;
        ReactInstance reactInstance2 = reactHostImpl.j;
        String concat = "Stage: ".concat(str);
        String str2 = this.i;
        String k = st2.k(str2, " reason: ", this.j);
        boolean f = g13Var.f();
        String str3 = this.k;
        if (f) {
            Exception c = g13Var.c();
            if (c == null) {
                w82.r("Required value was null.");
                return null;
            }
            String j = st2.j("Fault reason: ", c.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(": ReactInstance task faulted. ");
            sb.append(concat);
            sb.append(". ");
            sb.append(j);
            reactHostImpl.h(str3, st2.o(sb, ". ", k), null);
            return reactInstance2;
        }
        if (g13Var.e()) {
            reactHostImpl.h(str3, str2 + ": ReactInstance task cancelled. " + concat + ". " + k, null);
            return reactInstance2;
        }
        if (reactInstance == null) {
            reactHostImpl.h(str3, str2 + ": ReactInstance task returned null. " + concat + ". " + k, null);
            return reactInstance2;
        }
        if (reactInstance2 != null && reactInstance != reactInstance2) {
            reactHostImpl.h(str3, str2 + ": Detected two different ReactInstances. Returning old. " + concat + ". " + k, null);
        }
        return reactInstance;
    }
}
