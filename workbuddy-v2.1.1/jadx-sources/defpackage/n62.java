package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n62 extends ez2 implements Function2 {
    public int h;
    public final /* synthetic */ o62 i;
    public final /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n62(o62 o62Var, boolean z, pw pwVar) {
        super(2, pwVar);
        this.i = o62Var;
        this.j = z;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new n62(this.i, this.j, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((n62) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        o62 o62Var = this.i;
        if (i == 0) {
            f73.f0(obj);
            st stVar = o62Var.m;
            this.h = 1;
            Object h = stVar.h(this);
            fy fyVar = fy.h;
            if (h == fyVar) {
                return fyVar;
            }
        } else {
            if (i != 1) {
                w82.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f73.f0(obj);
        }
        o62Var.g.onWindowFocusChanged(this.j);
        return Unit.INSTANCE;
    }
}
