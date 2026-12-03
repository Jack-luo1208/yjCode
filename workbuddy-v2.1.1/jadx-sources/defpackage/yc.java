package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yc extends rw {
    public /* synthetic */ Object h;
    public final /* synthetic */ bd i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(bd bdVar, rw rwVar) {
        super(rwVar);
        this.i = bdVar;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return bd.d(this.i, null, null, null, this);
    }
}
