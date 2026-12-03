package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class vy1 implements Function1 {
    public final /* synthetic */ int h;
    public final String i;

    public /* synthetic */ vy1(String str, int i) {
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
                k41 k41Var = yy1.b;
                as2Var.a(str, k41Var, k41Var);
                break;
            case 1:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case 2:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case 3:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case 4:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case BinaryTag.LIST /* 6 */:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case BinaryTag.MAP /* 7 */:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case 8:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case 9:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case 10:
                as2Var.getClass();
                as2Var.c(str, yy1.b);
                break;
            case 11:
                as2Var.getClass();
                k41 k41Var2 = yy1.b;
                as2Var.a(str, k41Var2, k41Var2, k41Var2);
                break;
            case 12:
                as2Var.getClass();
                k41 k41Var3 = yy1.b;
                as2Var.a(str, k41Var3);
                as2Var.a(str, k41Var3);
                as2Var.c(str, yy1.a);
                break;
            case 13:
                as2Var.getClass();
                k41 k41Var4 = yy1.b;
                as2Var.a(str, k41Var4);
                as2Var.a(str, k41Var4);
                as2Var.c(str, yy1.a);
                break;
            case 14:
                as2Var.getClass();
                k41 k41Var5 = yy1.b;
                as2Var.a(str, k41Var5);
                as2Var.a(str, k41Var5);
                as2Var.a(str, k41Var5);
                as2Var.b(k61.BOOLEAN);
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                as2Var.getClass();
                k41 k41Var6 = yy1.b;
                as2Var.a(str, k41Var6, k41Var6, k41Var6, k41Var6);
                break;
            case 16:
                as2Var.getClass();
                k41 k41Var7 = yy1.b;
                as2Var.a(str, k41Var7);
                as2Var.a(str, k41Var7);
                as2Var.c(str, yy1.a);
                break;
            case 17:
                as2Var.getClass();
                k41 k41Var8 = yy1.b;
                as2Var.a(str, k41Var8, k41Var8);
                as2Var.b(k61.BOOLEAN);
                break;
            case 18:
                as2Var.getClass();
                k41 k41Var9 = yy1.b;
                as2Var.a(str, k41Var9);
                as2Var.a(str, k41Var9);
                as2Var.c(str, yy1.a);
                break;
            case 19:
                as2Var.getClass();
                as2Var.c(str, yy1.b, yy1.c);
                break;
            case 20:
                as2Var.getClass();
                as2Var.c(str, yy1.c);
                break;
            case 21:
                as2Var.getClass();
                as2Var.a(str, yy1.b, yy1.c);
                break;
            case 22:
                as2Var.getClass();
                as2Var.c(str, yy1.a);
                break;
            case 23:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                as2Var.b(k61.BOOLEAN);
                break;
            case 24:
                as2Var.getClass();
                k41 k41Var10 = yy1.b;
                as2Var.a(str, k41Var10);
                as2Var.a(str, k41Var10);
                as2Var.b(k61.BOOLEAN);
                break;
            case 25:
                as2Var.getClass();
                as2Var.a(str, yy1.b);
                break;
            case 26:
                as2Var.getClass();
                k41 k41Var11 = yy1.b;
                as2Var.c(str, k41Var11, k41Var11);
                break;
            case 27:
                as2Var.getClass();
                k41 k41Var12 = yy1.b;
                as2Var.a(str, k41Var12);
                as2Var.a(str, k41Var12);
                break;
            case 28:
                as2Var.getClass();
                k41 k41Var13 = yy1.b;
                as2Var.a(str, k41Var13);
                as2Var.c(str, k41Var13);
                break;
            default:
                as2Var.getClass();
                k41 k41Var14 = yy1.b;
                as2Var.a(str, k41Var14);
                as2Var.a(str, k41Var14);
                as2Var.c(str, k41Var14);
                break;
        }
        return Unit.INSTANCE;
    }
}
