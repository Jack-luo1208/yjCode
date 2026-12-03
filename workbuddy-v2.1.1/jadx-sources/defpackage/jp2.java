package defpackage;

import expo.modules.securestore.SecureStoreOptions;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jp2 extends rw {
    public String h;
    public SecureStoreOptions i;
    public /* synthetic */ Object j;
    public final /* synthetic */ lp2 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp2(lp2 lp2Var, rw rwVar) {
        super(rwVar);
        this.k = lp2Var;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.l(null, null, null, this);
    }
}
