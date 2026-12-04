package defpackage;

import expo.modules.kotlin.jni.JavaCallback;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class dl extends rs0 implements Function1 {
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dl(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.h = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((hl) this.receiver).getClass();
                break;
            case 1:
                gp1 gp1Var = (gp1) obj;
                gp1Var.getClass();
                break;
            case 2:
                kd1 kd1Var = (kd1) obj;
                kd1Var.getClass();
                break;
            case 3:
                ((x41) this.receiver).s((Throwable) obj);
                break;
            case 4:
                id1 id1Var = (id1) obj;
                id1Var.getClass();
                break;
            case BinaryTag.DOUBLE /* 5 */:
                gp1 gp1Var2 = (gp1) obj;
                gp1Var2.getClass();
                break;
            case BinaryTag.LIST /* 6 */:
                gp1 gp1Var3 = (gp1) obj;
                gp1Var3.getClass();
                break;
            case BinaryTag.MAP /* 7 */:
                ((JavaCallback) this.receiver).e(obj);
                break;
            default:
                ((h02) this.receiver).resolve(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
