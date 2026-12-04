package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class qk implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qk(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                sk skVar = (sk) obj;
                skVar.g.u();
                e80 e80Var = skVar.a;
                synchronized (e80Var.l) {
                    try {
                        try {
                            e80Var.a.e();
                            e80Var.g.clear();
                        } catch (NullPointerException e) {
                            is1 is1Var = e80Var.c;
                            e.getMessage();
                            is1Var.getClass();
                        }
                    } catch (IOException e2) {
                        is1 is1Var2 = e80Var.c;
                        e2.getMessage();
                        is1Var2.getClass();
                    }
                    c80 c80Var = e80Var.j;
                    synchronized (c80Var) {
                        c80Var.a = false;
                        c80Var.c = -1L;
                        c80Var.b = -1L;
                    }
                }
                return null;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                return ((ReactHostImpl) obj).l(0);
        }
    }
}
