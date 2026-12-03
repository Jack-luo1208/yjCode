package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class e51 implements u41 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(e51.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i;
    public static final /* synthetic */ long j;
    public static final /* synthetic */ long k;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = rl2.a;
        k = unsafe.objectFieldOffset(e51.class.getDeclaredField("_state$volatile"));
        i = AtomicReferenceFieldUpdater.newUpdater(e51.class, Object.class, "_parentHandle$volatile");
        j = unsafe.objectFieldOffset(e51.class.getDeclaredField("_parentHandle$volatile"));
    }

    public e51(boolean z) {
        this._state$volatile = z ? bq1.l : bq1.k;
    }

    public static hp G(uh1 uh1Var) {
        while (uh1Var.n()) {
            uh1Var = uh1Var.m();
        }
        while (true) {
            uh1Var = uh1Var.l();
            if (!uh1Var.n()) {
                if (uh1Var instanceof hp) {
                    return (hp) uh1Var;
                }
                if (uh1Var instanceof os1) {
                    return null;
                }
            }
        }
    }

    public static String P(Object obj) {
        if (!(obj instanceof d51)) {
            return obj instanceof nz0 ? ((nz0) obj).b() ? "Active" : "New" : obj instanceof vt ? "Cancelled" : "Completed";
        }
        d51 d51Var = (d51) obj;
        return d51Var.f() ? "Cancelling" : d51.i.get(d51Var) == 1 ? "Completing" : "Active";
    }

    public final void A(u41 u41Var) {
        qs1 qs1Var = qs1.h;
        if (u41Var == null) {
            N(qs1Var);
            return;
        }
        u41Var.start();
        gp m = u41Var.m(this);
        N(m);
        if (C()) {
            m.a();
            N(qs1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0074, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.o80 B(boolean r7, defpackage.x41 r8) {
        /*
            r6 = this;
            r8.n = r6
        L2:
            java.lang.Object r4 = r6.x()
            boolean r0 = r4 instanceof defpackage.sc0
            if (r0 == 0) goto L33
            r0 = r4
            sc0 r0 = (defpackage.sc0) r0
            boolean r1 = r0.h
            if (r1 == 0) goto L2d
        L11:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.e51.h
            r0.getClass()
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r2 = defpackage.e51.k
            r1 = r6
            r5 = r8
            boolean r6 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r6 == 0) goto L23
            goto L74
        L23:
            java.lang.Object r6 = r0.getObjectVolatile(r1, r2)
            if (r6 == r4) goto L2a
            goto L75
        L2a:
            r6 = r1
            r8 = r5
            goto L11
        L2d:
            r1 = r6
            r5 = r8
            r1.K(r0)
            goto L75
        L33:
            r1 = r6
            r5 = r8
            boolean r6 = r4 instanceof defpackage.nz0
            qs1 r8 = defpackage.qs1.h
            r0 = 0
            if (r6 == 0) goto L78
            r6 = r4
            nz0 r6 = (defpackage.nz0) r6
            os1 r2 = r6.d()
            if (r2 != 0) goto L4b
            x41 r4 = (defpackage.x41) r4
            r1.L(r4)
            goto L75
        L4b:
            boolean r3 = r5.r()
            if (r3 == 0) goto L6d
            boolean r3 = r6 instanceof defpackage.d51
            if (r3 == 0) goto L58
            d51 r6 = (defpackage.d51) r6
            goto L59
        L58:
            r6 = r0
        L59:
            if (r6 == 0) goto L5f
            java.lang.Throwable r0 = r6.e()
        L5f:
            if (r0 != 0) goto L67
            r6 = 5
            boolean r6 = r2.e(r5, r6)
            goto L72
        L67:
            if (r7 == 0) goto L8d
            r5.s(r0)
            return r8
        L6d:
            r6 = 1
            boolean r6 = r2.e(r5, r6)
        L72:
            if (r6 == 0) goto L75
        L74:
            return r5
        L75:
            r6 = r1
            r8 = r5
            goto L2
        L78:
            if (r7 == 0) goto L8d
            java.lang.Object r6 = r1.x()
            boolean r7 = r6 instanceof defpackage.vt
            if (r7 == 0) goto L85
            vt r6 = (defpackage.vt) r6
            goto L86
        L85:
            r6 = r0
        L86:
            if (r6 == 0) goto L8a
            java.lang.Throwable r0 = r6.a
        L8a:
            r5.s(r0)
        L8d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e51.B(boolean, x41):o80");
    }

    public final boolean C() {
        return !(x() instanceof nz0);
    }

    public boolean D() {
        return this instanceof fi;
    }

    public final boolean E(Object obj) {
        Object S;
        do {
            S = S(x(), obj);
            if (S == bq1.f) {
                return false;
            }
            if (S == bq1.g) {
                return true;
            }
        } while (S == bq1.h);
        e(S);
        return true;
    }

    public final Object F(Object obj) {
        Object S;
        do {
            S = S(x(), obj);
            if (S == bq1.f) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                vt vtVar = obj instanceof vt ? (vt) obj : null;
                throw new IllegalStateException(str, vtVar != null ? vtVar.a : null);
            }
        } while (S == bq1.h);
        return S;
    }

    public final void H(os1 os1Var, Throwable th) {
        os1Var.e(new ig1(4), 4);
        Object k2 = os1Var.k();
        k2.getClass();
        qf qfVar = null;
        for (uh1 uh1Var = (uh1) k2; !uh1Var.equals(os1Var); uh1Var = uh1Var.l()) {
            if ((uh1Var instanceof x41) && ((x41) uh1Var).r()) {
                try {
                    ((x41) uh1Var).s(th);
                } catch (Throwable th2) {
                    if (qfVar != null) {
                        f73.b(qfVar, th2);
                    } else {
                        qfVar = new qf("Exception in completion handler " + uh1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (qfVar != null) {
            z(qfVar);
        }
        j(th);
    }

    public void I(Object obj) {
    }

    public void J() {
    }

    public final void K(sc0 sc0Var) {
        os1 os1Var = new os1();
        nz0 kz0Var = sc0Var.h ? os1Var : new kz0(os1Var);
        while (true) {
            h.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = k;
            e51 e51Var = this;
            sc0 sc0Var2 = sc0Var;
            if (unsafe.compareAndSwapObject(e51Var, j2, sc0Var2, kz0Var) || unsafe.getObjectVolatile(e51Var, j2) != sc0Var2) {
                return;
            }
            this = e51Var;
            sc0Var = sc0Var2;
        }
    }

    public final void L(x41 x41Var) {
        x41Var.g(new os1());
        uh1 l = x41Var.l();
        while (true) {
            h.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = k;
            e51 e51Var = this;
            x41 x41Var2 = x41Var;
            if (unsafe.compareAndSwapObject(e51Var, j2, x41Var2, l) || unsafe.getObjectVolatile(e51Var, j2) != x41Var2) {
                return;
            }
            this = e51Var;
            x41Var = x41Var2;
        }
    }

    public final void M(x41 x41Var) {
        e51 e51Var;
        while (true) {
            Object x = this.x();
            if (!(x instanceof x41)) {
                if (!(x instanceof nz0) || ((nz0) x).d() == null) {
                    return;
                }
                x41Var.o();
                return;
            }
            if (x != x41Var) {
                return;
            }
            sc0 sc0Var = bq1.l;
            while (true) {
                h.getClass();
                Unsafe unsafe = rl2.a;
                long j2 = k;
                e51Var = this;
                if (unsafe.compareAndSwapObject(e51Var, j2, x, sc0Var)) {
                    return;
                }
                if (unsafe.getObjectVolatile(e51Var, j2) != x) {
                    break;
                } else {
                    this = e51Var;
                }
            }
            this = e51Var;
        }
    }

    public final void N(gp gpVar) {
        i.getClass();
        rl2.a.putObjectVolatile(this, j, gpVar);
    }

    public final int O(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof sc0;
        long j2 = k;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        if (z) {
            if (((sc0) obj).h) {
                return 0;
            }
            sc0 sc0Var = bq1.l;
            do {
                atomicReferenceFieldUpdater.getClass();
                unsafe2 = rl2.a;
                if (unsafe2.compareAndSwapObject(this, k, obj, sc0Var)) {
                    J();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j2) == obj);
            return -1;
        }
        if (!(obj instanceof kz0)) {
            return 0;
        }
        os1 os1Var = ((kz0) obj).h;
        do {
            atomicReferenceFieldUpdater.getClass();
            unsafe = rl2.a;
            if (unsafe.compareAndSwapObject(this, k, obj, os1Var)) {
                J();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j2) == obj);
        return -1;
    }

    public final boolean Q(nz0 nz0Var, Object obj) {
        Object oz0Var = obj instanceof nz0 ? new oz0((nz0) obj) : obj;
        while (true) {
            h.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = k;
            e51 e51Var = this;
            nz0 nz0Var2 = nz0Var;
            if (unsafe.compareAndSwapObject(e51Var, j2, nz0Var2, oz0Var)) {
                e51Var.I(obj);
                e51Var.o(nz0Var2, obj);
                return true;
            }
            if (unsafe.getObjectVolatile(e51Var, j2) != nz0Var2) {
                return false;
            }
            this = e51Var;
            nz0Var = nz0Var2;
        }
    }

    public final boolean R(nz0 nz0Var, Throwable th) {
        os1 v = v(nz0Var);
        if (v == null) {
            return false;
        }
        d51 d51Var = new d51(v, th);
        while (true) {
            h.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = k;
            e51 e51Var = this;
            nz0 nz0Var2 = nz0Var;
            if (unsafe.compareAndSwapObject(e51Var, j2, nz0Var2, d51Var)) {
                e51Var.H(v, th);
                return true;
            }
            if (unsafe.getObjectVolatile(e51Var, j2) != nz0Var2) {
                return false;
            }
            this = e51Var;
            nz0Var = nz0Var2;
        }
    }

    public final Object S(Object obj, Object obj2) {
        if (!(obj instanceof nz0)) {
            return bq1.f;
        }
        if (((obj instanceof sc0) || (obj instanceof x41)) && !(obj instanceof hp) && !(obj2 instanceof vt)) {
            return Q((nz0) obj, obj2) ? obj2 : bq1.h;
        }
        nz0 nz0Var = (nz0) obj;
        os1 v = v(nz0Var);
        if (v == null) {
            return bq1.h;
        }
        d51 d51Var = nz0Var instanceof d51 ? (d51) nz0Var : null;
        if (d51Var == null) {
            d51Var = new d51(v, null);
        }
        synchronized (d51Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d51.i;
            if (atomicIntegerFieldUpdater.get(d51Var) == 1) {
                return bq1.f;
            }
            atomicIntegerFieldUpdater.set(d51Var, 1);
            if (d51Var != nz0Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, nz0Var, d51Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != nz0Var) {
                        return bq1.h;
                    }
                }
            }
            boolean f = d51Var.f();
            vt vtVar = obj2 instanceof vt ? (vt) obj2 : null;
            if (vtVar != null) {
                d51Var.a(vtVar.a);
            }
            Throwable e = f ? null : d51Var.e();
            if (e != null) {
                H(v, e);
            }
            hp G = G(v);
            if (G != null && T(d51Var, G, obj2)) {
                return bq1.g;
            }
            v.e(new ig1(2), 2);
            hp G2 = G(v);
            return (G2 == null || !T(d51Var, G2, obj2)) ? q(d51Var, obj2) : bq1.g;
        }
    }

    public final boolean T(d51 d51Var, hp hpVar, Object obj) {
        while (f73.I(hpVar.o, false, new c51(this, d51Var, hpVar, obj)) == qs1.h) {
            hpVar = G(hpVar);
            if (hpVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.u41
    public boolean b() {
        Object x = x();
        return (x instanceof nz0) && ((nz0) x).b();
    }

    public void e(Object obj) {
    }

    public void f(Object obj) {
        e(obj);
    }

    @Override // defpackage.vx
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // defpackage.vx
    public final tx get(ux uxVar) {
        uxVar.getClass();
        if (a21.h(is1.q, uxVar)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.tx
    public final ux getKey() {
        return is1.q;
    }

    public final Object h(pw pwVar) {
        Object x;
        do {
            x = x();
            if (!(x instanceof nz0)) {
                if (x instanceof vt) {
                    throw ((vt) x).a;
                }
                return bq1.R(x);
            }
        } while (O(x) < 0);
        b51 b51Var = new b51(a21.G(pwVar), this);
        b51Var.u();
        b51Var.x(new nn(2, f73.I(this, true, new ej2(b51Var))));
        return b51Var.s();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r0 == defpackage.bq1.g) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0059, code lost:
    
        r0 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e51.i(java.lang.Object):boolean");
    }

    public final boolean j(Throwable th) {
        if (D()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        gp w = w();
        return (w == null || w == qs1.h) ? z : w.c(th) || z;
    }

    public String k() {
        return "Job was cancelled";
    }

    public boolean l(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return i(th) && s();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007a, code lost:
    
        return r5;
     */
    @Override // defpackage.u41
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.gp m(defpackage.e51 r7) {
        /*
            r6 = this;
            hp r5 = new hp
            r5.<init>(r7)
            r5.n = r6
        L7:
            java.lang.Object r4 = r6.x()
            boolean r7 = r4 instanceof defpackage.sc0
            if (r7 == 0) goto L35
            r7 = r4
            sc0 r7 = (defpackage.sc0) r7
            boolean r0 = r7.h
            if (r0 == 0) goto L30
        L16:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.e51.h
            r7.getClass()
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r2 = defpackage.e51.k
            r1 = r6
            boolean r6 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r6 == 0) goto L27
            goto L7a
        L27:
            java.lang.Object r6 = r0.getObjectVolatile(r1, r2)
            if (r6 == r4) goto L2e
            goto L4b
        L2e:
            r6 = r1
            goto L16
        L30:
            r1 = r6
            r1.K(r7)
            goto L4b
        L35:
            r1 = r6
            boolean r6 = r4 instanceof defpackage.nz0
            qs1 r7 = defpackage.qs1.h
            r0 = 0
            if (r6 == 0) goto L7c
            r6 = r4
            nz0 r6 = (defpackage.nz0) r6
            os1 r6 = r6.d()
            if (r6 != 0) goto L4d
            x41 r4 = (defpackage.x41) r4
            r1.L(r4)
        L4b:
            r6 = r1
            goto L7
        L4d:
            r2 = 7
            boolean r2 = r6.e(r5, r2)
            if (r2 == 0) goto L55
            goto L7a
        L55:
            r2 = 3
            boolean r6 = r6.e(r5, r2)
            java.lang.Object r1 = r1.x()
            boolean r2 = r1 instanceof defpackage.d51
            if (r2 == 0) goto L69
            d51 r1 = (defpackage.d51) r1
            java.lang.Throwable r0 = r1.e()
            goto L75
        L69:
            boolean r2 = r1 instanceof defpackage.vt
            if (r2 == 0) goto L70
            vt r1 = (defpackage.vt) r1
            goto L71
        L70:
            r1 = r0
        L71:
            if (r1 == 0) goto L75
            java.lang.Throwable r0 = r1.a
        L75:
            r5.s(r0)
            if (r6 == 0) goto L7b
        L7a:
            return r5
        L7b:
            return r7
        L7c:
            java.lang.Object r6 = r1.x()
            boolean r1 = r6 instanceof defpackage.vt
            if (r1 == 0) goto L87
            vt r6 = (defpackage.vt) r6
            goto L88
        L87:
            r6 = r0
        L88:
            if (r6 == 0) goto L8c
            java.lang.Throwable r0 = r6.a
        L8c:
            r5.s(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e51.m(e51):gp");
    }

    @Override // defpackage.vx
    public final vx minusKey(ux uxVar) {
        uxVar.getClass();
        return a21.h(is1.q, uxVar) ? xc0.h : this;
    }

    @Override // defpackage.u41
    public final CancellationException n() {
        CancellationException cancellationException;
        Object x = x();
        if (x instanceof d51) {
            Throwable e = ((d51) x).e();
            if (e == null) {
                ya.w("Job is still new or active: ", this);
                return null;
            }
            String concat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = e instanceof CancellationException ? (CancellationException) e : null;
            return cancellationException == null ? new v41(concat, e, this) : cancellationException;
        }
        if (x instanceof nz0) {
            ya.w("Job is still new or active: ", this);
            return null;
        }
        if (!(x instanceof vt)) {
            return new v41(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((vt) x).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new v41(k(), th, this) : cancellationException;
    }

    public final void o(nz0 nz0Var, Object obj) {
        gp w = w();
        if (w != null) {
            w.a();
            N(qs1.h);
        }
        qf qfVar = null;
        vt vtVar = obj instanceof vt ? (vt) obj : null;
        Throwable th = vtVar != null ? vtVar.a : null;
        if (nz0Var instanceof x41) {
            try {
                ((x41) nz0Var).s(th);
                return;
            } catch (Throwable th2) {
                z(new qf("Exception in completion handler " + nz0Var + " for " + this, th2));
                return;
            }
        }
        os1 d = nz0Var.d();
        if (d != null) {
            d.e(new ig1(1), 1);
            Object k2 = d.k();
            k2.getClass();
            for (uh1 uh1Var = (uh1) k2; !uh1Var.equals(d); uh1Var = uh1Var.l()) {
                if (uh1Var instanceof x41) {
                    try {
                        ((x41) uh1Var).s(th);
                    } catch (Throwable th3) {
                        if (qfVar != null) {
                            f73.b(qfVar, th3);
                        } else {
                            qfVar = new qf("Exception in completion handler " + uh1Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (qfVar != null) {
                z(qfVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable p(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        e51 e51Var = (e51) obj;
        Object x = e51Var.x();
        if (x instanceof d51) {
            cancellationException = ((d51) x).e();
        } else if (x instanceof vt) {
            cancellationException = ((vt) x).a;
        } else {
            if (x instanceof nz0) {
                ya.w("Cannot be cancelling child in this state: ", x);
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new v41("Parent job is ".concat(P(x)), cancellationException, e51Var) : cancellationException2;
    }

    @Override // defpackage.vx
    public final vx plus(vx vxVar) {
        vxVar.getClass();
        return vxVar == xc0.h ? this : (vx) vxVar.fold(this, new pt(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object q(d51 d51Var, Object obj) {
        d51 d51Var2;
        Throwable th;
        ArrayList<Throwable> g;
        e51 e51Var;
        d51 d51Var3;
        Throwable th2 = null;
        vt vtVar = obj instanceof vt ? (vt) obj : null;
        Throwable th3 = vtVar != null ? vtVar.a : null;
        synchronized (d51Var) {
            try {
                d51Var.f();
                g = d51Var.g(th3);
            } catch (Throwable th4) {
                d51Var2 = d51Var;
                th = th4;
            }
            try {
                if (!g.isEmpty()) {
                    Iterator it = g.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!(((Throwable) next) instanceof CancellationException)) {
                            th2 = next;
                            break;
                        }
                    }
                    th2 = th2;
                    if (th2 == null) {
                        th2 = (Throwable) g.get(0);
                    }
                } else if (d51Var.f()) {
                    th2 = new v41(k(), null, this);
                }
                if (th2 != null && g.size() > 1) {
                    Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g.size()));
                    for (Throwable th5 : g) {
                        if (th5 != th2 && th5 != th2 && !(th5 instanceof CancellationException) && newSetFromMap.add(th5)) {
                            f73.b(th2, th5);
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                d51Var2 = d51Var;
                throw th;
            }
        }
        if (th2 != null && th2 != th3) {
            obj = new vt(th2, false);
        }
        if (th2 != null && (j(th2) || y(th2))) {
            obj.getClass();
            vt.b.compareAndSet((vt) obj, 0, 1);
        }
        I(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        Object oz0Var = obj instanceof nz0 ? new oz0((nz0) obj) : obj;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = k;
            e51Var = this;
            d51Var3 = d51Var;
            if (!unsafe.compareAndSwapObject(e51Var, j2, d51Var3, oz0Var) && unsafe.getObjectVolatile(e51Var, j2) == d51Var3) {
                this = e51Var;
                d51Var = d51Var3;
            }
        }
        e51Var.o(d51Var3, obj);
        return obj;
    }

    @Override // defpackage.u41
    public final void r(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new v41(k(), null, this);
        }
        i(cancellationException);
    }

    public boolean s() {
        return true;
    }

    @Override // defpackage.u41
    public final boolean start() {
        int O;
        do {
            O = O(x());
            if (O == 0) {
                return false;
            }
        } while (O != 1);
        return true;
    }

    public boolean t() {
        return this instanceof st;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + P(x()) + '}');
        sb.append('@');
        sb.append(f00.I(this));
        return sb.toString();
    }

    @Override // defpackage.u41
    public final o80 u(boolean z, boolean z2, dl dlVar) {
        return B(z2, z ? new k21(dlVar) : new l21(dlVar));
    }

    public final os1 v(nz0 nz0Var) {
        os1 d = nz0Var.d();
        if (d != null) {
            return d;
        }
        if (nz0Var instanceof sc0) {
            return new os1();
        }
        if (nz0Var instanceof x41) {
            L((x41) nz0Var);
            return null;
        }
        ya.w("State should have list: ", nz0Var);
        return null;
    }

    public final gp w() {
        i.getClass();
        return (gp) rl2.a.getObjectVolatile(this, j);
    }

    public final Object x() {
        h.getClass();
        return rl2.a.getObjectVolatile(this, k);
    }

    public boolean y(Throwable th) {
        return false;
    }

    public void z(qf qfVar) {
        throw qfVar;
    }
}
