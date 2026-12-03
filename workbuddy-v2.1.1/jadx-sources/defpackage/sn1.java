package defpackage;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class sn1 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final qk2 a(Class cls) {
        x3 x3Var;
        sx1 sx1Var;
        cls.getClass();
        ClassLoader d = tf2.d(cls);
        ag3 ag3Var = new ag3(d);
        ConcurrentHashMap concurrentHashMap = a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(ag3Var);
        if (weakReference != null) {
            qk2 qk2Var = (qk2) weakReference.get();
            if (qk2Var != null) {
                return qk2Var;
            }
            concurrentHashMap.remove(ag3Var, weakReference);
        }
        ks1 ks1Var = ks1.q;
        fg2 fg2Var = new fg2(d);
        ClassLoader classLoader = Unit.class.getClassLoader();
        classLoader.getClass();
        fg2 fg2Var2 = new fg2(classLoader);
        fg2 fg2Var3 = new fg2(d);
        js1 js1Var = js1.t;
        ks1 ks1Var2 = ks1.s;
        sh1 sh1Var = new sh1("DeserializationComponentsForJava.ModuleData");
        n51 n51Var = new n51(sh1Var);
        wn1 wn1Var = new wn1(gp1.g("<" + ("runtime module for " + d) + '>'), sh1Var, n51Var, 56);
        js2 js2Var = sh1Var.a;
        js2Var.lock();
        try {
            if (n51Var.a != null) {
                throw new AssertionError("Built-ins module is already set: " + n51Var.a + " (attempting to reset to " + wn1Var + ")");
            }
            n51Var.a = wn1Var;
            js2Var.unlock();
            n51Var.f = new l51(wn1Var, 0);
            k50 k50Var = new k50();
            uz1 uz1Var = new uz1(12, false);
            l lVar = new l(sh1Var, wn1Var);
            ls1 ls1Var = ls1.q;
            ld1 ld1Var = new ld1(1, 9, 0);
            t31 t31Var = s31.d;
            ld1 ld1Var2 = t31Var.b;
            wh2 wh2Var = (ld1Var2 == null || ld1Var2.k - ld1Var.k > 0) ? t31Var.a : t31Var.c;
            wh2Var.getClass();
            ie ieVar = new ie(new g51(wh2Var, wh2Var == wh2.WARN ? null : wh2Var), new j(16, ld1Var));
            ms1 ms1Var = ms1.t;
            ms1 ms1Var2 = ms1.p;
            ls1 ls1Var2 = new ls1(sh1Var);
            is1 is1Var = is1.t;
            jj1 jj1Var = jj1.o;
            fh2 fh2Var = new fh2(wn1Var, lVar);
            q6 q6Var = new q6(ieVar);
            nb0 nb0Var = nb0.p;
            ls1 ls1Var3 = new ls1(new ms1(20));
            ks1 ks1Var3 = ks1.p;
            es1.b.getClass();
            fs1 fs1Var = ds1.b;
            be1 be1Var = new be1(new v31(sh1Var, fg2Var3, fg2Var, k50Var, ms1Var, js1Var, ms1Var2, ls1Var2, ks1Var2, uz1Var, ls1Var, is1Var, jj1Var, wn1Var, fh2Var, q6Var, ls1Var3, ks1Var3, nb0Var, fs1Var, ieVar, new js1(17)));
            kn1 kn1Var = kn1.g;
            kn1Var.getClass();
            jp0 jp0Var = new jp0(fg2Var, 8, k50Var);
            c9 c9Var = new c9(wn1Var, lVar, sh1Var, fg2Var);
            c9Var.n = kn1Var;
            List w = zk2.w(g30.a);
            vc1 vc1Var = wn1Var.k;
            n51 n51Var2 = vc1Var instanceof n51 ? (n51) vc1Var : null;
            ls1 ls1Var4 = ls1.p;
            if (n51Var2 == null || (x3Var = n51Var2.J()) == null) {
                x3Var = nb0.i;
            }
            if (n51Var2 == null || (sx1Var = n51Var2.J()) == null) {
                sx1Var = nb0.r;
            }
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            ag3 ag3Var2 = ag3Var;
            w40 w40Var = new w40(sh1Var, wn1Var, jp0Var, c9Var, be1Var, js1Var, ls1Var4, zc0.h, lVar, x3Var, sx1Var, c71.a, fs1Var, new ls1(sh1Var), w, ks1Var);
            k50Var.a = w40Var;
            uz1Var.i = new oc0(12, be1Var);
            q51 J = n51Var.J();
            q51 J2 = n51Var.J();
            ls1 ls1Var5 = new ls1(sh1Var);
            J.getClass();
            J2.getClass();
            s51 s51Var = new s51(sh1Var, fg2Var2, wn1Var);
            tw2 tw2Var = new tw2(24, s51Var);
            zk zkVar = zk.m;
            s51Var.c = new w40(sh1Var, wn1Var, tw2Var, new m9(wn1Var, lVar, zkVar), s51Var, vs.P(new yk(sh1Var, wn1Var), new k51(sh1Var, wn1Var)), lVar, J, J2, zkVar.a, fs1Var, ls1Var5, 262144);
            wn1Var.n = new vn0(1, mc.C0(new wn1[]{wn1Var}));
            wn1Var.o = new gu(vs.P(be1Var, s51Var), "CompositeProvider@RuntimeModuleData for " + wn1Var);
            qk2 qk2Var2 = new qk2(w40Var, new rz(k50Var, fg2Var));
            while (true) {
                ag3 ag3Var3 = ag3Var2;
                ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(ag3Var3, new WeakReference(qk2Var2));
                if (weakReference2 == null) {
                    return qk2Var2;
                }
                qk2 qk2Var3 = (qk2) weakReference2.get();
                if (qk2Var3 != null) {
                    return qk2Var3;
                }
                concurrentHashMap3.remove(ag3Var3, weakReference2);
                ag3Var2 = ag3Var3;
                concurrentHashMap2 = concurrentHashMap3;
            }
        } finally {
        }
    }
}
