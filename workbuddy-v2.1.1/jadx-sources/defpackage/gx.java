package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gx extends rw {
    public fr0 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ fr0 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(fr0 fr0Var, rw rwVar) {
        super(rwVar);
        this.j = fr0Var;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return fr0.A(this.j, null, this);
    }
}
