package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ku0 extends kg3 {
    @Override // defpackage.x30
    public final void a(x30 x30Var) {
        z30 z30Var = this.h;
        if (z30Var.c && !z30Var.j) {
            z30Var.d((int) ((((z30) z30Var.l.get(0)).g * ((ju0) this.b).p0) + 0.5f));
        }
    }

    @Override // defpackage.kg3
    public final void d() {
        tv tvVar = this.b;
        ju0 ju0Var = (ju0) tvVar;
        int i = ju0Var.q0;
        int i2 = ju0Var.r0;
        int i3 = ju0Var.t0;
        z30 z30Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                z30Var.l.add(tvVar.S.d.h);
                this.b.S.d.h.k.add(z30Var);
                z30Var.f = i;
            } else if (i2 != -1) {
                z30Var.l.add(tvVar.S.d.i);
                this.b.S.d.i.k.add(z30Var);
                z30Var.f = -i2;
            } else {
                z30Var.b = true;
                z30Var.l.add(tvVar.S.d.i);
                this.b.S.d.i.k.add(z30Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            z30Var.l.add(tvVar.S.e.h);
            this.b.S.e.h.k.add(z30Var);
            z30Var.f = i;
        } else if (i2 != -1) {
            z30Var.l.add(tvVar.S.e.i);
            this.b.S.e.i.k.add(z30Var);
            z30Var.f = -i2;
        } else {
            z30Var.b = true;
            z30Var.l.add(tvVar.S.e.i);
            this.b.S.e.i.k.add(z30Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.kg3
    public final void e() {
        tv tvVar = this.b;
        int i = ((ju0) tvVar).t0;
        z30 z30Var = this.h;
        if (i == 1) {
            tvVar.X = z30Var.g;
        } else {
            tvVar.Y = z30Var.g;
        }
    }

    @Override // defpackage.kg3
    public final void f() {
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
