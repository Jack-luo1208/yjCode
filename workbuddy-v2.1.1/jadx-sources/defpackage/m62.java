package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m62 extends ez2 implements Function2 {
    public final /* synthetic */ int h = 1;
    public int i;
    public o62 j;
    public int k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(o62 o62Var, int i, String[] strArr, int[] iArr, pw pwVar) {
        super(2, pwVar);
        this.j = o62Var;
        this.k = i;
        this.l = strArr;
        this.m = iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(o62 o62Var, pw pwVar) {
        super(2, pwVar);
        this.m = o62Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(o62 o62Var, String[] strArr, int i, ax1 ax1Var, pw pwVar) {
        super(2, pwVar);
        this.j = o62Var;
        this.l = strArr;
        this.k = i;
        this.m = ax1Var;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.m;
        switch (i) {
            case 0:
                return new m62((o62) obj2, pwVar);
            case 1:
                return new m62(this.j, this.k, (String[]) this.l, (int[]) obj2, pwVar);
            default:
                return new m62(this.j, (String[]) this.l, this.k, (ax1) obj2, pwVar);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((m62) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce A[Catch: all -> 0x007e, LOOP:0: B:34:0x00c8->B:36:0x00ce, LOOP_END, TryCatch #1 {all -> 0x007e, blocks: (B:32:0x007a, B:33:0x00c2, B:34:0x00c8, B:36:0x00ce, B:38:0x00d8), top: B:31:0x007a }] */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m62.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
