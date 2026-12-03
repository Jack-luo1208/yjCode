package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y20 extends md1 implements jr0 {
    public final /* synthetic */ z20 i;
    public final /* synthetic */ ViewGroup j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ qf2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(z20 z20Var, ViewGroup viewGroup, Object obj, qf2 qf2Var) {
        super(0);
        this.i = z20Var;
        this.j = viewGroup;
        this.k = obj;
        this.l = qf2Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        if (up0.L(2)) {
            Log.v("FragmentManager", "Attempting to create TransitionSeekController");
        }
        z20 z20Var = this.i;
        nq0 nq0Var = z20Var.f;
        ViewGroup viewGroup = this.j;
        Object obj = this.k;
        Object h = nq0Var.h(viewGroup, obj);
        z20Var.k = h;
        if (h == null) {
            if (up0.L(2)) {
                Log.v("FragmentManager", "TransitionSeekController was not created.");
            }
            z20Var.l = true;
        } else {
            this.l.h = new x20(z20Var, obj, viewGroup);
            if (up0.L(2)) {
                Log.v("FragmentManager", "Started executing operations from " + z20Var.d + " to " + z20Var.e);
            }
        }
        return Unit.INSTANCE;
    }
}
