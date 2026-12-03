package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class sn extends i80 implements qn, gy, xf3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater m = AtomicIntegerFieldUpdater.newUpdater(sn.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(sn.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater o;
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final pw k;
    public final vx l;

    static {
        Unsafe unsafe = rl2.a;
        q = unsafe.objectFieldOffset(sn.class.getDeclaredField("_state$volatile"));
        o = AtomicReferenceFieldUpdater.newUpdater(sn.class, Object.class, "_parentHandle$volatile");
        p = unsafe.objectFieldOffset(sn.class.getDeclaredField("_parentHandle$volatile"));
    }

    public sn(int i, pw pwVar) {
        super(i);
        this.k = pwVar;
        this.l = pwVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = f3.a;
    }

    public static Object F(ts1 ts1Var, Object obj, int i, xr0 xr0Var) {
        if (obj instanceof vt) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (xr0Var != null || (ts1Var instanceof nn)) {
            return new tt(obj, ts1Var instanceof nn ? (nn) ts1Var : null, xr0Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void z(ts1 ts1Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + ts1Var + ", already has " + obj).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        Throwable p2;
        pw pwVar = this.k;
        g80 g80Var = pwVar instanceof g80 ? (g80) pwVar : null;
        if (g80Var == null || (p2 = g80Var.p(this)) == null) {
            return;
        }
        o();
        n(p2);
    }

    public final boolean C() {
        n.getClass();
        Unsafe unsafe = rl2.a;
        long j = q;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if ((objectVolatile instanceof tt) && ((tt) objectVolatile).d != null) {
            o();
            return false;
        }
        m.set(this, 536870911);
        unsafe.putObjectVolatile(this, j, f3.a);
        return true;
    }

    public final void D(Object obj, int i, xr0 xr0Var) {
        sn snVar;
        while (true) {
            n.getClass();
            Unsafe unsafe = rl2.a;
            long j = q;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ts1)) {
                sn snVar2 = this;
                if (objectVolatile instanceof vn) {
                    vn vnVar = (vn) objectVolatile;
                    if (vn.c.compareAndSet(vnVar, 0, 1)) {
                        if (xr0Var != null) {
                            snVar2.l(xr0Var, vnVar.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ya.w("Already resumed, but proposed with update ", obj);
                return;
            }
            Object F = F((ts1) objectVolatile, obj, i, xr0Var);
            while (true) {
                Unsafe unsafe2 = rl2.a;
                snVar = this;
                if (unsafe2.compareAndSwapObject(snVar, q, objectVolatile, F)) {
                    if (!snVar.y()) {
                        snVar.o();
                    }
                    snVar.p(i);
                    return;
                } else if (unsafe2.getObjectVolatile(snVar, j) != objectVolatile) {
                    break;
                } else {
                    this = snVar;
                }
            }
            this = snVar;
        }
    }

    public final void E(xx xxVar, Unit unit) {
        pw pwVar = this.k;
        g80 g80Var = pwVar instanceof g80 ? (g80) pwVar : null;
        D(unit, (g80Var != null ? g80Var.k : null) == xxVar ? 4 : this.j, null);
    }

    public final kc0 G(Object obj, xr0 xr0Var) {
        sn snVar;
        kc0 kc0Var = ir0.b;
        while (true) {
            n.getClass();
            Unsafe unsafe = rl2.a;
            long j = q;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ts1)) {
                return null;
            }
            Object F = F((ts1) objectVolatile, obj, this.j, xr0Var);
            while (true) {
                Unsafe unsafe2 = rl2.a;
                snVar = this;
                if (unsafe2.compareAndSwapObject(snVar, q, objectVolatile, F)) {
                    if (!snVar.y()) {
                        snVar.o();
                    }
                    return kc0Var;
                }
                if (unsafe2.getObjectVolatile(snVar, j) != objectVolatile) {
                    break;
                }
                this = snVar;
            }
            this = snVar;
        }
    }

    @Override // defpackage.xf3
    public final void a(yp2 yp2Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = m;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                w82.r("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        x(yp2Var);
    }

    @Override // defpackage.i80
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        sn snVar;
        while (true) {
            n.getClass();
            Unsafe unsafe = rl2.a;
            long j = q;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof ts1) {
                w82.r("Not completed");
                return;
            }
            if (objectVolatile instanceof vt) {
                return;
            }
            if (objectVolatile instanceof tt) {
                tt ttVar = (tt) objectVolatile;
                if (ttVar.e != null) {
                    w82.r("Must be called at most once");
                    return;
                }
                tt a = tt.a(ttVar, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = rl2.a;
                    sn snVar2 = this;
                    if (unsafe2.compareAndSwapObject(snVar2, q, objectVolatile, a)) {
                        nn nnVar = ttVar.b;
                        if (nnVar != null) {
                            snVar2.k(nnVar, cancellationException);
                        }
                        xr0 xr0Var = ttVar.c;
                        if (xr0Var != null) {
                            snVar2.l(xr0Var, cancellationException, ttVar.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(snVar2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        snVar = snVar2;
                        break;
                    }
                    this = snVar2;
                }
            } else {
                sn snVar3 = this;
                CancellationException cancellationException3 = cancellationException;
                tt ttVar2 = new tt(objectVolatile, (nn) null, (xr0) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    tt ttVar3 = ttVar2;
                    Unsafe unsafe3 = rl2.a;
                    snVar = snVar3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(snVar, q, objectVolatile, ttVar3);
                    ttVar2 = ttVar3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(snVar, j) != objectVolatile) {
                        break;
                    } else {
                        snVar3 = snVar;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = snVar;
        }
    }

    @Override // defpackage.qn
    public final void c(Unit unit, rn rnVar) {
        D(unit, this.j, rnVar);
    }

    @Override // defpackage.qn
    public final kc0 d(Unit unit, rn rnVar) {
        return G(unit, rnVar);
    }

    @Override // defpackage.i80
    public final pw e() {
        return this.k;
    }

    @Override // defpackage.i80
    public final Throwable f(Object obj) {
        Throwable f = super.f(obj);
        if (f != null) {
            return f;
        }
        return null;
    }

    @Override // defpackage.qn
    public final void g(Object obj) {
        p(this.j);
    }

    @Override // defpackage.gy
    public final gy getCallerFrame() {
        pw pwVar = this.k;
        if (pwVar instanceof gy) {
            return (gy) pwVar;
        }
        return null;
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return this.l;
    }

    @Override // defpackage.i80
    public final Object h(Object obj) {
        return obj instanceof tt ? ((tt) obj).a : obj;
    }

    @Override // defpackage.i80
    public final Object j() {
        return t();
    }

    public final void k(nn nnVar, Throwable th) {
        try {
            switch (nnVar.a) {
                case 0:
                    ((ScheduledFuture) nnVar.b).cancel(false);
                    break;
                case 1:
                    ((Function1) nnVar.b).invoke(th);
                    break;
                default:
                    ((o80) nnVar.b).a();
                    break;
            }
        } catch (Throwable th2) {
            bq1.B(this.l, new qf("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(xr0 xr0Var, Throwable th, Object obj) {
        vx vxVar = this.l;
        try {
            xr0Var.f(th, obj, vxVar);
        } catch (Throwable th2) {
            bq1.B(vxVar, new qf("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(op2 op2Var, Throwable th) {
        int i = m.get(this) & 536870911;
        if (i == 536870911) {
            w82.r("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            op2Var.j(i);
        } catch (Throwable th2) {
            bq1.B(this.l, new qf("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(Throwable th) {
        Throwable th2;
        sn snVar;
        while (true) {
            n.getClass();
            Unsafe unsafe = rl2.a;
            long j = q;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ts1)) {
                return;
            }
            boolean z = (objectVolatile instanceof nn) || (objectVolatile instanceof op2);
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            vn vnVar = new vn(th2, z);
            while (true) {
                Unsafe unsafe2 = rl2.a;
                snVar = this;
                if (unsafe2.compareAndSwapObject(snVar, q, objectVolatile, vnVar)) {
                    ts1 ts1Var = (ts1) objectVolatile;
                    if (ts1Var instanceof nn) {
                        snVar.k((nn) objectVolatile, th);
                    } else if (ts1Var instanceof op2) {
                        snVar.m((op2) objectVolatile, th);
                    }
                    if (!snVar.y()) {
                        snVar.o();
                    }
                    snVar.p(snVar.j);
                    return;
                }
                if (unsafe2.getObjectVolatile(snVar, j) != objectVolatile) {
                    break;
                } else {
                    this = snVar;
                }
            }
            this = snVar;
        }
    }

    public final void o() {
        o80 r = r();
        if (r == null) {
            return;
        }
        r.a();
        o.getClass();
        rl2.a.putObjectVolatile(this, p, qs1.h);
    }

    public final void p(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = m;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    w82.r("Already resumed");
                    return;
                }
                boolean z = i == 4;
                pw pwVar = this.k;
                if (!z && (pwVar instanceof g80)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.j;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        g80 g80Var = (g80) pwVar;
                        xx xxVar = g80Var.k;
                        vx context = g80Var.l.getContext();
                        if (ij.a0(xxVar, context)) {
                            ij.Z(xxVar, context, this);
                            return;
                        }
                        ve0 a = y23.a();
                        if (a.h >= 4294967296L) {
                            a.D(this);
                            return;
                        }
                        a.J(true);
                        try {
                            zk2.F(this, pwVar, true);
                            do {
                            } while (a.L());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                zk2.F(this, pwVar, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable q(e51 e51Var) {
        return e51Var.n();
    }

    public final o80 r() {
        o.getClass();
        return (o80) rl2.a.getObjectVolatile(this, p);
    }

    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        Throwable a = dj2.a(obj);
        if (a != null) {
            obj = new vt(a, false);
        }
        D(obj, this.j, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        u41 u41Var;
        boolean y = y();
        do {
            atomicIntegerFieldUpdater = m;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    w82.r("Already suspended");
                    return null;
                }
                if (y) {
                    B();
                }
                Object t = t();
                if (t instanceof vt) {
                    throw ((vt) t).a;
                }
                int i3 = this.j;
                if ((i3 != 1 && i3 != 2) || (u41Var = (u41) this.l.get(is1.q)) == null || u41Var.b()) {
                    return h(t);
                }
                CancellationException n2 = u41Var.n();
                b(n2);
                throw n2;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (r() == null) {
            v();
        }
        if (y) {
            B();
        }
        return fy.h;
    }

    public final Object t() {
        n.getClass();
        return rl2.a.getObjectVolatile(this, q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(f00.h0(this.k));
        sb.append("){");
        Object t = t();
        sb.append(t instanceof ts1 ? "Active" : t instanceof vn ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(f00.I(this));
        return sb.toString();
    }

    public final void u() {
        o80 v = v();
        if (v == null || (t() instanceof ts1)) {
            return;
        }
        v.a();
        o.getClass();
        rl2.a.putObjectVolatile(this, p, qs1.h);
    }

    public final o80 v() {
        u41 u41Var = (u41) this.l.get(is1.q);
        if (u41Var == null) {
            return null;
        }
        o80 I = f73.I(u41Var, true, new fp(this));
        while (true) {
            o.getClass();
            Unsafe unsafe = rl2.a;
            long j = p;
            sn snVar = this;
            if (!unsafe.compareAndSwapObject(snVar, j, (Object) null, I) && unsafe.getObjectVolatile(snVar, j) == null) {
                this = snVar;
            }
        }
        return I;
    }

    public final void w(Function1 function1) {
        x(new nn(1, function1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c5, code lost:
    
        z(r11, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c8, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(defpackage.ts1 r11) {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn.x(ts1):void");
    }

    public final boolean y() {
        return this.j == 2 && ((g80) this.k).n();
    }
}
