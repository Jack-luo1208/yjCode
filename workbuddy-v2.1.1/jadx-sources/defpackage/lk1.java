package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lk1 extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ ok1 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk1(ok1 ok1Var, int i, int i2) {
        super(i);
        this.F = ok1Var;
        this.E = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void B0(gf2 gf2Var, int[] iArr) {
        ok1 ok1Var = this.F;
        RecyclerView recyclerView = ok1Var.l0;
        if (this.E == 0) {
            iArr[0] = recyclerView.getWidth();
            iArr[1] = ok1Var.l0.getWidth();
        } else {
            iArr[0] = recyclerView.getHeight();
            iArr[1] = ok1Var.l0.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final void y0(RecyclerView recyclerView, int i) {
        ho hoVar = new ho(recyclerView.getContext());
        hoVar.a = i;
        z0(hoVar);
    }
}
