package defpackage;

import android.content.res.Configuration;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class he extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ he(Object obj, Object obj2, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.j = obj;
        this.k = obj2;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (i) {
            case 0:
                return new he((rz) obj3, (Cipher) obj2, pwVar, 0);
            case 1:
                return new he((fj0) obj3, (ri0) obj2, pwVar, 1);
            case 2:
                return new he((Function2) obj3, (xn1) obj2, pwVar, 2);
            case 3:
                return new he((o62) obj3, (String) obj2, pwVar, 3);
            default:
                return new he((o62) obj3, (Configuration) obj2, pwVar, 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((he) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
