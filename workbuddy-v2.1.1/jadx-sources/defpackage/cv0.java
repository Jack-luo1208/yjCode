package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cv0 extends kg3 {
    @Override // defpackage.x30
    public final void a(x30 x30Var) {
        hf hfVar = (hf) this.b;
        int i = hfVar.r0;
        z30 z30Var = this.h;
        Iterator it = z30Var.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((z30) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            z30Var.d(i3 + hfVar.t0);
        } else {
            z30Var.d(i2 + hfVar.t0);
        }
    }

    @Override // defpackage.kg3
    public final void d() {
        tv tvVar = this.b;
        if (tvVar instanceof hf) {
            z30 z30Var = this.h;
            z30Var.b = true;
            ArrayList arrayList = z30Var.l;
            hf hfVar = (hf) tvVar;
            int i = hfVar.r0;
            boolean z = hfVar.s0;
            int i2 = 0;
            if (i == 0) {
                z30Var.e = 4;
                while (i2 < hfVar.q0) {
                    tv tvVar2 = hfVar.p0[i2];
                    if (z || tvVar2.f0 != 8) {
                        z30 z30Var2 = tvVar2.d.h;
                        z30Var2.k.add(z30Var);
                        arrayList.add(z30Var2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                z30Var.e = 5;
                while (i2 < hfVar.q0) {
                    tv tvVar3 = hfVar.p0[i2];
                    if (z || tvVar3.f0 != 8) {
                        z30 z30Var3 = tvVar3.d.i;
                        z30Var3.k.add(z30Var);
                        arrayList.add(z30Var3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                z30Var.e = 6;
                while (i2 < hfVar.q0) {
                    tv tvVar4 = hfVar.p0[i2];
                    if (z || tvVar4.f0 != 8) {
                        z30 z30Var4 = tvVar4.e.h;
                        z30Var4.k.add(z30Var);
                        arrayList.add(z30Var4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            z30Var.e = 7;
            while (i2 < hfVar.q0) {
                tv tvVar5 = hfVar.p0[i2];
                if (z || tvVar5.f0 != 8) {
                    z30 z30Var5 = tvVar5.e.i;
                    z30Var5.k.add(z30Var);
                    arrayList.add(z30Var5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.kg3
    public final void e() {
        tv tvVar = this.b;
        if (tvVar instanceof hf) {
            int i = ((hf) tvVar).r0;
            z30 z30Var = this.h;
            if (i == 0 || i == 1) {
                tvVar.X = z30Var.g;
            } else {
                tvVar.Y = z30Var.g;
            }
        }
    }

    @Override // defpackage.kg3
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.kg3
    public final boolean k() {
        return false;
    }

    public final void m(z30 z30Var) {
        z30 z30Var2 = this.h;
        z30Var2.k.add(z30Var);
        z30Var.l.add(z30Var2);
    }
}
