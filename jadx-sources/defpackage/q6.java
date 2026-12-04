package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q6 {
    public static final LinkedHashMap c;
    public final ie a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (p6 p6Var : p6.values()) {
            String str = p6Var.h;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, p6Var);
            }
        }
        c = linkedHashMap;
    }

    public q6(ie ieVar) {
        this.a = ieVar;
    }

    public static ArrayList a(Object obj, boolean z) {
        l6 l6Var = (l6) obj;
        l6Var.getClass();
        Map f = l6Var.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : f.entrySet()) {
            at.W(arrayList, (!z || a21.h((gp1) entry.getKey(), i51.b)) ? j((bv) entry.getValue()) : zc0.h);
        }
        return arrayList;
    }

    public static Object c(Object obj, xo0 xo0Var) {
        for (Object obj2 : e(obj)) {
            if (a21.h(d(obj2), xo0Var)) {
                return obj2;
            }
        }
        return null;
    }

    public static xo0 d(Object obj) {
        l6 l6Var = (l6) obj;
        l6Var.getClass();
        return l6Var.e();
    }

    public static Iterable e(Object obj) {
        w6 annotations;
        l6 l6Var = (l6) obj;
        l6Var.getClass();
        rn1 d = t40.d(l6Var);
        return (d == null || (annotations = d.getAnnotations()) == null) ? zc0.h : annotations;
    }

    public static boolean f(Object obj, xo0 xo0Var) {
        Iterable e = e(obj);
        if ((e instanceof Collection) && ((Collection) e).isEmpty()) {
            return false;
        }
        Iterator it = e.iterator();
        while (it.hasNext()) {
            if (a21.h(d(it.next()), xo0Var)) {
                return true;
            }
        }
        return false;
    }

    public static List j(bv bvVar) {
        if (!(bvVar instanceof lc)) {
            return bvVar instanceof sd0 ? zk2.w(((sd0) bvVar).c.c()) : zc0.h;
        }
        Iterable iterable = (Iterable) ((lc) bvVar).a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            at.W(arrayList, j((bv) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0194  */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [ft1] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.l41 b(defpackage.l41 r19, defpackage.w6 r20) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6.b(l41, w6):l41");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r8.equals("ALWAYS") != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r8.equals("UNKNOWN") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r8.equals("NEVER") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
    
        if (r8.equals("MAYBE") == false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.gt1 g(java.lang.Object r8, boolean r9) {
        /*
            r7 = this;
            xo0 r0 = d(r8)
            r1 = 0
            if (r0 != 0) goto L9
            goto L8f
        L9:
            ie r7 = r7.a
            java.lang.Object r7 = r7.k
            j r7 = (defpackage.j) r7
            java.lang.Object r7 = r7.invoke(r0)
            wh2 r7 = (defpackage.wh2) r7
            r7.getClass()
            wh2 r2 = defpackage.wh2.IGNORE
            if (r7 != r2) goto L1d
            return r1
        L1d:
            java.util.Set r2 = defpackage.j51.k
            boolean r2 = r2.contains(r0)
            ft1 r3 = defpackage.ft1.j
            r4 = 0
            if (r2 == 0) goto L29
            goto L81
        L29:
            java.util.Set r2 = defpackage.j51.l
            boolean r2 = r2.contains(r0)
            ft1 r5 = defpackage.ft1.i
            if (r2 == 0) goto L35
        L33:
            r3 = r5
            goto L81
        L35:
            java.util.Set r2 = defpackage.j51.m
            boolean r2 = r2.contains(r0)
            ft1 r6 = defpackage.ft1.h
            if (r2 == 0) goto L41
        L3f:
            r3 = r6
            goto L81
        L41:
            xo0 r2 = defpackage.j51.g
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L8f
            java.util.ArrayList r8 = a(r8, r4)
            java.lang.Object r8 = defpackage.us.j0(r8)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L81
            int r0 = r8.hashCode()
            switch(r0) {
                case 73135176: goto L78;
                case 74175084: goto L6f;
                case 433141802: goto L66;
                case 1933739535: goto L5d;
                default: goto L5c;
            }
        L5c:
            goto L8f
        L5d:
            java.lang.String r0 = "ALWAYS"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L8f
            goto L81
        L66:
            java.lang.String r0 = "UNKNOWN"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L3f
            goto L8f
        L6f:
            java.lang.String r0 = "NEVER"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L33
            goto L8f
        L78:
            java.lang.String r0 = "MAYBE"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L33
            goto L8f
        L81:
            gt1 r8 = new gt1
            wh2 r0 = defpackage.wh2.WARN
            if (r7 != r0) goto L88
            goto L8a
        L88:
            if (r9 == 0) goto L8b
        L8a:
            r4 = 1
        L8b:
            r8.<init>(r3, r4)
            return r8
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6.g(java.lang.Object, boolean):gt1");
    }

    public final wh2 h(Object obj) {
        String str;
        g51 g51Var = (g51) this.a.j;
        wh2 wh2Var = (wh2) g51Var.c.get(d(obj));
        if (wh2Var != null) {
            return wh2Var;
        }
        Object c2 = c(obj, j51.p);
        if (c2 == null || (str = (String) us.j0(a(c2, false))) == null) {
            return null;
        }
        wh2 wh2Var2 = g51Var.b;
        if (wh2Var2 != null) {
            return wh2Var2;
        }
        int hashCode = str.hashCode();
        if (hashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return wh2.IGNORE;
            }
            return null;
        }
        if (hashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return wh2.STRICT;
            }
            return null;
        }
        if (hashCode == 2656902 && str.equals("WARN")) {
            return wh2.WARN;
        }
        return null;
    }

    public final Object i(Object obj) {
        Object obj2;
        obj.getClass();
        if (!((g51) this.a.j).d) {
            if (us.d0(j51.j, d(obj)) || f(obj, j51.d)) {
                return obj;
            }
            if (f(obj, j51.e)) {
                rn1 d = t40.d((l6) obj);
                d.getClass();
                ConcurrentHashMap concurrentHashMap = this.b;
                Object obj3 = concurrentHashMap.get(d);
                if (obj3 != null) {
                    return obj3;
                }
                Iterator it = e(obj).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = i(it.next());
                    if (obj2 != null) {
                        break;
                    }
                }
                if (obj2 != null) {
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(d, obj2);
                    return putIfAbsent == null ? obj2 : putIfAbsent;
                }
            }
        }
        return null;
    }
}
