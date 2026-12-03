package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gd0 extends p30 {
    public final vl1 c;
    public final ds2 d;
    public final boolean e;
    public final boolean f;

    public gd0(lf lfVar, vl1 vl1Var, ds2 ds2Var, boolean z) {
        super(lfVar);
        this.c = vl1Var;
        this.d = ds2Var;
        this.e = z;
        this.f = true;
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        ed0 ed0Var = (ed0) obj;
        try {
            ir0.d0();
            int i2 = i & 1;
            lf lfVar = this.b;
            if (i2 == 1 && ed0Var != null && (i & 10) == 0) {
                ed0Var.L();
                if (ed0Var.i != gy0.c) {
                    j10 m = j10.m(ed0Var.h);
                    if (m != null) {
                        try {
                            j10 z = (this.f && this.e) ? this.c.z(this.d, m) : null;
                            if (z != null) {
                                try {
                                    ed0 ed0Var2 = new ed0(z);
                                    ed0Var2.m(ed0Var);
                                    try {
                                        lfVar.g(1.0f);
                                        lfVar.e(i, ed0Var2);
                                        return;
                                    } finally {
                                        ed0Var2.close();
                                    }
                                } finally {
                                    z.close();
                                }
                            }
                        } finally {
                            m.close();
                        }
                    }
                    lfVar.e(i, ed0Var);
                    return;
                }
            }
            lfVar.e(i, ed0Var);
        } finally {
            ir0.d0();
        }
    }
}
