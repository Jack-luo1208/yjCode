package defpackage;

import java.util.concurrent.Executor;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class b13 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ uz1 b;
    public final /* synthetic */ ow c;
    public final /* synthetic */ Executor d;

    public /* synthetic */ b13(uz1 uz1Var, ow owVar, Executor executor, int i) {
        this.a = i;
        this.b = uz1Var;
        this.c = owVar;
        this.d = executor;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        int i = this.a;
        Executor executor = this.d;
        ow owVar = this.c;
        uz1 uz1Var = this.b;
        switch (i) {
            case 0:
                g13 g13Var2 = g13.g;
                ms1.f(uz1Var, owVar, g13Var, executor);
                break;
            default:
                g13 g13Var3 = g13.g;
                try {
                    executor.execute(new f13(owVar, g13Var, uz1Var, 1));
                } catch (Exception e) {
                    uz1Var.o(new qf(e));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
