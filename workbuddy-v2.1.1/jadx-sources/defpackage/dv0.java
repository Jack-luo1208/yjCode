package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class dv0 extends tv {
    public tv[] p0 = new tv[4];
    public int q0 = 0;

    public final void M(int i, jg3 jg3Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.q0; i2++) {
            tv tvVar = this.p0[i2];
            ArrayList arrayList2 = jg3Var.a;
            if (!arrayList2.contains(tvVar)) {
                arrayList2.add(tvVar);
            }
        }
        for (int i3 = 0; i3 < this.q0; i3++) {
            m83.q(this.p0[i3], i, arrayList, jg3Var);
        }
    }

    public void N() {
    }
}
