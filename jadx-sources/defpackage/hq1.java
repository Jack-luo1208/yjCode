package defpackage;

import expo.modules.fetch.NativeRequestCredentials;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeRequestRedirect;
import expo.modules.kotlin.records.Field;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hq1 implements pv1 {
    public static final mv1 a;

    static {
        hq1 hq1Var = new hq1();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        ov1 ov1Var = new ov1("credentials", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(NativeRequestCredentials.class, false, null), 0, hq1Var);
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        a = new mv1(NativeRequestInit.class, jp0VarArr, new ov1[]{ov1Var, new ov1("headers", jp0VarArr2, wv1.b(List.class, false, vs.P(wv1.b(Pair.class, false, vs.P(rv1Var, rv1Var)))), 1, hq1Var), new ov1("method", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 2, hq1Var), new ov1("redirect", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(NativeRequestRedirect.class, false, null), 3, hq1Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((NativeRequestInit) obj).credentials = (NativeRequestCredentials) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((NativeRequestInit) obj).headers = (List) obj2;
        } else if (i == 2) {
            obj2.getClass();
            ((NativeRequestInit) obj).method = (String) obj2;
        } else {
            if (i != 3) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((NativeRequestInit) obj).redirect = (NativeRequestRedirect) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((NativeRequestInit) obj).getCredentials();
        }
        if (i == 1) {
            obj.getClass();
            return ((NativeRequestInit) obj).getHeaders();
        }
        if (i == 2) {
            obj.getClass();
            return ((NativeRequestInit) obj).getMethod();
        }
        if (i == 3) {
            obj.getClass();
            return ((NativeRequestInit) obj).getRedirect();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
