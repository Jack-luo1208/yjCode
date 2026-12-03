package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g80 extends i80 implements gy, pw {
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(g80.class, Object.class, "_reusableCancellableContinuation$volatile");
    public static final /* synthetic */ long p = rl2.a.objectFieldOffset(g80.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final xx k;
    public final pw l;
    public Object m;
    public final Object n;

    public g80(xx xxVar, pw pwVar) {
        super(-1);
        this.k = xxVar;
        this.l = pwVar;
        this.m = ij.b;
        Object fold = pwVar.getContext().fold(0, ij.g);
        fold.getClass();
        this.n = fold;
    }

    @Override // defpackage.i80
    public final pw e() {
        return this;
    }

    @Override // defpackage.gy
    public final gy getCallerFrame() {
        pw pwVar = this.l;
        if (pwVar instanceof gy) {
            return (gy) pwVar;
        }
        return null;
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return this.l.getContext();
    }

    @Override // defpackage.i80
    public final Object j() {
        Object obj = this.m;
        this.m = ij.b;
        return obj;
    }

    public final void k() {
        do {
            o.getClass();
        } while (rl2.a.getObjectVolatile(this, p) == ij.c);
    }

    public final sn l() {
        g80 g80Var;
        kc0 kc0Var = ij.c;
        while (true) {
            o.getClass();
            Unsafe unsafe = rl2.a;
            long j = p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, kc0Var);
                return null;
            }
            if (objectVolatile instanceof sn) {
                while (true) {
                    Unsafe unsafe2 = rl2.a;
                    g80 g80Var2 = this;
                    boolean compareAndSwapObject = unsafe2.compareAndSwapObject(g80Var2, p, objectVolatile, kc0Var);
                    g80Var = g80Var2;
                    if (compareAndSwapObject) {
                        return (sn) objectVolatile;
                    }
                    if (unsafe2.getObjectVolatile(g80Var, j) != objectVolatile) {
                        break;
                    }
                    this = g80Var;
                }
            } else {
                g80Var = this;
                if (objectVolatile != kc0Var && !(objectVolatile instanceof Throwable)) {
                    ya.w("Inconsistent state ", objectVolatile);
                    return null;
                }
            }
            this = g80Var;
        }
    }

    public final sn m() {
        o.getClass();
        Object objectVolatile = rl2.a.getObjectVolatile(this, p);
        if (objectVolatile instanceof sn) {
            return (sn) objectVolatile;
        }
        return null;
    }

    public final boolean n() {
        o.getClass();
        return rl2.a.getObjectVolatile(this, p) != null;
    }

    public final boolean o(Throwable th) {
        g80 g80Var;
        Throwable th2;
        Unsafe unsafe;
        while (true) {
            o.getClass();
            Unsafe unsafe2 = rl2.a;
            long j = p;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            kc0 kc0Var = ij.c;
            if (a21.h(objectVolatile, kc0Var)) {
                while (true) {
                    Unsafe unsafe3 = rl2.a;
                    g80 g80Var2 = this;
                    th2 = th;
                    g80Var = g80Var2;
                    if (unsafe3.compareAndSwapObject(g80Var2, p, kc0Var, th2)) {
                        return true;
                    }
                    if (unsafe3.getObjectVolatile(g80Var, j) != kc0Var) {
                        break;
                    }
                    this = g80Var;
                    th = th2;
                }
            } else {
                g80Var = this;
                th2 = th;
                if (objectVolatile instanceof Throwable) {
                    return true;
                }
                do {
                    unsafe = rl2.a;
                    if (unsafe.compareAndSwapObject(g80Var, p, objectVolatile, (Object) null)) {
                        return false;
                    }
                } while (unsafe.getObjectVolatile(g80Var, j) == objectVolatile);
            }
            this = g80Var;
            th = th2;
        }
    }

    public final Throwable p(sn snVar) {
        Unsafe unsafe;
        g80 g80Var;
        sn snVar2;
        while (true) {
            o.getClass();
            Unsafe unsafe2 = rl2.a;
            long j = p;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            kc0 kc0Var = ij.c;
            if (objectVolatile != kc0Var) {
                g80 g80Var2 = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ya.w("Inconsistent state ", objectVolatile);
                    return null;
                }
                do {
                    unsafe = rl2.a;
                    if (unsafe.compareAndSwapObject(g80Var2, p, objectVolatile, (Object) null)) {
                        return (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(g80Var2, j) == objectVolatile);
                ya.i("Failed requirement.");
                return null;
            }
            while (true) {
                Unsafe unsafe3 = rl2.a;
                g80Var = this;
                snVar2 = snVar;
                if (unsafe3.compareAndSwapObject(g80Var, p, kc0Var, snVar2)) {
                    return null;
                }
                if (unsafe3.getObjectVolatile(g80Var, j) != kc0Var) {
                    break;
                }
                this = g80Var;
                snVar = snVar2;
            }
            this = g80Var;
            snVar = snVar2;
        }
    }

    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        Throwable a = dj2.a(obj);
        Object vtVar = a == null ? obj : new vt(a, false);
        pw pwVar = this.l;
        vx context = pwVar.getContext();
        xx xxVar = this.k;
        if (ij.a0(xxVar, context)) {
            this.m = vtVar;
            this.j = 0;
            ij.Z(xxVar, pwVar.getContext(), this);
            return;
        }
        ve0 a2 = y23.a();
        if (a2.h >= 4294967296L) {
            this.m = vtVar;
            this.j = 0;
            a2.D(this);
            return;
        }
        a2.J(true);
        try {
            vx context2 = pwVar.getContext();
            Object d0 = ij.d0(context2, this.n);
            try {
                pwVar.resumeWith(obj);
                while (a2.L()) {
                }
            } finally {
                ij.X(context2, d0);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.k + ", " + f00.h0(this.l) + ']';
    }
}
