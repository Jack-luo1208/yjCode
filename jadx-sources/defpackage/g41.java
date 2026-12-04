package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g41 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final lq e;
    public static final xo0 f;
    public static final lq g;
    public static final HashMap h;
    public static final HashMap i;
    public static final HashMap j;
    public static final HashMap k;
    public static final HashMap l;
    public static final HashMap m;
    public static final List n;

    static {
        StringBuilder sb = new StringBuilder();
        ss0 ss0Var = ss0.c;
        sb.append(ss0Var.a);
        sb.append('.');
        sb.append(ss0Var.b);
        a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        ts0 ts0Var = ts0.c;
        sb2.append(ts0Var.a);
        sb2.append('.');
        sb2.append(ts0Var.b);
        b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        vs0 vs0Var = vs0.c;
        sb3.append(vs0Var.a);
        sb3.append('.');
        sb3.append(vs0Var.b);
        c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        us0 us0Var = us0.c;
        sb4.append(us0Var.a);
        sb4.append('.');
        sb4.append(us0Var.b);
        d = sb4.toString();
        lq o0 = f00.o0(new xo0("kotlin.jvm.functions.FunctionN"));
        e = o0;
        f = o0.a();
        g = xw2.u;
        d(Class.class);
        h = new HashMap();
        i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        l = new HashMap();
        m = new HashMap();
        lq o02 = f00.o0(zw2.B);
        xo0 xo0Var = zw2.J;
        xo0 xo0Var2 = o02.a;
        f41 f41Var = new f41(d(Iterable.class), o02, new lq(xo0Var2, ir0.A0(xo0Var, xo0Var2), false));
        lq o03 = f00.o0(zw2.A);
        xo0 xo0Var3 = zw2.I;
        xo0 xo0Var4 = o03.a;
        f41 f41Var2 = new f41(d(Iterator.class), o03, new lq(xo0Var4, ir0.A0(xo0Var3, xo0Var4), false));
        lq o04 = f00.o0(zw2.C);
        xo0 xo0Var5 = zw2.K;
        xo0 xo0Var6 = o04.a;
        f41 f41Var3 = new f41(d(Collection.class), o04, new lq(xo0Var6, ir0.A0(xo0Var5, xo0Var6), false));
        lq o05 = f00.o0(zw2.D);
        xo0 xo0Var7 = zw2.L;
        xo0 xo0Var8 = o05.a;
        f41 f41Var4 = new f41(d(List.class), o05, new lq(xo0Var8, ir0.A0(xo0Var7, xo0Var8), false));
        lq o06 = f00.o0(zw2.F);
        xo0 xo0Var9 = zw2.N;
        xo0 xo0Var10 = o06.a;
        f41 f41Var5 = new f41(d(Set.class), o06, new lq(xo0Var10, ir0.A0(xo0Var9, xo0Var10), false));
        lq o07 = f00.o0(zw2.E);
        xo0 xo0Var11 = zw2.M;
        xo0 xo0Var12 = o07.a;
        f41 f41Var6 = new f41(d(ListIterator.class), o07, new lq(xo0Var12, ir0.A0(xo0Var11, xo0Var12), false));
        xo0 xo0Var13 = zw2.G;
        lq o08 = f00.o0(xo0Var13);
        xo0 xo0Var14 = zw2.O;
        xo0 xo0Var15 = o08.a;
        f41 f41Var7 = new f41(d(Map.class), o08, new lq(xo0Var15, ir0.A0(xo0Var14, xo0Var15), false));
        lq d2 = f00.o0(xo0Var13).d(zw2.H.a.f());
        xo0 xo0Var16 = zw2.P;
        xo0 xo0Var17 = d2.a;
        List<f41> P = vs.P(f41Var, f41Var2, f41Var3, f41Var4, f41Var5, f41Var6, f41Var7, new f41(d(Map.Entry.class), d2, new lq(xo0Var17, ir0.A0(xo0Var16, xo0Var17), false)));
        n = P;
        c(Object.class, zw2.a);
        c(String.class, zw2.f);
        c(CharSequence.class, zw2.e);
        b(Throwable.class, zw2.k);
        c(Cloneable.class, zw2.c);
        c(Number.class, zw2.i);
        b(Comparable.class, zw2.l);
        c(Enum.class, zw2.j);
        b(Annotation.class, zw2.s);
        for (f41 f41Var8 : P) {
            lq lqVar = f41Var8.a;
            lq lqVar2 = f41Var8.b;
            lq lqVar3 = f41Var8.c;
            a(lqVar, lqVar2);
            i.put(lqVar3.a().a, lqVar);
            l.put(lqVar3, lqVar2);
            m.put(lqVar2, lqVar3);
            xo0 a2 = lqVar2.a();
            xo0 a3 = lqVar3.a();
            j.put(lqVar3.a().a, a2);
            k.put(a2.a, a3);
        }
        for (k61 k61Var : k61.values()) {
            xo0 xo0Var18 = k61Var.k;
            if (xo0Var18 == null) {
                k61.a(15);
                throw null;
            }
            lq lqVar4 = new lq(xo0Var18.b(), xo0Var18.a.f());
            gz1 c2 = k61Var.c();
            c2.getClass();
            xo0 a4 = ax2.l.a(c2.h);
            a(lqVar4, new lq(a4.b(), a4.a.f()));
        }
        for (lq lqVar5 : rt.a) {
            xo0 xo0Var19 = new xo0("kotlin.jvm.internal." + lqVar5.f().b() + "CompanionObject");
            a(new lq(xo0Var19.b(), xo0Var19.a.f()), lqVar5.d(lu2.b));
        }
        for (int i2 = 0; i2 < 23; i2++) {
            xo0 xo0Var20 = new xo0(jv1.d(i2, "kotlin.jvm.functions.Function"));
            a(new lq(xo0Var20.b(), xo0Var20.a.f()), new lq(ax2.l, gp1.e("Function" + i2)));
            i.put(new xo0(b + i2).a, g);
        }
        for (int i3 = 0; i3 < 22; i3++) {
            us0 us0Var2 = us0.c;
            i.put(new xo0((us0Var2.a + '.' + us0Var2.b) + i3).a, g);
        }
        xo0 xo0Var21 = new xo0("kotlin.concurrent.atomics.AtomicInt");
        lq d3 = d(AtomicInteger.class);
        HashMap hashMap = i;
        hashMap.put(xo0Var21.a, d3);
        hashMap.put(new xo0("kotlin.concurrent.atomics.AtomicLong").a, d(AtomicLong.class));
        hashMap.put(new xo0("kotlin.concurrent.atomics.AtomicBoolean").a, d(AtomicBoolean.class));
        hashMap.put(new xo0("kotlin.concurrent.atomics.AtomicReference").a, d(AtomicReference.class));
        hashMap.put(new xo0("kotlin.concurrent.atomics.AtomicIntArray").a, d(AtomicIntegerArray.class));
        hashMap.put(new xo0("kotlin.concurrent.atomics.AtomicLongArray").a, d(AtomicLongArray.class));
        hashMap.put(new xo0("kotlin.concurrent.atomics.AtomicArray").a, d(AtomicReferenceArray.class));
        hashMap.put(zw2.b.g().a, d(Void.class));
    }

    public static void a(lq lqVar, lq lqVar2) {
        h.put(lqVar.a().a, lqVar2);
        i.put(lqVar2.a().a, lqVar);
    }

    public static void b(Class cls, xo0 xo0Var) {
        lq d2 = d(cls);
        xo0Var.getClass();
        a(d2, new lq(xo0Var.b(), xo0Var.a.f()));
    }

    public static void c(Class cls, yo0 yo0Var) {
        b(cls, yo0Var.g());
    }

    public static lq d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return d(declaringClass).d(gp1.e(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        xo0 xo0Var = new xo0(canonicalName);
        return new lq(xo0Var.b(), xo0Var.a.f());
    }

    public static boolean e(yo0 yo0Var, String str) {
        Integer u0;
        String str2 = yo0Var.a;
        if (gy2.D0(str2, str, false)) {
            String substring = str2.substring(str.length());
            if ((substring.length() <= 0 || !pa3.v(substring.charAt(0), '0', false)) && (u0 = fy2.u0(substring)) != null && u0.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    public static lq f(xo0 xo0Var) {
        xo0Var.getClass();
        return (lq) h.get(xo0Var.a);
    }

    public static lq g(yo0 yo0Var) {
        yo0Var.getClass();
        return (e(yo0Var, a) || e(yo0Var, c)) ? e : (e(yo0Var, b) || e(yo0Var, d)) ? g : (lq) i.get(yo0Var);
    }
}
