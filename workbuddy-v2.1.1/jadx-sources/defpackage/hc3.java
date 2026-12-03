package defpackage;

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hc3 extends pj1 {
    public final /* synthetic */ int l;

    public hc3(int i, Class cls, int i2, int i3, int i4) {
        this.l = i4;
        this.h = i;
        this.k = cls;
        this.j = i2;
        this.i = i3;
    }

    @Override // defpackage.pj1
    public final Object f(View view) {
        switch (this.l) {
            case 0:
                return Boolean.valueOf(oc3.c(view));
            case 1:
                return oc3.a(view);
            case 2:
                return qc3.b(view);
            default:
                return Boolean.valueOf(oc3.b(view));
        }
    }

    @Override // defpackage.pj1
    public final void g(View view, Object obj) {
        switch (this.l) {
            case 0:
                oc3.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                oc3.e(view, (CharSequence) obj);
                break;
            case 2:
                qc3.c(view, (CharSequence) obj);
                break;
            default:
                oc3.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.pj1
    public final boolean k(Object obj, Object obj2) {
        boolean equals;
        switch (this.l) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !equals;
    }
}
