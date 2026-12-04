package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ji extends gd {
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji(String str, d7[] d7VarArr, Function1 function1, int i) {
        super(str, d7VarArr, function1, 1);
        this.j = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji(String str, d7[] d7VarArr, Function1 function1, boolean z, int i) {
        super(str, d7VarArr, function1, 1);
        this.j = i;
    }

    @Override // defpackage.gd
    public final void g(Object[] objArr, h02 h02Var, xa xaVar) {
        int i = this.j;
        es0 es0Var = this.i;
        switch (i) {
            case 0:
                h02Var.b(((Boolean) ((Function1) es0Var).invoke(b7.b(this, objArr, xaVar))).booleanValue());
                break;
            case 1:
                h02Var.d(((Number) ((Function1) es0Var).invoke(b7.b(this, objArr, xaVar))).doubleValue());
                break;
            case 2:
                h02Var.e(((Number) ((Function1) es0Var).invoke(b7.b(this, objArr, xaVar))).floatValue());
                break;
            case 3:
                h02Var.c(((Number) ((Function1) es0Var).invoke(b7.b(this, objArr, xaVar))).intValue());
                break;
            default:
                h02Var.resolve((String) ((Function1) es0Var).invoke(b7.b(this, objArr, xaVar)));
                break;
        }
    }
}
