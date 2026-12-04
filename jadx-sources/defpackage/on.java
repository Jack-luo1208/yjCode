package defpackage;

import android.graphics.Typeface;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class on extends aq1 {
    public final Typeface u;
    public final os v;
    public boolean w;

    public on(os osVar, Typeface typeface) {
        this.u = typeface;
        this.v = osVar;
    }

    @Override // defpackage.aq1
    public final void U(int i) {
        if (this.w) {
            return;
        }
        this.v.a(this.u);
    }

    @Override // defpackage.aq1
    public final void V(Typeface typeface, boolean z) {
        if (this.w) {
            return;
        }
        this.v.a(typeface);
    }
}
