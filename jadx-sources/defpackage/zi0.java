package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zi0 {
    public long a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zi0(String str, String str2, fj0 fj0Var) {
        this.b = str;
        this.c = str2;
        this.d = fj0Var;
        this.a = -1L;
    }

    public zi0(n13 n13Var) {
        n13Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = n13Var.e();
        this.c = new z70(2, this, st2.o(new StringBuilder(), ka3.g, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    public boolean a(y3 y3Var, vd2 vd2Var, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.d).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            yd2 yd2Var = (yd2) it.next();
            yd2Var.getClass();
            synchronized (yd2Var) {
                if (z) {
                    try {
                        if (!(yd2Var.f != null)) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (yd2Var.h(y3Var, arrayList)) {
                    vd2Var.b(yd2Var);
                    return true;
                }
            }
        }
    }

    public int b(yd2 yd2Var, long j) {
        byte[] bArr = ka3.a;
        ArrayList arrayList = yd2Var.o;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + yd2Var.q.a.a + " was leaked. Did you forget to close a response body?";
                ox1 ox1Var = ox1.a;
                ox1.a.j(str, ((td2) reference).a);
                arrayList.remove(i);
                yd2Var.i = true;
                if (arrayList.isEmpty()) {
                    yd2Var.p = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
