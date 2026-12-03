package defpackage;

import expo.modules.securestore.SecureStoreOptions;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ip2 extends ez2 implements xr0 {
    public final /* synthetic */ int h;
    public int i;
    public /* synthetic */ Object[] j;
    public final /* synthetic */ lp2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip2(pw pwVar, lp2 lp2Var, int i) {
        super(3, pwVar);
        this.h = i;
        this.k = lp2Var;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i = this.h;
        lp2 lp2Var = this.k;
        Object[] objArr = (Object[]) obj2;
        pw pwVar = (pw) obj3;
        switch (i) {
            case 0:
                ip2 ip2Var = new ip2(pwVar, lp2Var, 0);
                ip2Var.j = objArr;
                return ip2Var.invokeSuspend(Unit.INSTANCE);
            default:
                ip2 ip2Var2 = new ip2(pwVar, lp2Var, 1);
                ip2Var2.j = objArr;
                return ip2Var2.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        fy fyVar = fy.h;
        switch (i) {
            case 0:
                Object[] objArr = this.j;
                int i2 = this.i;
                if (i2 == 0) {
                    f73.f0(obj);
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[2];
                    String str = (String) obj3;
                    String str2 = (String) obj2;
                    if (str == null) {
                        throw new hi0(27);
                    }
                    this.j = null;
                    this.i = 1;
                    if (this.k.o(str, str2, secureStoreOptions, false, this) == fyVar) {
                        return fyVar;
                    }
                } else {
                    if (i2 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            default:
                Object[] objArr2 = this.j;
                int i3 = this.i;
                if (i3 != 0) {
                    if (i3 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                Object obj4 = objArr2[0];
                SecureStoreOptions secureStoreOptions2 = (SecureStoreOptions) objArr2[1];
                this.j = null;
                this.i = 1;
                Object d = lp2.d(this.k, (String) obj4, secureStoreOptions2, this);
                return d == fyVar ? fyVar : d;
        }
    }
}
