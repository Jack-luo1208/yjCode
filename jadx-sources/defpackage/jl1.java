package defpackage;

/* loaded from: classes.dex */
public final class jl1 implements jr0 {
    public final /* synthetic */ int h;
    public final nl1 i;
    public final g22 j;
    public final s50 k;

    public /* synthetic */ jl1(nl1 nl1Var, g22 g22Var, s50 s50Var, int i) {
        this.h = i;
        this.i = nl1Var;
        this.j = g22Var;
        this.k = s50Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        s50 s50Var = this.k;
        g22 g22Var = this.j;
        nl1 nl1Var = this.i;
        switch (i) {
            case 0:
                sh1 sh1Var = ((w40) nl1Var.a.a).a;
                jl1 jl1Var = new jl1(nl1Var, g22Var, s50Var, 2);
                sh1Var.getClass();
                return new ph1(sh1Var, jl1Var);
            case 1:
                sh1 sh1Var2 = ((w40) nl1Var.a.a).a;
                jl1 jl1Var2 = new jl1(nl1Var, g22Var, s50Var, 3);
                sh1Var2.getClass();
                return new ph1(sh1Var2, jl1Var2);
            case 2:
                ib ibVar = nl1Var.a;
                h32 a = nl1Var.a((k00) ibVar.c);
                a.getClass();
                e6 e6Var = ((w40) ibVar.a).e;
                ed1 returnType = s50Var.getReturnType();
                returnType.getClass();
                return (bv) e6Var.p(a, g22Var, returnType);
            default:
                ib ibVar2 = nl1Var.a;
                h32 a2 = nl1Var.a((k00) ibVar2.c);
                a2.getClass();
                e6 e6Var2 = ((w40) ibVar2.a).e;
                ed1 returnType2 = s50Var.getReturnType();
                returnType2.getClass();
                return (bv) e6Var2.c(a2, g22Var, returnType2);
        }
    }
}
