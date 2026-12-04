package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class v40 {
    public static final u40 a;
    public static final u40 b;
    public static final u40 c;
    public static final u40 d;
    public static final u40 e;
    public static final u40 f;
    public static final u40 g;
    public static final u40 h;
    public static final u40 i;
    public static final u40 j;
    public static final nb0 k;
    public static final jj1 l;
    public static final is1 m;
    public static final eo1 n;
    public static final HashMap o;

    static {
        mf3 mf3Var = mf3.k;
        u40 u40Var = new u40(mf3Var, 0);
        a = u40Var;
        nf3 nf3Var = nf3.k;
        u40 u40Var2 = new u40(nf3Var, 1);
        b = u40Var2;
        of3 of3Var = of3.k;
        u40 u40Var3 = new u40(of3Var, 2);
        c = u40Var3;
        jf3 jf3Var = jf3.k;
        u40 u40Var4 = new u40(jf3Var, 3);
        d = u40Var4;
        pf3 pf3Var = pf3.k;
        u40 u40Var5 = new u40(pf3Var, 4);
        e = u40Var5;
        lf3 lf3Var = lf3.k;
        u40 u40Var6 = new u40(lf3Var, 5);
        f = u40Var6;
        if3 if3Var = if3.k;
        u40 u40Var7 = new u40(if3Var, 6);
        g = u40Var7;
        kf3 kf3Var = kf3.k;
        u40 u40Var8 = new u40(kf3Var, 7);
        h = u40Var8;
        qf3 qf3Var = qf3.k;
        u40 u40Var9 = new u40(qf3Var, 8);
        i = u40Var9;
        Collections.unmodifiableSet(mc.E0(new u40[]{u40Var, u40Var2, u40Var4, u40Var6}));
        HashMap hashMap = new HashMap(6);
        hashMap.put(u40Var2, 0);
        hashMap.put(u40Var, 0);
        hashMap.put(u40Var4, 1);
        hashMap.put(u40Var3, 1);
        hashMap.put(u40Var5, 2);
        Collections.unmodifiableMap(hashMap);
        j = u40Var5;
        int i2 = 17;
        k = new nb0(i2);
        l = new jj1(i2);
        m = new is1(i2);
        try {
            Iterator it = Arrays.asList(new eo1[0]).iterator();
            n = it.hasNext() ? (eo1) it.next() : eo1.a;
            HashMap hashMap2 = new HashMap();
            o = hashMap2;
            hashMap2.put(mf3Var, u40Var);
            hashMap2.put(nf3Var, u40Var2);
            hashMap2.put(of3Var, u40Var3);
            hashMap2.put(jf3Var, u40Var4);
            hashMap2.put(pf3Var, u40Var5);
            hashMap2.put(lf3Var, u40Var6);
            hashMap2.put(if3Var, u40Var7);
            hashMap2.put(kf3Var, u40Var8);
            hashMap2.put(qf3Var, u40Var9);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v40.a(int):void");
    }

    public static Integer b(u40 u40Var, u40 u40Var2) {
        if (u40Var == null) {
            a(12);
            throw null;
        }
        ra3 ra3Var = u40Var.a;
        if (u40Var2 == null) {
            a(13);
            throw null;
        }
        ra3 ra3Var2 = u40Var2.a;
        Integer a2 = ra3Var.a(ra3Var2);
        if (a2 != null) {
            return a2;
        }
        Integer a3 = ra3Var2.a(ra3Var);
        if (a3 != null) {
            return Integer.valueOf(-a3.intValue());
        }
        return null;
    }

    public static o00 c(he2 he2Var, o00 o00Var, k00 k00Var) {
        o00 c2;
        if (o00Var == null) {
            a(8);
            throw null;
        }
        if (k00Var == null) {
            a(9);
            throw null;
        }
        for (o00 o00Var2 = (o00) o00Var.a(); o00Var2 != null && o00Var2.getVisibility() != f; o00Var2 = (o00) r40.i(o00Var2, o00.class, true)) {
            if (!o00Var2.getVisibility().a(he2Var, o00Var2, k00Var)) {
                return o00Var2;
            }
        }
        if (!(o00Var instanceof b63) || (c2 = c(he2Var, ((b63) o00Var).M, k00Var)) == null) {
            return null;
        }
        return c2;
    }

    public static boolean d(o00 o00Var, k00 k00Var) {
        if (k00Var != null) {
            nb0 f2 = r40.f(k00Var);
            return f2 != nb0.s && f2 == r40.f(o00Var);
        }
        a(7);
        throw null;
    }

    public static boolean e(u40 u40Var) {
        if (u40Var != null) {
            return u40Var == a || u40Var == b;
        }
        a(14);
        throw null;
    }

    public static u40 f(ra3 ra3Var) {
        if (ra3Var == null) {
            a(15);
            throw null;
        }
        u40 u40Var = (u40) o.get(ra3Var);
        if (u40Var != null) {
            return u40Var;
        }
        w82.o("Inapplicable visibility: ", ra3Var);
        return null;
    }
}
