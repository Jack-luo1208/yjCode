package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class zw2 {
    public static final xo0 A;
    public static final xo0 B;
    public static final xo0 C;
    public static final xo0 D;
    public static final xo0 E;
    public static final xo0 F;
    public static final xo0 G;
    public static final xo0 H;
    public static final xo0 I;
    public static final xo0 J;
    public static final xo0 K;
    public static final xo0 L;
    public static final xo0 M;
    public static final xo0 N;
    public static final xo0 O;
    public static final xo0 P;
    public static final yo0 Q;
    public static final lq R;
    public static final lq S;
    public static final lq T;
    public static final lq U;
    public static final lq V;
    public static final xo0 W;
    public static final xo0 X;
    public static final xo0 Y;
    public static final xo0 Z;
    public static final xo0 a0;
    public static final xo0 b0;
    public static final xo0 c0;
    public static final yo0 d;
    public static final HashSet d0;
    public static final yo0 e;
    public static final HashSet e0;
    public static final yo0 f;
    public static final HashMap f0;
    public static final yo0 g;
    public static final HashMap g0;
    public static final yo0 h;
    public static final yo0 i;
    public static final yo0 j;
    public static final xo0 k;
    public static final xo0 l;
    public static final xo0 m;
    public static final xo0 n;
    public static final xo0 o;
    public static final xo0 p;
    public static final xo0 q;
    public static final xo0 r;
    public static final xo0 s;
    public static final xo0 t;
    public static final xo0 u;
    public static final xo0 v;
    public static final xo0 w;
    public static final xo0 x;
    public static final xo0 y;
    public static final xo0 z;
    public static final yo0 a = d("Any").a;
    public static final yo0 b = d("Nothing").a;
    public static final yo0 c = d("Cloneable").a;

    static {
        d("Suppress");
        d = d("Unit").a;
        e = d("CharSequence").a;
        f = d("String").a;
        g = d("Array").a;
        h = d("Boolean").a;
        d("Char");
        d("Byte");
        d("Short");
        d("Int");
        d("Long");
        d("Float");
        d("Double");
        i = d("Number").a;
        j = d("Enum").a;
        d("Function");
        k = d("Throwable");
        l = d("Comparable");
        xo0 xo0Var = ax2.o;
        xo0Var.a(gp1.e("IntRange"));
        xo0Var.a(gp1.e("LongRange"));
        m = d("Deprecated");
        d("DeprecatedSinceKotlin");
        n = d("DeprecationLevel");
        o = d("ReplaceWith");
        p = d("ExtensionFunctionType");
        q = d("ContextFunctionTypeParams");
        xo0 d2 = d("ParameterName");
        r = d2;
        f00.o0(d2);
        s = d("Annotation");
        xo0 a2 = a("Target");
        t = a2;
        f00.o0(a2);
        u = a("AnnotationTarget");
        v = a("AnnotationRetention");
        xo0 a3 = a("Retention");
        w = a3;
        f00.o0(a3);
        f00.o0(a("Repeatable"));
        x = a("MustBeDocumented");
        y = d("UnsafeVariance");
        d("PublishedApi");
        ax2.p.a(gp1.e("AccessibleLateinitPropertyLiteral"));
        xo0 xo0Var2 = new xo0("kotlin.internal.PlatformDependent");
        z = xo0Var2;
        f00.o0(xo0Var2);
        A = b("Iterator");
        B = b("Iterable");
        C = b("Collection");
        D = b("List");
        E = b("ListIterator");
        F = b("Set");
        xo0 b2 = b("Map");
        G = b2;
        H = b2.a(gp1.e("Entry"));
        I = b("MutableIterator");
        J = b("MutableIterable");
        K = b("MutableCollection");
        L = b("MutableList");
        M = b("MutableListIterator");
        N = b("MutableSet");
        xo0 b3 = b("MutableMap");
        O = b3;
        P = b3.a(gp1.e("MutableEntry"));
        Q = e("KClass");
        e("KType");
        e("KCallable");
        e("KProperty0");
        e("KProperty1");
        e("KProperty2");
        e("KMutableProperty0");
        e("KMutableProperty1");
        e("KMutableProperty2");
        yo0 e2 = e("KProperty");
        e("KMutableProperty");
        R = f00.o0(e2.g());
        e("KDeclarationContainer");
        e("findAssociatedObject");
        xo0 d3 = d("UByte");
        xo0 d4 = d("UShort");
        xo0 d5 = d("UInt");
        xo0 d6 = d("ULong");
        S = f00.o0(d3);
        T = f00.o0(d4);
        U = f00.o0(d5);
        V = f00.o0(d6);
        W = d("UByteArray");
        X = d("UShortArray");
        Y = d("UIntArray");
        Z = d("ULongArray");
        c("AtomicInt");
        c("AtomicLong");
        c("AtomicBoolean");
        c("AtomicReference");
        a0 = c("AtomicIntArray");
        b0 = c("AtomicLongArray");
        c0 = c("AtomicArray");
        int length = gz1.values().length;
        HashSet hashSet = new HashSet(length < 3 ? 3 : (length / 3) + length + 1);
        for (gz1 gz1Var : gz1.values()) {
            hashSet.add(gz1Var.h);
        }
        d0 = hashSet;
        int length2 = gz1.values().length;
        HashSet hashSet2 = new HashSet(length2 < 3 ? 3 : (length2 / 3) + length2 + 1);
        for (gz1 gz1Var2 : gz1.values()) {
            hashSet2.add(gz1Var2.i);
        }
        e0 = hashSet2;
        int length3 = gz1.values().length;
        HashMap hashMap = new HashMap(length3 < 3 ? 3 : (length3 / 3) + length3 + 1);
        for (gz1 gz1Var3 : gz1.values()) {
            String b4 = gz1Var3.h.b();
            b4.getClass();
            hashMap.put(d(b4).a, gz1Var3);
        }
        f0 = hashMap;
        int length4 = gz1.values().length;
        HashMap hashMap2 = new HashMap(length4 >= 3 ? (length4 / 3) + length4 + 1 : 3);
        for (gz1 gz1Var4 : gz1.values()) {
            String b5 = gz1Var4.i.b();
            b5.getClass();
            hashMap2.put(d(b5).a, gz1Var4);
        }
        g0 = hashMap2;
    }

    public static xo0 a(String str) {
        return ax2.m.a(gp1.e(str));
    }

    public static xo0 b(String str) {
        return ax2.n.a(gp1.e(str));
    }

    public static xo0 c(String str) {
        return ax2.q.a(gp1.e(str));
    }

    public static xo0 d(String str) {
        return ax2.l.a(gp1.e(str));
    }

    public static final yo0 e(String str) {
        return ax2.i.a(gp1.e(str)).a;
    }
}
