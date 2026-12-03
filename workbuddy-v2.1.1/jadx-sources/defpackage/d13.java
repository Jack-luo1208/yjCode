package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d13 implements qw {
    public final /* synthetic */ uz1 a;
    public final /* synthetic */ qw b;
    public final /* synthetic */ Executor c;

    public d13(uz1 uz1Var, qw qwVar, Executor executor) {
        this.a = uz1Var;
        this.b = qwVar;
        this.c = executor;
    }

    @Override // defpackage.qw
    public final void a(j13 j13Var) {
        uz1 uz1Var = this.a;
        qw qwVar = this.b;
        try {
            this.c.execute(new uu0(uz1Var, qwVar, j13Var));
        } catch (Exception e) {
            uz1Var.o(new qf(e));
        }
    }
}
