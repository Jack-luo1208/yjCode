package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d extends rw {
    public byte[] h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ls1 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ls1 ls1Var, rw rwVar) {
        super(rwVar);
        this.j = ls1Var;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.j.x(null, null, null, null, null, this);
    }
}
