package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class xy1 implements Function1 {
    public final /* synthetic */ int h;
    public final String i;

    public /* synthetic */ xy1(String str, int i) {
        this.h = i;
        this.i = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        String str = this.i;
        as2 as2Var = (as2) obj;
        switch (i) {
            case 0:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case 1:
                as2Var.getClass();
                k41 k41Var = yy1.b;
                as2Var.c(str, k41Var, k41Var);
                break;
            case 2:
                as2Var.getClass();
                k41 k41Var2 = yy1.b;
                as2Var.a(str, k41Var2, k41Var2);
                break;
            case 3:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case 4:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            default:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
        }
        return Unit.INSTANCE;
    }
}
