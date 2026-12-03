package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jw extends o0 implements he2 {
    public final /* synthetic */ int i = 1;
    public final gp1 j;
    public final Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw(mm mmVar, ed1 ed1Var, gp1 gp1Var) {
        super(ed1Var);
        ed1Var.getClass();
        this.k = mmVar;
        this.j = gp1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw(rn1 rn1Var, ed1 ed1Var, gp1 gp1Var) {
        super(ed1Var);
        ed1Var.getClass();
        this.k = rn1Var;
        this.j = gp1Var;
    }

    public final gp1 G0() {
        switch (this.i) {
        }
        return this.j;
    }

    public final String toString() {
        int i = this.i;
        Object obj = this.k;
        switch (i) {
            case 0:
                return getType() + ": Ctx { " + ((rn1) obj) + " }";
            default:
                return "Cxt { " + ((mm) obj) + " }";
        }
    }
}
