package defpackage;

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qy0 extends nf {
    public final b00 i;
    public long j = -1;

    public qy0(b00 b00Var) {
        this.i = b00Var;
    }

    @Override // defpackage.nf, defpackage.tw
    public final void i(String str, Object obj) {
        str.getClass();
        this.j = System.currentTimeMillis();
    }

    @Override // defpackage.nf, defpackage.tw
    public final void j(String str, Object obj, Animatable animatable) {
        str.getClass();
        long currentTimeMillis = System.currentTimeMillis() - this.j;
        b00 b00Var = this.i;
        b00Var.s = currentTimeMillis;
        b00Var.invalidateSelf();
    }
}
