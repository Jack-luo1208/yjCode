package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class de2 extends i13 {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ fe2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de2(fe2 fe2Var) {
        super(st2.o(new StringBuilder(), fe2Var.g, " writer"), true);
        this.f = fe2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de2(fe2 fe2Var, String str) {
        super(str, true);
        this.f = fe2Var;
    }

    @Override // defpackage.i13
    public final long a() {
        int i = this.e;
        fe2 fe2Var = this.f;
        switch (i) {
            case 0:
                try {
                    if (fe2Var.i()) {
                    }
                } catch (IOException e) {
                    fe2Var.c(e, null);
                    return -1L;
                }
                break;
            default:
                vd2 vd2Var = fe2Var.b;
                vd2Var.getClass();
                vd2Var.d();
                break;
        }
        return -1L;
    }
}
