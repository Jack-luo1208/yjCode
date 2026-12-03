package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r73 {
    public static final r73 b = new r73(p73.a);
    public final p73 a;

    public r73(p73 p73Var) {
        this.a = p73Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0021 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r73.a(int):void");
    }

    public static ib3 b(ib3 ib3Var, ib3 ib3Var2) {
        if (ib3Var == null) {
            a(38);
            throw null;
        }
        if (ib3Var2 == null) {
            a(39);
            throw null;
        }
        ib3 ib3Var3 = ib3.j;
        if (ib3Var == ib3Var3) {
            if (ib3Var2 != null) {
                return ib3Var2;
            }
            a(40);
            throw null;
        }
        if (ib3Var2 == ib3Var3) {
            if (ib3Var != null) {
                return ib3Var;
            }
            a(41);
            throw null;
        }
        if (ib3Var == ib3Var2) {
            if (ib3Var2 != null) {
                return ib3Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + ib3Var + "' and projection kind '" + ib3Var2 + "' cannot be combined");
    }

    public static int c(ib3 ib3Var, ib3 ib3Var2) {
        ib3 ib3Var3 = ib3.l;
        ib3 ib3Var4 = ib3.k;
        if (ib3Var == ib3Var4 && ib3Var2 == ib3Var3) {
            return 3;
        }
        return (ib3Var == ib3Var3 && ib3Var2 == ib3Var4) ? 2 : 1;
    }

    public static r73 d(ed1 ed1Var) {
        if (ed1Var == null) {
            a(6);
            throw null;
        }
        return new r73(m63.b.a(ed1Var.h0(), ed1Var.d0()));
    }

    public static r73 e(p73 p73Var, p73 p73Var2) {
        if (p73Var == null) {
            a(3);
            throw null;
        }
        if (p73Var2 == null) {
            a(4);
            throw null;
        }
        if (p73Var.e()) {
            p73Var = p73Var2;
        } else if (!p73Var2.e()) {
            p73Var = new l70(p73Var, p73Var2);
        }
        return new r73(p73Var);
    }

    public static String g(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (tx2.L(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    public final ed1 f(ed1 ed1Var, ib3 ib3Var) {
        if (ed1Var == null) {
            a(9);
            throw null;
        }
        if (this.a.e()) {
            return ed1Var;
        }
        try {
            ed1 b2 = i(new cx2(ed1Var, ib3Var), null, 0).b();
            if (b2 != null) {
                return b2;
            }
            a(12);
            throw null;
        } catch (q73 e) {
            return he0.c(ge0.r, e.getMessage());
        }
    }

    public final ed1 h(ed1 ed1Var, ib3 ib3Var) {
        if (ed1Var == null) {
            a(14);
            throw null;
        }
        if (ib3Var == null) {
            a(15);
            throw null;
        }
        p73 p73Var = this.a;
        m73 cx2Var = new cx2(p73Var.f(ed1Var, ib3Var), ib3Var);
        if (!p73Var.e()) {
            try {
                cx2Var = i(cx2Var, null, 0);
            } catch (q73 unused) {
                cx2Var = null;
            }
        }
        if (p73Var.a() || p73Var.b()) {
            boolean b2 = p73Var.b();
            if (cx2Var != null) {
                if (!cx2Var.c()) {
                    ed1 b3 = cx2Var.b();
                    b3.getClass();
                    if (u73.c(b3, k6.q, null)) {
                        ib3 a = cx2Var.a();
                        a.getClass();
                        if (a == ib3.l) {
                            cx2Var = new cx2((ed1) wa2.c(b3).b, a);
                        } else if (b2) {
                            cx2Var = new cx2((ed1) wa2.c(b3).a, a);
                        } else {
                            zn znVar = new zn();
                            r73 r73Var = new r73(znVar);
                            if (!znVar.e()) {
                                try {
                                    cx2Var = r73Var.i(cx2Var, null, 0);
                                } catch (q73 unused2) {
                                }
                            }
                        }
                    }
                }
            }
            cx2Var = null;
        }
        if (cx2Var == null) {
            return null;
        }
        return cx2Var.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x028e, code lost:
    
        if (r0 != 2) goto L139;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.m73 i(defpackage.m73 r17, defpackage.h73 r18, int r19) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r73.i(m73, h73, int):m73");
    }
}
