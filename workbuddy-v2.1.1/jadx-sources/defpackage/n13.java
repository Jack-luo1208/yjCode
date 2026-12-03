package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n13 {
    public static final n13 h = new n13(new uz1(new ja3(st2.o(new StringBuilder(), ka3.g, " TaskRunner"), true)));
    public static final Logger i;
    public boolean b;
    public long c;
    public final uz1 g;
    public int a = 10000;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final a5 f = new a5(22, this);

    static {
        Logger logger = Logger.getLogger(n13.class.getName());
        logger.getClass();
        i = logger;
    }

    public n13(uz1 uz1Var) {
        this.g = uz1Var;
    }

    public static final void a(n13 n13Var, i13 i13Var) {
        byte[] bArr = ka3.a;
        Thread currentThread = Thread.currentThread();
        currentThread.getClass();
        String name = currentThread.getName();
        currentThread.setName(i13Var.c);
        try {
            long a = i13Var.a();
            synchronized (n13Var) {
                n13Var.b(i13Var, a);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (n13Var) {
                n13Var.b(i13Var, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(i13 i13Var, long j) {
        byte[] bArr = ka3.a;
        l13 l13Var = i13Var.a;
        l13Var.getClass();
        if (l13Var.b != i13Var) {
            w82.r("Check failed.");
            return;
        }
        boolean z = l13Var.d;
        l13Var.d = false;
        l13Var.b = null;
        this.d.remove(l13Var);
        if (j != -1 && !z && !l13Var.a) {
            l13Var.e(i13Var, j, true);
        }
        if (l13Var.c.isEmpty()) {
            return;
        }
        this.e.add(l13Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0091, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.i13 c() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.c():i13");
    }

    public final void d(l13 l13Var) {
        l13Var.getClass();
        byte[] bArr = ka3.a;
        if (l13Var.b == null) {
            boolean isEmpty = l13Var.c.isEmpty();
            ArrayList arrayList = this.e;
            if (isEmpty) {
                arrayList.remove(l13Var);
            } else {
                arrayList.getClass();
                if (!arrayList.contains(l13Var)) {
                    arrayList.add(l13Var);
                }
            }
        }
        if (this.b) {
            notify();
            return;
        }
        a5 a5Var = this.f;
        a5Var.getClass();
        ((ThreadPoolExecutor) this.g.i).execute(a5Var);
    }

    public final l13 e() {
        int i2;
        synchronized (this) {
            i2 = this.a;
            this.a = i2 + 1;
        }
        return new l13(this, jv1.d(i2, "Q"));
    }
}
