package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j62 extends rw {
    public String h;
    public /* synthetic */ Object i;
    public final /* synthetic */ o62 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j62(o62 o62Var, rw rwVar) {
        super(rwVar);
        this.j = o62Var;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return o62.b(this.j, null, false, this);
    }
}
