package defpackage;

import expo.modules.fetch.NativeResponse;
import expo.modules.securestore.SecureStoreOptions;
import java.io.File;
import java.io.Serializable;
import java.net.URI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zc extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public int i;
    public Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc(qn1 qn1Var, Object obj, Serializable serializable, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.j = qn1Var;
        this.k = obj;
        this.l = serializable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(xi2 xi2Var, NativeResponse nativeResponse, pw pwVar) {
        super(2, pwVar);
        this.h = 1;
        this.k = xi2Var;
        this.l = nativeResponse;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        switch (i) {
            case 0:
                return new zc((bd) this.j, (URI) obj3, (File) obj2, pwVar, 0);
            case 1:
                return new zc((xi2) obj3, (NativeResponse) obj2, pwVar);
            default:
                return new zc((lp2) this.j, (String) obj3, (SecureStoreOptions) obj2, pwVar, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((zc) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
