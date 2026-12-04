package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fd extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ ed i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(ed edVar, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.i = edVar;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        ed edVar = this.i;
        switch (i) {
            case 0:
                return new fd(edVar, pwVar, 0);
            default:
                return new fd(edVar, pwVar, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((fd) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        ed edVar = this.i;
        switch (i) {
            case 0:
                f73.f0(obj);
                edVar.invoke();
                break;
            default:
                f73.f0(obj);
                edVar.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
