package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ws1 extends gq {
    public final boolean n;
    public final ArrayList o;
    public final tq p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws1(sh1 sh1Var, qq qqVar, gp1 gp1Var, boolean z, int i) {
        super(sh1Var, qqVar, gp1Var, xt2.f);
        qqVar.getClass();
        this.n = z;
        z01 d0 = a21.d0(0, i);
        ArrayList arrayList = new ArrayList(ws.T(d0));
        Iterator it = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                this.o = arrayList;
                List r = tx2.r(this);
                int i2 = t40.a;
                vn1 d = r40.d(this);
                d.getClass();
                this.p = new tq(this, r, f73.W(d.h().e()), sh1Var);
                return;
            }
            int nextInt = y01Var.nextInt();
            arrayList.add(i73.L0(this, ib3.j, gp1.e("T" + nextInt), nextInt, sh1Var));
        }
    }

    @Override // defpackage.il1
    public final boolean O() {
        return false;
    }

    @Override // defpackage.dr
    public final boolean P() {
        return this.n;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.rn1
    public final Collection g() {
        return dd0.h;
    }

    @Override // defpackage.rn1, defpackage.dr
    public final List g0() {
        return this.o;
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        return js1.j;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = v40.e;
        u40Var.getClass();
        return u40Var;
    }

    @Override // defpackage.rn1
    public final /* bridge */ /* synthetic */ sl1 h0() {
        return rl1.b;
    }

    @Override // defpackage.gq, defpackage.il1
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.rn1
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.rn1
    public final nq m() {
        return nq.h;
    }

    @Override // defpackage.rn1
    public final sl1 n0(kd1 kd1Var) {
        return rl1.b;
    }

    @Override // defpackage.rn1
    public final bq o0() {
        return null;
    }

    @Override // defpackage.rn1
    public final va3 p0() {
        return null;
    }

    @Override // defpackage.rn1
    public final boolean q0() {
        return false;
    }

    @Override // defpackage.rn1
    public final boolean r0() {
        return false;
    }

    @Override // defpackage.cr
    public final k63 s() {
        return this.p;
    }

    @Override // defpackage.rn1
    public final boolean s0() {
        return false;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final pn1 t() {
        return pn1.i;
    }

    @Override // defpackage.rn1
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }
}
