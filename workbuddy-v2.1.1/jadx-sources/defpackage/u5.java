package defpackage;

import android.os.Handler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class u5 {
    public static final AtomicInteger a = new AtomicInteger(0);
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final qz2 e;
    public static final t5 f;
    public static final t5 g;

    static {
        qz2 qz2Var = new qz2(new s5(0));
        e = qz2Var;
        t5 t5Var = new t5(0);
        f = t5Var;
        t5 t5Var2 = new t5(1);
        g = t5Var2;
        ((Handler) qz2Var.getValue()).post(t5Var);
        ((Handler) qz2Var.getValue()).post(t5Var2);
    }

    public static void a(wq0 wq0Var, int i) {
        int i2 = wq0Var.a;
        xq0 xq0Var = wq0Var.b;
        float f2 = i2 * 0.5f;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        int l = a21.l(xq0Var.q + i, (int) f2, i2);
        int i3 = xq0Var.q;
        if (l == i3 || l == i3 || !xq0Var.r) {
            return;
        }
        xq0Var.q = a21.l(l, 1, xq0Var.p);
        lk g2 = xq0Var.g();
        if (g2 != null) {
            g2.b(xq0Var.q);
        }
    }
}
