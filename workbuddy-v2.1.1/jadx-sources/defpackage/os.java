package defpackage;

import android.graphics.Typeface;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class os {
    public final /* synthetic */ int a;
    public final /* synthetic */ ps b;

    public /* synthetic */ os(ps psVar, int i) {
        this.a = i;
        this.b = psVar;
    }

    public final void a(Typeface typeface) {
        int i = this.a;
        ps psVar = this.b;
        switch (i) {
            case 0:
                if (psVar.t(typeface)) {
                    psVar.l(false);
                    break;
                }
                break;
            default:
                if (psVar.z(typeface)) {
                    psVar.l(false);
                    break;
                }
                break;
        }
    }
}
