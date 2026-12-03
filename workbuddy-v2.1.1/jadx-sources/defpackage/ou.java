package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ou {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ou.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = rl2.a;
        c = unsafe.objectFieldOffset(ou.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(ou.class, Object.class, "_prev$volatile");
        d = unsafe.objectFieldOffset(ou.class.getDeclaredField("_prev$volatile"));
    }

    public ou(yp2 yp2Var) {
        this._prev$volatile = yp2Var;
    }

    public final void a() {
        b.getClass();
        rl2.a.putObjectVolatile(this, d, (Object) null);
    }

    public final ou b() {
        ou d2 = d();
        while (d2 != null && d2.e()) {
            b.getClass();
            d2 = (ou) rl2.a.getObjectVolatile(d2, d);
        }
        return d2;
    }

    public final Object c() {
        a.getClass();
        return rl2.a.getObjectVolatile(this, c);
    }

    public final ou d() {
        b.getClass();
        return (ou) rl2.a.getObjectVolatile(this, d);
    }

    public abstract boolean e();

    public final void f() {
        ou ouVar;
        Unsafe unsafe;
        Object c2 = c();
        kc0 kc0Var = aq1.i;
        if ((c2 == kc0Var ? null : (ou) c2) == null) {
            return;
        }
        while (true) {
            ou b2 = b();
            Object c3 = c();
            ou ouVar2 = c3 == kc0Var ? null : (ou) c3;
            ouVar2.getClass();
            do {
                ouVar = ouVar2;
                if (!ouVar.e()) {
                    break;
                }
                Object c4 = ouVar.c();
                ouVar2 = c4 == kc0Var ? null : (ou) c4;
            } while (ouVar2 != null);
            while (true) {
                b.getClass();
                Unsafe unsafe2 = rl2.a;
                long j = d;
                Object objectVolatile = unsafe2.getObjectVolatile(ouVar, j);
                ou ouVar3 = ((ou) objectVolatile) == null ? null : b2;
                do {
                    unsafe = rl2.a;
                    if (unsafe.compareAndSwapObject(ouVar, d, objectVolatile, ouVar3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(ouVar, j) == objectVolatile);
            }
            if (b2 != null) {
                a.getClass();
                unsafe.putObjectVolatile(b2, c, ouVar);
            }
            if (ouVar.e()) {
                Object c5 = ouVar.c();
                if ((c5 == kc0Var ? null : (ou) c5) != null) {
                    continue;
                }
            }
            if (b2 == null || !b2.e()) {
                return;
            }
        }
    }

    public final boolean g(op2 op2Var) {
        while (true) {
            a.getClass();
            Unsafe unsafe = rl2.a;
            long j = c;
            ou ouVar = this;
            op2 op2Var2 = op2Var;
            if (unsafe.compareAndSwapObject(ouVar, j, (Object) null, op2Var2)) {
                return true;
            }
            if (unsafe.getObjectVolatile(ouVar, j) != null) {
                return false;
            }
            this = ouVar;
            op2Var = op2Var2;
        }
    }
}
