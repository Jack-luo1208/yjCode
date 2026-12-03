package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class g21 extends rs0 implements Function2 {
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g21(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                obj.getClass();
                ov1 ov1Var = (ov1) this.receiver;
                ov1Var.e.a(obj, ov1Var.d, obj2);
                return Unit.INSTANCE;
            case 1:
                ed1 ed1Var = (ed1) obj;
                ed1 ed1Var2 = (ed1) obj2;
                ed1Var.getClass();
                ed1Var2.getClass();
                ((e73) this.receiver).getClass();
                es1.b.getClass();
                fs1 fs1Var = ds1.b;
                return Boolean.valueOf(fs1Var.b(ed1Var, ed1Var2) && !fs1Var.b(ed1Var2, ed1Var));
            default:
                ed1 ed1Var3 = (ed1) obj;
                ed1 ed1Var4 = (ed1) obj2;
                ed1Var3.getClass();
                ed1Var4.getClass();
                return Boolean.valueOf(((fs1) this.receiver).a(ed1Var3, ed1Var4));
        }
    }
}
