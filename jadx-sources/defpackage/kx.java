package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kx extends ez2 implements Function2 {
    public int h;
    public final /* synthetic */ nx i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx(nx nxVar, long j, pw pwVar) {
        super(2, pwVar);
        this.i = nxVar;
        this.j = j;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new kx(this.i, this.j, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((kx) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        if (i == 0) {
            f73.f0(obj);
            l20 l20Var = k80.a;
            nu0 nu0Var = zi1.a;
            jx jxVar = new jx(this.i, this.j, null, 0);
            this.h = 1;
            Object i0 = wa2.i0(nu0Var, jxVar, this);
            fy fyVar = fy.h;
            if (i0 == fyVar) {
                return fyVar;
            }
        } else {
            if (i != 1) {
                w82.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f73.f0(obj);
        }
        return Unit.INSTANCE;
    }
}
