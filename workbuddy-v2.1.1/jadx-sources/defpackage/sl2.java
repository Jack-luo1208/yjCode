package defpackage;

import expo.modules.kotlin.traits.SavableTrait$Companion$SavableBitmapOptions;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sl2 implements pv1 {
    public static final mv1 a;

    static {
        sl2 sl2Var = new sl2();
        Class<av1> cls = av1.class;
        int i = 24;
        a = new mv1(SavableTrait$Companion$SavableBitmapOptions.class, new jp0[]{new jp0(cls, 22, ad0.h)}, new ov1[]{new ov1("compression", ij.d, wv1.a, 0, sl2Var)}, new h10[]{new h10(i), new h10(i), new h10(i), new h10(i), new h10(i)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i != 0) {
            ya.q(String.valueOf(i));
            return;
        }
        obj2.getClass();
        ((SavableTrait$Companion$SavableBitmapOptions) obj).compression = ((Integer) obj2).intValue();
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Integer.valueOf(((SavableTrait$Companion$SavableBitmapOptions) obj).getCompression());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
