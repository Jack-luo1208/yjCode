package defpackage;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k62 extends ez2 implements Function2 {
    public int h;
    public final /* synthetic */ o62 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Intent l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k62(o62 o62Var, int i, int i2, Intent intent, pw pwVar) {
        super(2, pwVar);
        this.i = o62Var;
        this.j = i;
        this.k = i2;
        this.l = intent;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new k62(this.i, this.j, this.k, this.l, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k62) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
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
        o62Var.g.onActivityResult(this.j, this.k, this.l);
        return Unit.INSTANCE;
    }
}
