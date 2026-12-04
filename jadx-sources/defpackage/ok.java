package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ok implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ok(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        tw2 c;
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                sk skVar = (sk) obj2;
                ds2 ds2Var = (ds2) obj;
                if (((AtomicBoolean) obj3).get()) {
                    throw new CancellationException();
                }
                tw2 tw2Var = skVar.g;
                ks1 ks1Var = skVar.f;
                ed0 y = tw2Var.y(ds2Var);
                String str = ds2Var.a;
                if (y != null) {
                    wg0.n("Found image for %s in staging area", str, sk.class);
                    ks1Var.getClass();
                } else {
                    wg0.n("Did not find image for %s in staging area", str, sk.class);
                    ks1Var.getClass();
                    try {
                        c = skVar.c(ds2Var);
                    } catch (Exception unused) {
                    }
                    if (c == null) {
                        return null;
                    }
                    j10 J = j10.J((zl1) c.i);
                    J.getClass();
                    try {
                        y = new ed0(J);
                    } finally {
                        J.close();
                    }
                }
                if (!Thread.interrupted()) {
                    return y;
                }
                wg0.a.getClass();
                if (js1.k(2)) {
                    js1.n(sk.class.getSimpleName(), 2, "Host thread was interrupted, decreasing reference count");
                }
                y.close();
                throw new InterruptedException();
            default:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj3;
                String str2 = (String) obj2;
                Exception exc = (Exception) obj;
                g13 g13Var = reactHostImpl.v;
                if (g13Var == null) {
                    return reactHostImpl.e(str2);
                }
                reactHostImpl.n.f("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
                return g13Var.b(new i82(reactHostImpl, str2, exc), reactHostImpl.d);
        }
    }
}
