package defpackage;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tl implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ xr0 j;

    public /* synthetic */ tl(xr0 xr0Var, int i, int i2) {
        this.h = i2;
        this.j = xr0Var;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.h;
        int i2 = this.i;
        xr0 xr0Var = this.j;
        switch (i) {
            case 0:
                View view = (View) obj;
                view.getClass();
                ((zs0) xr0Var).f(view, Integer.valueOf(i2), obj2);
                break;
            default:
                View view2 = (View) obj;
                view2.getClass();
                ((zs0) xr0Var).f(view2, Integer.valueOf(i2), obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
