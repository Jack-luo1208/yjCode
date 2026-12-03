package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.securestore.SecureStoreOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hp2 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ lp2 i;

    public /* synthetic */ hp2(lp2 lp2Var, int i) {
        this.h = i;
        this.i = lp2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ie ieVar;
        int i = this.h;
        lp2 lp2Var = this.i;
        boolean z = false;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[1];
                String str = (String) obj2;
                try {
                    lp2Var.f(str, secureStoreOptions);
                    return Unit.INSTANCE;
                } catch (CodedException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new bs(e2.getMessage(), str, secureStoreOptions.getKeychainService(), e2, 4);
                }
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                Object obj4 = objArr2[1];
                SecureStoreOptions secureStoreOptions2 = (SecureStoreOptions) objArr2[2];
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                if (str2 == null) {
                    throw new hi0(27);
                }
                wa2.Z(new mj0(this.i, str2, str3, secureStoreOptions2, null));
                return Unit.INSTANCE;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj5 = objArr3[0];
                return (String) wa2.Z(new zc(this.i, (String) obj5, (SecureStoreOptions) objArr3[1], null, 2));
            default:
                ((Object[]) obj).getClass();
                try {
                    ieVar = lp2Var.f;
                } catch (ee unused) {
                }
                if (ieVar == null) {
                    a21.Z("authenticationHelper");
                    throw null;
                }
                ieVar.a();
                z = true;
                return Boolean.valueOf(z);
        }
    }
}
