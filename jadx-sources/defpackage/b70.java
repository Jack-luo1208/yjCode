package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class b70 extends z30 {
    public int m;

    public b70(kg3 kg3Var) {
        super(kg3Var);
        if (kg3Var instanceof mv0) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.z30
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            x30 x30Var = (x30) it.next();
            x30Var.a(x30Var);
        }
    }
}
