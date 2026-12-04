package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ad extends rw {
    public String h;
    public /* synthetic */ Object i;
    public final /* synthetic */ bd j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(bd bdVar, rw rwVar) {
        super(rwVar);
        this.j = bdVar;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return bd.e(this.j, null, this);
    }
}
