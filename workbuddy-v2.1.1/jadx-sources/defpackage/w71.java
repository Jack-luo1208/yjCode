package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w71 extends i81 implements p71, c81, ha1 {
    public static final HashSet k;
    public final Class i;
    public final Lazy j;

    static {
        LinkedHashSet linkedHashSet = ku2.a;
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            hashSet.add(((lq) it.next()).a().a.toString());
        }
        k = hashSet;
    }

    public w71(Class cls) {
        cls.getClass();
        this.i = cls;
        this.j = n20.N(xe1.i, new q71(this, 0));
    }

    public static iq z(lq lqVar, qk2 qk2Var) {
        w40 w40Var = qk2Var.a;
        bd0 bd0Var = new bd0(w40Var.b, lqVar.a, 0);
        gp1 f = lqVar.f();
        List w = zk2.w(w40Var.b.h().k("Any").J());
        sh1 sh1Var = w40Var.a;
        iq iqVar = new iq(bd0Var, f, pn1.i, nq.h, w, sh1Var);
        iqVar.w0(new v71(sh1Var, iqVar), dd0.h, null);
        return iqVar;
    }

    public final lq A() {
        gz1 c;
        lq lqVar = sk2.a;
        Class cls = this.i;
        cls.getClass();
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            componentType.getClass();
            c = componentType.isPrimitive() ? k61.b(componentType.getSimpleName()).c() : null;
            if (c != null) {
                return new lq(ax2.l, c.i);
            }
            xo0 g = zw2.g.g();
            return new lq(g.b(), g.a.f());
        }
        if (cls.equals(Void.TYPE)) {
            return sk2.a;
        }
        c = cls.isPrimitive() ? k61.b(cls.getSimpleName()).c() : null;
        if (c != null) {
            return new lq(ax2.l, c.h);
        }
        lq a = tf2.a(cls);
        if (!a.c) {
            String str = g41.a;
            lq f = g41.f(a.a());
            if (f != null) {
                return f;
            }
        }
        return a;
    }

    @Override // defpackage.c81
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final rn1 f() {
        return ((t71) this.j.getValue()).b();
    }

    @Override // defpackage.wp
    public final Class a() {
        return this.i;
    }

    @Override // defpackage.p71
    public final String c() {
        zg2 zg2Var = ((t71) this.j.getValue()).f;
        v91 v91Var = t71.o[3];
        return (String) zg2Var.invoke();
    }

    @Override // defpackage.p71
    public final Collection d() {
        zg2 zg2Var = ((t71) this.j.getValue()).g;
        v91 v91Var = t71.o[4];
        Object invoke = zg2Var.invoke();
        invoke.getClass();
        return (Collection) invoke;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w71) && pa3.G(this).equals(pa3.G((p71) obj));
    }

    @Override // defpackage.j71
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.p71
    public final int hashCode() {
        return pa3.G(this).hashCode();
    }

    @Override // defpackage.p71
    public final boolean j(Object obj) {
        List list = tf2.a;
        Class cls = this.i;
        cls.getClass();
        Integer num = (Integer) tf2.d.get(cls);
        if (num != null) {
            return f73.K(num.intValue(), obj);
        }
        Class cls2 = (Class) tf2.c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    @Override // defpackage.p71
    public final boolean k() {
        yb1 yb1Var = (yb1) ((t71) this.j.getValue()).c.getValue();
        if (yb1Var != null) {
            m9 m9Var = zd.c;
            v91 v91Var = zd.a[14];
            m9Var.getClass();
            v91Var.getClass();
            ql0 ql0Var = (ql0) m9Var.j;
            if (((((Number) ((cp1) m9Var.i).get(yb1Var)).intValue() >>> ql0Var.a) & ((1 << ql0Var.b) - 1)) == ql0Var.c) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.p71
    public final String l() {
        zg2 zg2Var = ((t71) this.j.getValue()).e;
        v91 v91Var = t71.o[2];
        return (String) zg2Var.invoke();
    }

    @Override // defpackage.i81
    public final Collection p() {
        rn1 f = f();
        if (f.m() == nq.i || f.m() == nq.m) {
            return zc0.h;
        }
        Collection g = f.g();
        g.getClass();
        return g;
    }

    @Override // defpackage.i81
    public final Collection q(gp1 gp1Var) {
        sl1 c0 = f().J().c0();
        hs1 hs1Var = hs1.i;
        Collection b = c0.b(gp1Var, hs1Var);
        sl1 h0 = f().h0();
        h0.getClass();
        return us.u0(b, h0.b(gp1Var, hs1Var));
    }

    @Override // defpackage.i81
    public final r02 r(int i) {
        Class<?> declaringClass;
        Class cls = this.i;
        if (cls.getSimpleName().equals("DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((w71) ah2.a.b(declaringClass)).r(i);
        }
        rn1 f = f();
        g50 g50Var = f instanceof g50 ? (g50) f : null;
        if (g50Var != null) {
            i12 i12Var = g50Var.l;
            it0 it0Var = b71.j;
            it0Var.getClass();
            g22 g22Var = (g22) zk2.n(i12Var, it0Var, i);
            if (g22Var != null) {
                ib ibVar = g50Var.s;
                return (r02) ma3.f(this.i, g22Var, (hp1) ibVar.b, (vn0) ibVar.d, g50Var.m, k.w);
            }
        }
        return null;
    }

    public final String toString() {
        lq A = A();
        xo0 xo0Var = A.a;
        return "class ".concat((xo0Var.a.c() ? "" : st2.n(new StringBuilder(), xo0Var.a.a, '.')).concat(gy2.A0(A.b.a.a, '.', '$')));
    }

    @Override // defpackage.i81
    public final Collection u(gp1 gp1Var) {
        sl1 c0 = f().J().c0();
        hs1 hs1Var = hs1.i;
        Collection c = c0.c(gp1Var, hs1Var);
        sl1 h0 = f().h0();
        h0.getClass();
        return us.u0(c, h0.c(gp1Var, hs1Var));
    }
}
