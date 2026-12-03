package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xc extends ez2 implements xr0 {
    public final /* synthetic */ int h;
    public int i;
    public /* synthetic */ Object[] j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc(int i, pw pwVar, Object obj) {
        super(3, pwVar);
        this.h = i;
        this.k = obj;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i = this.h;
        Object obj4 = this.k;
        Object[] objArr = (Object[]) obj2;
        pw pwVar = (pw) obj3;
        switch (i) {
            case 0:
                xc xcVar = new xc(0, pwVar, (bd) obj4);
                xcVar.j = objArr;
                return xcVar.invokeSuspend(Unit.INSTANCE);
            case 1:
                xc xcVar2 = new xc(1, pwVar, (zr) obj4);
                xcVar2.j = objArr;
                return xcVar2.invokeSuspend(Unit.INSTANCE);
            default:
                xc xcVar3 = new xc(2, pwVar, (qf2) obj4);
                xcVar3.j = objArr;
                return xcVar3.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec A[ORIG_RETURN] */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
