package defpackage;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lj0 implements xr0 {
    public final /* synthetic */ wj0 h;

    public lj0(wj0 wj0Var) {
        this.h = wj0Var;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        long longValue = ((Number) obj2).longValue();
        long longValue2 = ((Number) obj3).longValue();
        str.getClass();
        Map n0 = tj1.n0(new Pair("uuid", str), new Pair("data", tj1.n0(new Pair("bytesWritten", Long.valueOf(longValue)), new Pair("totalBytes", Long.valueOf(longValue2)))));
        oe0 oe0Var = (oe0) this.h.b.getValue();
        if (oe0Var != null) {
            oe0Var.c(n0);
        }
        return Unit.INSTANCE;
    }
}
