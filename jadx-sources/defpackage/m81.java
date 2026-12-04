package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m81 extends o71 implements gs0, k81, jr0, Function1, kr0, lr0, mr0, nr0, or0, pr0, qr0, rr0, sr0, tr0, Function2, ur0, vr0, wr0, xr0, yr0, zr0, as0, bs0, cs0, ds0 {
    public static final /* synthetic */ v91[] t = {ah2.a.f(new v02(m81.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};
    public final i81 n;
    public final String o;
    public final Object p;
    public final zg2 q;
    public final Lazy r;
    public final Lazy s;

    /* JADX WARN: Multi-variable type inference failed */
    public m81(i81 i81Var, String str, String str2, ms0 ms0Var, Object obj) {
        this.n = i81Var;
        this.o = str2;
        this.p = obj;
        this.q = a21.L(ms0Var, new d1(this, str, 12, false));
        l81 l81Var = new l81(this, 0 == true ? 1 : 0);
        xe1 xe1Var = xe1.i;
        this.r = n20.N(xe1Var, l81Var);
        this.s = n20.N(xe1Var, new l81(this, 1));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m81(defpackage.i81 r8, defpackage.ms0 r9) {
        /*
            r7 = this;
            r9.getClass()
            r0 = r9
            l00 r0 = (defpackage.l00) r0
            gp1 r0 = r0.getName()
            java.lang.String r3 = r0.b()
            r3.getClass()
            ij r0 = defpackage.sk2.c(r9)
            java.lang.String r4 = r0.a()
            java.lang.Object r6 = defpackage.qm.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m81.<init>(i81, ms0):void");
    }

    @Override // defpackage.zr0
    public final Object a(wk2 wk2Var, kb0 kb0Var, kb0 kb0Var2, kb0 kb0Var3, ke2 ke2Var) {
        return call(wk2Var, kb0Var, kb0Var2, kb0Var3, ke2Var);
    }

    public final boolean equals(Object obj) {
        m81 b = ma3.b(obj);
        return b != null && a21.h(this.n, b.n) && getName().equals(b.getName()) && a21.h(this.o, b.o) && a21.h(this.p, b.p);
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // defpackage.gs0
    public final int getArity() {
        um o = o();
        o.getClass();
        return o.a().size();
    }

    @Override // defpackage.k71
    public final String getName() {
        String b = ((l00) r()).getName().b();
        b.getClass();
        return b;
    }

    public final int hashCode() {
        return this.o.hashCode() + ((getName().hashCode() + (this.n.hashCode() * 31)) * 31);
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // defpackage.k81
    public final boolean isExternal() {
        return r().isExternal();
    }

    @Override // defpackage.k81
    public final boolean isInfix() {
        return r().isInfix();
    }

    @Override // defpackage.k81
    public final boolean isInline() {
        return r().isInline();
    }

    @Override // defpackage.k81
    public final boolean isOperator() {
        return r().isOperator();
    }

    @Override // defpackage.k71
    public final boolean isSuspend() {
        return r().isSuspend();
    }

    @Override // defpackage.o71
    public final um o() {
        return (um) this.r.getValue();
    }

    @Override // defpackage.o71
    public final i81 p() {
        return this.n;
    }

    @Override // defpackage.o71
    public final um q() {
        return (um) this.s.getValue();
    }

    public final String toString() {
        m40 m40Var = dh2.a;
        return dh2.b(r());
    }

    @Override // defpackage.o71
    public final boolean u() {
        return this.p != qm.NO_RECEIVER;
    }

    public final kn v(Constructor constructor, ms0 ms0Var, boolean z) {
        Object obj = this.p;
        if (!z) {
            bq bqVar = ms0Var instanceof bq ? (bq) ms0Var : null;
            if (bqVar != null && !v40.e(bqVar.getVisibility())) {
                rn1 y = bqVar.y();
                y.getClass();
                if (!d01.e(y) && !r40.p(bqVar.y())) {
                    List f0 = bqVar.f0();
                    f0.getClass();
                    if (!f0.isEmpty()) {
                        Iterator it = f0.iterator();
                        while (it.hasNext()) {
                            ed1 type = ((eb3) it.next()).getType();
                            type.getClass();
                            if (jo0.R(type)) {
                                if (u()) {
                                    return new vm(constructor, pa3.i(obj, r()), 0);
                                }
                                Class declaringClass = constructor.getDeclaringClass();
                                declaringClass.getClass();
                                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                genericParameterTypes.getClass();
                                return new wm(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : mc.j0(genericParameterTypes, 0, genericParameterTypes.length - 1)), 0);
                            }
                        }
                    }
                }
            }
        }
        if (u()) {
            return new vm(constructor, pa3.i(obj, r()), 1);
        }
        Class declaringClass2 = constructor.getDeclaringClass();
        declaringClass2.getClass();
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        Class<?> cls = (declaringClass4 == null || Modifier.isStatic(declaringClass3.getModifiers())) ? null : declaringClass4;
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        genericParameterTypes2.getClass();
        return new wm(constructor, declaringClass2, cls, genericParameterTypes2, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r1.isInterface() == true) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.en w(java.lang.reflect.Method r6, boolean r7) {
        /*
            r5 = this;
            boolean r0 = r5.u()
            r1 = 0
            if (r0 == 0) goto L4e
            hn r0 = new hn
            ms0 r2 = r5.r()
            pd1 r2 = r2.r()
            java.lang.Object r3 = r5.p
            if (r2 == 0) goto L42
            ed1 r2 = r2.getType()
            int r4 = defpackage.d01.a
            k63 r2 = r2.h0()
            cr r2 = r2.c()
            if (r2 == 0) goto L29
            boolean r1 = defpackage.d01.b(r2)
        L29:
            r2 = 1
            if (r1 != r2) goto L42
            java.lang.Class[] r1 = r6.getParameterTypes()
            r1.getClass()
            java.lang.Object r1 = defpackage.mc.p0(r1)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L42
            boolean r1 = r1.isInterface()
            if (r1 != r2) goto L42
            goto L4a
        L42:
            ms0 r5 = r5.r()
            java.lang.Object r3 = defpackage.pa3.i(r3, r5)
        L4a:
            r0.<init>(r6, r7, r3)
            return r0
        L4e:
            jn r5 = new jn
            r7 = 6
            r0 = 2
            r5.<init>(r6, r1, r7, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m81.w(java.lang.reflect.Method, boolean):en");
    }

    @Override // defpackage.o71
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final ms0 r() {
        v91 v91Var = t[0];
        Object invoke = this.q.invoke();
        invoke.getClass();
        return (ms0) invoke;
    }
}
