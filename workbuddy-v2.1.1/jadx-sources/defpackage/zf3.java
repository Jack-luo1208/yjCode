package defpackage;

import expo.modules.filesystem.WatchOptions;
import expo.modules.kotlin.records.Field;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zf3 implements pv1 {
    public static final mv1 a;

    static {
        zf3 zf3Var = new zf3();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(WatchOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("debounce", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.c, 0, zf3Var), new ov1("events", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b(List.class, true, vs.P(wv1.i)), 1, zf3Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((WatchOptions) obj).debounce = ((Long) obj2).longValue();
        } else if (i != 1) {
            ya.q(String.valueOf(i));
        } else {
            ((WatchOptions) obj).events = (List) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Long.valueOf(((WatchOptions) obj).getDebounce());
        }
        if (i == 1) {
            obj.getClass();
            return ((WatchOptions) obj).getEvents();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
