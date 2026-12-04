package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l62 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ o62 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l62(o62 o62Var, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.j = o62Var;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        o62 o62Var = this.j;
        switch (i) {
            case 0:
                return new l62(o62Var, pwVar, 0);
            case 1:
                return new l62(o62Var, pwVar, 1);
            case 2:
                return new l62(o62Var, pwVar, 2);
            default:
                return new l62(o62Var, pwVar, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((l62) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x014c, code lost:
    
        if (defpackage.o62.b(r4, r10, false, r9) == r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x013c, code lost:
    
        if (defpackage.o62.a(r4, r9) == r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00e9, code lost:
    
        if (kotlin.Unit.INSTANCE == r3) goto L70;
     */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l62.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
