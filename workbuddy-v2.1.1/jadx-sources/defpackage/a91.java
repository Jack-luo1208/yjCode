package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class a91 implements jr0 {
    public final /* synthetic */ int h;
    public final c91 i;

    public /* synthetic */ a91(c91 c91Var, int i) {
        this.h = i;
        this.i = c91Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    @Override // defpackage.jr0
    public final Object invoke() {
        ?? w;
        List list;
        int i = this.h;
        c91 c91Var = this.i;
        switch (i) {
            case 0:
                zg2 zg2Var = c91Var.c;
                v91 v91Var = c91.g[0];
                wg2 wg2Var = (wg2) zg2Var.invoke();
                if (wg2Var == null) {
                    return rl1.b;
                }
                zg2 zg2Var2 = c91Var.a;
                v91 v91Var2 = f81.b[0];
                Object invoke = zg2Var2.invoke();
                invoke.getClass();
                rz rzVar = ((qk2) invoke).b;
                k50 k50Var = (k50) rzVar.i;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) rzVar.k;
                Class cls = wg2Var.a;
                lq a = tf2.a(cls);
                Object obj = concurrentHashMap.get(a);
                if (obj == null) {
                    xo0 xo0Var = tf2.a(cls).a;
                    xv0 xv0Var = wg2Var.b;
                    wc1 wc1Var = (wc1) xv0Var.c;
                    wc1 wc1Var2 = wc1.MULTIFILE_CLASS;
                    if (wc1Var == wc1Var2) {
                        String[] strArr = (String[]) xv0Var.e;
                        if (wc1Var != wc1Var2) {
                            strArr = null;
                        }
                        if (strArr != null) {
                            list = Arrays.asList(strArr);
                            list.getClass();
                        } else {
                            list = null;
                        }
                        if (list == null) {
                            list = zc0.h;
                        }
                        w = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            xo0 xo0Var2 = new xo0(v51.c((String) it.next()).a.replace('/', '.'));
                            xo0 b = xo0Var2.b();
                            gp1 f = xo0Var2.a.f();
                            xo0 xo0Var3 = xo0.c;
                            yo0 yo0Var = fr0.L(f).a;
                            yo0Var.c();
                            fg2 fg2Var = (fg2) rzVar.j;
                            k50Var.c().c.getClass();
                            kn1.g.getClass();
                            String A0 = gy2.A0(yo0Var.a, '.', '$');
                            if (!b.a.c()) {
                                A0 = b + '.' + A0;
                            }
                            oc0 a2 = fg2Var.a(A0);
                            wg2 wg2Var2 = a2 != null ? (wg2) a2.i : null;
                            if (wg2Var2 != null) {
                                w.add(wg2Var2);
                            }
                        }
                    } else {
                        w = zk2.w(wg2Var);
                    }
                    bd0 bd0Var = new bd0(k50Var.c().b, xo0Var, 0);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = w.iterator();
                    while (it2.hasNext()) {
                        r50 a3 = k50Var.a(bd0Var, (wg2) it2.next());
                        if (a3 != null) {
                            arrayList.add(a3);
                        }
                    }
                    sl1 n = m83.n(us.G0(arrayList), "package " + xo0Var + " (" + wg2Var + ')');
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(a, n);
                    obj = putIfAbsent == null ? n : putIfAbsent;
                }
                obj.getClass();
                return (sl1) obj;
            default:
                zg2 zg2Var3 = c91Var.c;
                v91 v91Var3 = c91.g[0];
                wg2 wg2Var3 = (wg2) zg2Var3.invoke();
                if (wg2Var3 == null) {
                    return null;
                }
                xv0 xv0Var2 = wg2Var3.b;
                String[] strArr2 = (String[]) xv0Var2.e;
                String[] strArr3 = (String[]) xv0Var2.g;
                if (strArr2 == null || strArr3 == null) {
                    return null;
                }
                Pair h = c71.h(strArr2, strArr3);
                return new v53((h61) h.h, (c22) h.i, (kn1) xv0Var2.d);
        }
    }
}
