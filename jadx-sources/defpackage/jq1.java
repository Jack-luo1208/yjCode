package defpackage;

import expo.modules.fetch.NativeResponse;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jq1 extends rw {
    public uk h;
    public /* synthetic */ Object i;
    public final /* synthetic */ NativeResponse j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq1(NativeResponse nativeResponse, rw rwVar) {
        super(rwVar);
        this.j = nativeResponse;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return NativeResponse.r(this.j, null, this);
    }
}
