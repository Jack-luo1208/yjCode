package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v70 extends md1 implements Function1 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v70(int i, Object obj) {
        super(1);
        this.i = i;
        this.j = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.i) {
            case 0:
                ((IOException) obj).getClass();
                synchronized (((a80) ((gr0) this.j).k)) {
                    ((gr0) this.j).i();
                }
                return Unit.INSTANCE;
            default:
                ((IOException) obj).getClass();
                a80 a80Var = (a80) this.j;
                byte[] bArr = ka3.a;
                a80Var.p = true;
                return Unit.INSTANCE;
        }
    }
}
