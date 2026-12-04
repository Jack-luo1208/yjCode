package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class e13 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ uz1 b;

    public /* synthetic */ e13(uz1 uz1Var, int i) {
        this.a = i;
        this.b = uz1Var;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        int i = this.a;
        uz1 uz1Var = this.b;
        switch (i) {
            case 0:
                if (g13Var.e()) {
                    uz1Var.n();
                } else if (g13Var.f()) {
                    uz1Var.o(g13Var.c());
                } else {
                    uz1Var.p(g13Var.d());
                }
                break;
            default:
                if (g13Var.e()) {
                    uz1Var.n();
                } else if (g13Var.f()) {
                    uz1Var.o(g13Var.c());
                } else {
                    uz1Var.p(g13Var.d());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
