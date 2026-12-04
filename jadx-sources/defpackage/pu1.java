package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.webview.OnMessageEvent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pu1 implements pv1 {
    public static final mv1 a;

    static {
        pu1 pu1Var = new pu1();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        a = new mv1(OnMessageEvent.class, jp0VarArr, new ov1[]{new ov1("title", jp0VarArr2, rv1Var, 0, pu1Var), new ov1("url", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 1, pu1Var), new ov1("data", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 2, pu1Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((OnMessageEvent) obj).title = (String) obj2;
        } else if (i == 1) {
            obj2.getClass();
            ((OnMessageEvent) obj).url = (String) obj2;
        } else {
            if (i != 2) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((OnMessageEvent) obj).data = (String) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((OnMessageEvent) obj).getTitle();
        }
        if (i == 1) {
            obj.getClass();
            return ((OnMessageEvent) obj).getUrl();
        }
        if (i == 2) {
            obj.getClass();
            return ((OnMessageEvent) obj).getData();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
