package defpackage;

import javax.crypto.spec.GCMParameterSpec;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c extends rw {
    public String h;
    public GCMParameterSpec i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ls1 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ls1 ls1Var, rw rwVar) {
        super(rwVar);
        this.k = ls1Var;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.u(null, null, null, null, this);
    }
}
