package defpackage;

import android.os.Handler;
import androidx.lifecycle.a;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mz1 implements nf1 {
    public static final mz1 p = new mz1();
    public int h;
    public int i;
    public Handler l;
    public boolean j = true;
    public boolean k = true;
    public final a m = new a(this);
    public final ek1 n = new ek1(6, this);
    public final oc0 o = new oc0(29, this);

    public final void c() {
        int i = this.i + 1;
        this.i = i;
        if (i == 1) {
            if (this.j) {
                this.m.d(hf1.ON_RESUME);
                this.j = false;
            } else {
                Handler handler = this.l;
                handler.getClass();
                handler.removeCallbacks(this.n);
            }
        }
    }

    @Override // defpackage.nf1
    public final a h() {
        return this.m;
    }
}
