package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class j60 {
    public static final vt1 a;
    public static final vt1 b;

    static {
        vt1 vt1Var = wa2.l;
        if (vt1Var == null) {
            vt1 vt1Var2 = new vt1(wa2.l());
            wa2.l = vt1Var2;
            vt1Var = vt1Var2;
        }
        ut1 a2 = vt1Var.a();
        j80 j80Var = new j80();
        synchronized (j80Var) {
            j80Var.a = 32;
        }
        j80Var.d();
        synchronized (j80Var) {
            j80Var.b = 32;
        }
        j80Var.d();
        a2.a = j80Var;
        a2.b = new tw2(17);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a2.a(5L, timeUnit);
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        timeUnit2.getClass();
        a2.z = ka3.b(0L, timeUnit2);
        a2.b(0L, TimeUnit.MINUTES);
        vt1 vt1Var3 = new vt1(a2);
        a = vt1Var3;
        ut1 a3 = vt1Var3.a();
        a3.x = ka3.b(10L, timeUnit);
        a3.z = ka3.b(10L, timeUnit);
        b = new vt1(a3);
    }
}
