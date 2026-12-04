package defpackage;

import expo.modules.font.RenderToImageOptions;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oh2 implements pv1 {
    public static final mv1 a;

    static {
        oh2 oh2Var = new oh2();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(RenderToImageOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("fontFamily", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.i, 0, oh2Var), new ov1("size", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.e, 1, oh2Var), new ov1("lineHeight", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.f, 2, oh2Var), new ov1("color", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a, 3, oh2Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((RenderToImageOptions) obj).fontFamily = (String) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((RenderToImageOptions) obj).size = ((Float) obj2).floatValue();
        } else if (i == 2) {
            ((RenderToImageOptions) obj).lineHeight = (Float) obj2;
        } else {
            if (i != 3) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((RenderToImageOptions) obj).color = ((Integer) obj2).intValue();
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((RenderToImageOptions) obj).getFontFamily();
        }
        if (i == 1) {
            obj.getClass();
            return Float.valueOf(((RenderToImageOptions) obj).getSize());
        }
        if (i == 2) {
            obj.getClass();
            return ((RenderToImageOptions) obj).getLineHeight();
        }
        if (i == 3) {
            obj.getClass();
            return Integer.valueOf(((RenderToImageOptions) obj).getColor());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
