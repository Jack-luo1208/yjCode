package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class bw2 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ sv2 i;
    public final /* synthetic */ tv2[] j;
    public final /* synthetic */ bs2 k;
    public final /* synthetic */ List l;
    public final /* synthetic */ of2 m;
    public final /* synthetic */ nf2 n;

    public /* synthetic */ bw2(int i, sv2 sv2Var, tv2[] tv2VarArr, bs2 bs2Var, List list, of2 of2Var, nf2 nf2Var) {
        this.h = i;
        this.i = sv2Var;
        this.j = tv2VarArr;
        this.k = bs2Var;
        this.l = list;
        this.m = of2Var;
        this.n = nf2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        mv2 mv2Var = (mv2) obj;
        mv2Var.getClass();
        rv2 rv2Var = this.i.b;
        bs2.f(this.j, this.k, this.l, this.m, this.n, this.h, new rv2(rv2Var.a, rv2Var.b, rv2Var.c, rv2Var.d, rv2Var.e, rv2Var.f, rv2Var.g, mv2Var, rv2Var.i, rv2Var.j, rv2Var.k, rv2Var.l, rv2Var.m, rv2Var.n));
        return Unit.INSTANCE;
    }
}
