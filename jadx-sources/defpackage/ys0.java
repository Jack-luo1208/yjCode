package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ys0 {
    public static final ys0 c = new ys0(vs.P(ss0.c, vs0.c, ts0.c, us0.c));
    public final List a;
    public final LinkedHashMap b;

    public ys0(List list) {
        this.a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            xo0 xo0Var = ((ws0) obj).a;
            Object obj2 = linkedHashMap.get(xo0Var);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(xo0Var, obj2);
            }
            ((List) obj2).add(obj);
        }
        this.b = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0016 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.xs0 a(defpackage.xo0 r8, java.lang.String r9) {
        /*
            r7 = this;
            r8.getClass()
            r9.getClass()
            java.util.LinkedHashMap r7 = r7.b
            java.lang.Object r7 = r7.get(r8)
            java.util.List r7 = (java.util.List) r7
            r8 = 0
            if (r7 != 0) goto L12
            goto L65
        L12:
            java.util.Iterator r7 = r7.iterator()
        L16:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r7.next()
            ws0 r0 = (defpackage.ws0) r0
            java.lang.String r1 = r0.b
            r2 = 0
            boolean r1 = defpackage.gy2.D0(r9, r1, r2)
            if (r1 == 0) goto L16
            java.lang.String r1 = r0.b
            int r1 = r1.length()
            java.lang.String r1 = r9.substring(r1)
            int r3 = r1.length()
            if (r3 != 0) goto L3d
        L3b:
            r1 = r8
            goto L5a
        L3d:
            int r3 = r1.length()
            r4 = r2
        L42:
            if (r2 >= r3) goto L56
            char r5 = r1.charAt(r2)
            int r5 = r5 + (-48)
            if (r5 < 0) goto L3b
            r6 = 10
            if (r5 >= r6) goto L3b
            int r4 = r4 * 10
            int r4 = r4 + r5
            int r2 = r2 + 1
            goto L42
        L56:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L5a:
            if (r1 == 0) goto L16
            int r7 = r1.intValue()
            xs0 r8 = new xs0
            r8.<init>(r0, r7)
        L65:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys0.a(xo0, java.lang.String):xs0");
    }
}
