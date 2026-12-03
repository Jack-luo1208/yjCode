package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.securestore.SecureStoreOptions;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mp2 implements pv1 {
    public static final mv1 a;

    static {
        mp2 mp2Var = new mp2();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        ov1 ov1Var = new ov1("authenticationPrompt", jp0VarArr2, rv1Var, 0, mp2Var);
        ov1 ov1Var2 = new ov1("keychainService", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 1, mp2Var);
        jp0[] jp0VarArr3 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var2 = wv1.k;
        a = new mv1(SecureStoreOptions.class, jp0VarArr, new ov1[]{ov1Var, ov1Var2, new ov1("requireAuthentication", jp0VarArr3, rv1Var2, 2, mp2Var), new ov1("requireConfirmation", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 3, mp2Var)}, ij.e);
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SecureStoreOptions) obj).setAuthenticationPrompt((String) obj2);
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((SecureStoreOptions) obj).setKeychainService((String) obj2);
        } else if (i == 2) {
            obj2.getClass();
            ((SecureStoreOptions) obj).setRequireAuthentication(((Boolean) obj2).booleanValue());
        } else if (i != 3) {
            ya.q(String.valueOf(i));
        } else {
            obj2.getClass();
            ((SecureStoreOptions) obj).setRequireConfirmation(((Boolean) obj2).booleanValue());
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((SecureStoreOptions) obj).getAuthenticationPrompt();
        }
        if (i == 1) {
            obj.getClass();
            return ((SecureStoreOptions) obj).getKeychainService();
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((SecureStoreOptions) obj).getRequireAuthentication());
        }
        if (i == 3) {
            obj.getClass();
            return Boolean.valueOf(((SecureStoreOptions) obj).getRequireConfirmation());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
