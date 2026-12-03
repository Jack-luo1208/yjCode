package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class eu implements Function1 {
    public final /* synthetic */ int h;
    public final xo0 i;

    public /* synthetic */ eu(xo0 xo0Var, int i) {
        this.h = i;
        this.i = xo0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        xo0 xo0Var = this.i;
        switch (i) {
            case 0:
                w6 w6Var = (w6) obj;
                w6Var.getClass();
                return w6Var.i(xo0Var);
            default:
                xo0 xo0Var2 = (xo0) obj;
                xo0Var2.getClass();
                return Boolean.valueOf(!xo0Var2.a.c() && xo0Var2.b().equals(xo0Var));
        }
    }
}
