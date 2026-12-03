package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class i82 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;

    public /* synthetic */ i82(ReactHostImpl reactHostImpl, String str, int i) {
        this.a = i;
        this.b = reactHostImpl;
        this.c = str;
    }

    public /* synthetic */ i82(ReactHostImpl reactHostImpl, String str, Exception exc) {
        this.a = 2;
        this.b = reactHostImpl;
        this.c = str;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        int i = this.a;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                if (g13Var.f()) {
                    Exception c = g13Var.c();
                    if (c == null) {
                        w82.r("Required value was null.");
                        return null;
                    }
                    reactHostImpl.h("getOrCreateReloadTask()", "Error during reload. ReactInstance task faulted. Fault reason: " + c.getMessage() + ". Reload reason: " + str, g13Var.c());
                }
                if (g13Var.e()) {
                    reactHostImpl.h("getOrCreateReloadTask()", "Error during reload. ReactInstance task cancelled. Reload reason: ".concat(str), null);
                }
                reactHostImpl.n.f("getOrCreateReloadTask()", "Resetting reload task ref");
                reactHostImpl.v = null;
                return g13Var;
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                if (g13Var.f()) {
                    Exception c2 = g13Var.c();
                    if (c2 == null) {
                        w82.r("Required value was null.");
                        return null;
                    }
                    reactHostImpl.h("getOrCreateDestroyTask()", "React destruction failed. ReactInstance task faulted. Fault reason: " + c2.getMessage() + ". Destroy reason: " + str, g13Var.c());
                }
                if (g13Var.e()) {
                    reactHostImpl.h("getOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: ".concat(str), null);
                }
                return null;
            case 2:
                AtomicInteger atomicInteger3 = ReactHostImpl.x;
                return reactHostImpl.e(str);
            default:
                AtomicInteger atomicInteger4 = ReactHostImpl.x;
                return reactHostImpl.f(str);
        }
    }
}
