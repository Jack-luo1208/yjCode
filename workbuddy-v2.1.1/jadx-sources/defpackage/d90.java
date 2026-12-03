package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.webview.DomWebViewSource;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d90 implements pv1 {
    public static final mv1 a;

    static {
        d90 d90Var = new d90();
        int i = 22;
        ad0 ad0Var = ad0.h;
        a = new mv1(DomWebViewSource.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("uri", new jp0[]{new jp0(Field.class, i, ad0Var)}, wv1.j, 0, d90Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i != 0) {
            ya.q(String.valueOf(i));
        } else {
            ((DomWebViewSource) obj).uri = (String) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((DomWebViewSource) obj).getUri();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
