package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class wy1 implements Function1 {
    public final /* synthetic */ int h;
    public final String i;
    public final String j;

    public /* synthetic */ wy1(String str, int i, String str2) {
        this.h = i;
        this.i = str;
        this.j = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        String str = this.j;
        String str2 = this.i;
        as2 as2Var = (as2) obj;
        switch (i) {
            case 0:
                as2Var.getClass();
                k41 k41Var = yy1.b;
                as2Var.a(str2, k41Var);
                k41 k41Var2 = yy1.a;
                as2Var.a(str, k41Var, k41Var, k41Var2, k41Var2);
                as2Var.c(str2, k41Var2);
                break;
            case 1:
                as2Var.getClass();
                k41 k41Var3 = yy1.b;
                as2Var.a(str2, k41Var3);
                as2Var.a(str, k41Var3, k41Var3, k41Var3);
                as2Var.c(str2, k41Var3);
                break;
            case 2:
                as2Var.getClass();
                k41 k41Var4 = yy1.b;
                as2Var.a(str2, k41Var4);
                k41 k41Var5 = yy1.c;
                k41 k41Var6 = yy1.a;
                as2Var.a(str, k41Var4, k41Var4, k41Var5, k41Var6);
                as2Var.c(str2, k41Var6);
                break;
            case 3:
                as2Var.getClass();
                k41 k41Var7 = yy1.b;
                as2Var.a(str2, k41Var7);
                k41 k41Var8 = yy1.c;
                as2Var.a(str2, k41Var8);
                k41 k41Var9 = yy1.a;
                as2Var.a(str, k41Var7, k41Var8, k41Var8, k41Var9);
                as2Var.c(str2, k41Var9);
                break;
            case 4:
                as2Var.getClass();
                k41 k41Var10 = yy1.c;
                as2Var.a(str2, k41Var10);
                as2Var.c(str, yy1.b, k41Var10);
                break;
            default:
                as2Var.getClass();
                as2Var.a(str2, yy1.a);
                as2Var.c(str, yy1.b, yy1.c);
                break;
        }
        return Unit.INSTANCE;
    }
}
