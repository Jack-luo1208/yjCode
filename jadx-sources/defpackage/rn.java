package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class rn implements xr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ rn(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public /* synthetic */ rn(fp1 fp1Var, ep1 ep1Var) {
        this.h = 1;
        this.i = fp1Var;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i = this.h;
        Object obj4 = this.i;
        switch (i) {
            case 0:
                ((q) obj4).invoke((Throwable) obj);
                break;
            case 1:
                fp1 fp1Var = (fp1) obj4;
                fp1.j.set(fp1Var, null);
                fp1Var.f(null);
                break;
            default:
                ((vp2) obj4).b();
                break;
        }
        return Unit.INSTANCE;
    }
}
