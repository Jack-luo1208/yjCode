package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vc extends bj2 implements Function2, gs0 {
    public final int h;
    public final /* synthetic */ int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public /* synthetic */ Object n;
    public Object[] o;
    public n93 p;
    public final /* synthetic */ n93 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc(n93 n93Var, pw pwVar, int i) {
        super(pwVar);
        this.i = i;
        this.q = n93Var;
        this.h = 2;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.i;
        n93 n93Var = this.q;
        switch (i) {
            case 0:
                vc vcVar = new vc((wc) n93Var, pwVar, 0);
                vcVar.n = obj;
                return vcVar;
            default:
                vc vcVar2 = new vc((tk2) n93Var, pwVar, 1);
                vcVar2.n = obj;
                return vcVar2;
        }
    }

    @Override // defpackage.gs0
    public final int getArity() {
        return this.h;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        aq2 aq2Var = (aq2) obj;
        pw pwVar = (pw) obj2;
        switch (this.i) {
        }
        return ((vc) create(aq2Var, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0078 -> B:8:0x007a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0119 -> B:29:0x011b). Please report as a decompilation issue!!! */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.mf
    public final String toString() {
        return getCompletion() == null ? ah2.a.g(this) : super.toString();
    }
}
