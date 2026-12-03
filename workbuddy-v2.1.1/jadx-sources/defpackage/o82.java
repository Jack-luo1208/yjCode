package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class o82 implements ow {
    public final /* synthetic */ int a;

    public /* synthetic */ o82(int i) {
        this.a = i;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        switch (this.a) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                Object d = g13Var.d();
                if (d != null) {
                    return ((s82) d).a;
                }
                w82.r("Required value was null.");
                return null;
            default:
                g13 g13Var2 = g13.g;
                if (!g13Var.e()) {
                    return g13Var.f() ? ms1.o(g13Var.c()) : g13.g;
                }
                g13 g13Var3 = g13.j;
                g13Var3.getClass();
                return g13Var3;
        }
    }
}
