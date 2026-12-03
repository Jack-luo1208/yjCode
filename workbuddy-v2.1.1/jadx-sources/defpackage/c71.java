package defpackage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c71 {
    public static final pg0 a;

    static {
        pg0 pg0Var = new pg0();
        pg0Var.a(b71.a);
        pg0Var.a(b71.b);
        pg0Var.a(b71.c);
        pg0Var.a(b71.d);
        pg0Var.a(b71.e);
        pg0Var.a(b71.f);
        pg0Var.a(b71.g);
        pg0Var.a(b71.h);
        pg0Var.a(b71.i);
        pg0Var.a(b71.j);
        pg0Var.a(b71.k);
        pg0Var.a(b71.l);
        pg0Var.a(b71.m);
        pg0Var.a(b71.n);
        a = pg0Var;
    }

    public static f61 a(l12 l12Var, hp1 hp1Var, vn0 vn0Var) {
        String o0;
        l12Var.getClass();
        hp1Var.getClass();
        vn0Var.getClass();
        it0 it0Var = b71.a;
        it0Var.getClass();
        t61 t61Var = (t61) zk2.m(l12Var, it0Var);
        String string = (t61Var == null || (t61Var.i & 1) != 1) ? "<init>" : hp1Var.getString(t61Var.j);
        if (t61Var == null || (t61Var.i & 2) != 2) {
            List<y22> list = l12Var.l;
            list.getClass();
            ArrayList arrayList = new ArrayList(ws.T(list));
            for (y22 y22Var : list) {
                y22Var.getClass();
                String e = e(f73.h0(y22Var, vn0Var), hp1Var);
                if (e == null) {
                    return null;
                }
                arrayList.add(e);
            }
            o0 = us.o0(arrayList, "", "(", ")V", null, 56);
        } else {
            o0 = hp1Var.getString(t61Var.k);
        }
        return new f61(string, o0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x004a: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x004c A[HIDDEN]
          (r4v2 java.lang.String) from 0x004d: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:20:0x004a, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static defpackage.e61 b(defpackage.g22 r4, defpackage.hp1 r5, defpackage.vn0 r6, boolean r7) {
        /*
            r4.getClass()
            r5.getClass()
            r6.getClass()
            it0 r0 = defpackage.b71.d
            r0.getClass()
            java.lang.Object r0 = defpackage.zk2.m(r4, r0)
            v61 r0 = (defpackage.v61) r0
            r1 = 0
            if (r0 != 0) goto L18
            goto L4c
        L18:
            int r2 = r0.i
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L21
            s61 r0 = r0.j
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 != 0) goto L27
            if (r7 == 0) goto L27
            goto L4c
        L27:
            if (r0 == 0) goto L31
            int r7 = r0.i
            r7 = r7 & r3
            if (r7 != r3) goto L31
            int r7 = r0.j
            goto L33
        L31:
            int r7 = r4.m
        L33:
            if (r0 == 0) goto L42
            int r2 = r0.i
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L42
            int r4 = r0.k
            java.lang.String r4 = r5.getString(r4)
            goto L4d
        L42:
            q22 r4 = defpackage.f73.S(r4, r6)
            java.lang.String r4 = e(r4, r5)
            if (r4 != 0) goto L4d
        L4c:
            return r1
        L4d:
            e61 r6 = new e61
            java.lang.String r5 = r5.getString(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c71.b(g22, hp1, vn0, boolean):e61");
    }

    public static f61 c(y12 y12Var, hp1 hp1Var, vn0 vn0Var) {
        String concat;
        y12Var.getClass();
        hp1Var.getClass();
        vn0Var.getClass();
        it0 it0Var = b71.b;
        it0Var.getClass();
        t61 t61Var = (t61) zk2.m(y12Var, it0Var);
        int i = (t61Var == null || (t61Var.i & 1) != 1) ? y12Var.m : t61Var.j;
        if (t61Var == null || (t61Var.i & 2) != 2) {
            List Q = vs.Q(f73.P(y12Var, vn0Var));
            List<y22> list = y12Var.w;
            list.getClass();
            ArrayList arrayList = new ArrayList(ws.T(list));
            for (y22 y22Var : list) {
                y22Var.getClass();
                arrayList.add(f73.h0(y22Var, vn0Var));
            }
            ArrayList u0 = us.u0(Q, arrayList);
            ArrayList arrayList2 = new ArrayList(ws.T(u0));
            Iterator it = u0.iterator();
            while (it.hasNext()) {
                String e = e((q22) it.next(), hp1Var);
                if (e == null) {
                    return null;
                }
                arrayList2.add(e);
            }
            String e2 = e(f73.R(y12Var, vn0Var), hp1Var);
            if (e2 == null) {
                return null;
            }
            concat = us.o0(arrayList2, "", "(", ")", null, 56).concat(e2);
        } else {
            concat = hp1Var.getString(t61Var.k);
        }
        return new f61(hp1Var.getString(i), concat);
    }

    public static final boolean d(g22 g22Var) {
        g22Var.getClass();
        rl0 rl0Var = x51.a;
        Object k = g22Var.k(b71.e);
        k.getClass();
        return rl0Var.c(((Number) k).intValue()).booleanValue();
    }

    public static String e(q22 q22Var, hp1 hp1Var) {
        if (q22Var.p()) {
            return pq.b(hp1Var.l0(q22Var.p));
        }
        return null;
    }

    public static final Pair f(String[] strArr, String[] strArr2) {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(nh.a(strArr));
        h61 g = g(byteArrayInputStream, strArr2);
        q61 q61Var = i12.T;
        q61Var.getClass();
        ls lsVar = new ls(byteArrayInputStream);
        j0 j0Var = (j0) q61Var.b(lsVar, a);
        try {
            lsVar.a(0);
            if (j0Var.b()) {
                return new Pair(g, (i12) j0Var);
            }
            j21 j21Var = new j21(new qf().getMessage());
            j21Var.h = j0Var;
            throw j21Var;
        } catch (j21 e) {
            e.h = j0Var;
            throw e;
        }
    }

    public static h61 g(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        a71 a71Var = (a71) a71.o.a(byteArrayInputStream, a);
        a71Var.getClass();
        return new h61(a71Var, strArr);
    }

    public static final Pair h(String[] strArr, String[] strArr2) {
        strArr.getClass();
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(nh.a(strArr));
        h61 g = g(byteArrayInputStream, strArr2);
        q61 q61Var = c22.s;
        q61Var.getClass();
        ls lsVar = new ls(byteArrayInputStream);
        j0 j0Var = (j0) q61Var.b(lsVar, a);
        try {
            lsVar.a(0);
            if (j0Var.b()) {
                return new Pair(g, (c22) j0Var);
            }
            j21 j21Var = new j21(new qf().getMessage());
            j21Var.h = j0Var;
            throw j21Var;
        } catch (j21 e) {
            e.h = j0Var;
            throw e;
        }
    }
}
