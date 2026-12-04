package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class f13 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ow i;
    public final /* synthetic */ g13 j;
    public final /* synthetic */ uz1 k;

    public /* synthetic */ f13(ow owVar, g13 g13Var, uz1 uz1Var, int i) {
        this.h = i;
        this.i = owVar;
        this.j = g13Var;
        this.k = uz1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        uz1 uz1Var = this.k;
        g13 g13Var = this.j;
        ow owVar = this.i;
        switch (i) {
            case 0:
                try {
                    g13 g13Var2 = (g13) owVar.a(g13Var);
                    if (g13Var2 == null) {
                        uz1Var.p(null);
                    } else {
                        e13 e13Var = new e13(uz1Var, 1);
                        g13 g13Var3 = g13.g;
                        g13Var2.a(e13Var, fr0.h);
                    }
                    break;
                } catch (CancellationException unused) {
                    uz1Var.n();
                    return;
                } catch (Exception e) {
                    uz1Var.o(e);
                    return;
                }
            default:
                try {
                    uz1Var.p(owVar.a(g13Var));
                    break;
                } catch (CancellationException unused2) {
                    uz1Var.n();
                    return;
                } catch (Exception e2) {
                    uz1Var.o(e2);
                    return;
                }
        }
    }
}
