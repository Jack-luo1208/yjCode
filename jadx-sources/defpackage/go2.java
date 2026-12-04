package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.webview.ScrollToParam;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class go2 implements pv1 {
    public static final mv1 a;

    static {
        go2 go2Var = new go2();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.g;
        int i2 = 24;
        a = new mv1(ScrollToParam.class, jp0VarArr, new ov1[]{new ov1("x", jp0VarArr2, rv1Var, 0, go2Var), new ov1("y", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 1, go2Var), new ov1("animated", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 2, go2Var)}, new h10[]{new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ScrollToParam) obj).x = ((Double) obj2).doubleValue();
        } else if (i == 1) {
            obj2.getClass();
            ((ScrollToParam) obj).y = ((Double) obj2).doubleValue();
        } else {
            if (i != 2) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((ScrollToParam) obj).animated = ((Boolean) obj2).booleanValue();
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Double.valueOf(((ScrollToParam) obj).getX());
        }
        if (i == 1) {
            obj.getClass();
            return Double.valueOf(((ScrollToParam) obj).getY());
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((ScrollToParam) obj).getAnimated());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
