package defpackage;

import android.net.Uri;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.kotlin.records.Field;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fx1 implements pv1 {
    public static final mv1 a;

    static {
        fx1 fx1Var = new fx1();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(PickFileOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("initialUri", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(Uri.class, true, null), 0, fx1Var), new ov1("mimeTypes", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b(List.class, true, vs.P(wv1.i)), 1, fx1Var), new ov1("multipleFiles", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.l, 2, fx1Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((PickFileOptions) obj).initialUri = (Uri) obj2;
        } else if (i == 1) {
            ((PickFileOptions) obj).mimeTypes = (List) obj2;
        } else if (i != 2) {
            ya.q(String.valueOf(i));
        } else {
            ((PickFileOptions) obj).multipleFiles = (Boolean) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((PickFileOptions) obj).getInitialUri();
        }
        if (i == 1) {
            obj.getClass();
            return ((PickFileOptions) obj).getMimeTypes();
        }
        if (i == 2) {
            obj.getClass();
            return ((PickFileOptions) obj).getMultipleFiles();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
