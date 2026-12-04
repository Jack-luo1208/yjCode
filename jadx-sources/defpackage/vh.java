package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vh extends p30 {
    public final /* synthetic */ int c = 1;
    public final th d;
    public final boolean e;
    public final Object f;

    public vh(lf lfVar, th thVar, vl1 vl1Var, boolean z) {
        super(lfVar);
        this.d = thVar;
        this.f = vl1Var;
        this.e = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh(wh whVar, lf lfVar, th thVar, boolean z) {
        super(lfVar);
        this.f = whVar;
        this.d = thVar;
        this.e = z;
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        j10 z;
        j10 j10Var;
        int i2 = this.c;
        th thVar = this.d;
        Object obj2 = this.f;
        boolean z2 = this.e;
        boolean z3 = true;
        lf lfVar = this.b;
        switch (i2) {
            case 0:
                j10 j10Var2 = (j10) obj;
                vl1 vl1Var = ((wh) obj2).b;
                try {
                    ir0.d0();
                    if ((i & 1) != 1) {
                        z3 = false;
                    }
                    if (j10Var2 != null) {
                        if (!((hs) j10Var2.u()).F() && (i & 8) != 8) {
                            if (!z3 && (j10Var = vl1Var.get(thVar)) != null) {
                                try {
                                    hz0 f = ((hs) j10Var2.u()).f();
                                    hz0 f2 = ((hs) j10Var.u()).f();
                                    if (f2.c || f2.a >= f.a) {
                                        lfVar.e(i, j10Var);
                                        j10Var.close();
                                    }
                                } finally {
                                    j10Var.close();
                                }
                            }
                            z = z2 ? vl1Var.z(thVar, j10Var2) : null;
                            if (z3) {
                                try {
                                    lfVar.g(1.0f);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (z != null) {
                                j10Var2 = z;
                            }
                            lfVar.e(i, j10Var2);
                            j10.n(z);
                        }
                        lfVar.e(i, j10Var2);
                    } else if (z3) {
                        lfVar.e(i, null);
                    }
                    return;
                } finally {
                    ir0.d0();
                }
            default:
                j10 j10Var3 = (j10) obj;
                if (j10Var3 == null) {
                    if ((i & 1) == 1) {
                        lfVar.e(i, null);
                        return;
                    }
                    return;
                } else {
                    if ((i & 1) == 1) {
                        z = z2 ? ((vl1) obj2).z(thVar, j10Var3) : null;
                        try {
                            lfVar.g(1.0f);
                            if (z != null) {
                                j10Var3 = z;
                            }
                            lfVar.e(i, j10Var3);
                            return;
                        } finally {
                            j10.n(z);
                        }
                    }
                    return;
                }
        }
    }
}
