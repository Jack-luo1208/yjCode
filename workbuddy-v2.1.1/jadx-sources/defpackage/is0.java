package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class is0 extends o {
    public static final lq s = new lq(ax2.l, gp1.e("Function"));
    public static final lq t = new lq(ax2.i, gp1.e("KFunction"));
    public final sh1 l;
    public final zv1 m;
    public final ws0 n;
    public final int o;
    public final hs0 p;
    public final ks0 q;
    public final List r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(sh1 sh1Var, fl flVar, ws0 ws0Var, int i) {
        super(sh1Var, ws0Var.a(i));
        flVar.getClass();
        this.l = sh1Var;
        this.m = flVar;
        this.n = ws0Var;
        this.o = i;
        this.p = new hs0(this);
        this.q = new ks0(sh1Var, this);
        ArrayList arrayList = new ArrayList();
        z01 z01Var = new z01(1, i, 1);
        ArrayList arrayList2 = new ArrayList(ws.T(z01Var));
        Iterator it = z01Var.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                break;
            }
            arrayList.add(i73.L0(this, ib3.k, gp1.e("P" + y01Var.nextInt()), arrayList.size(), this.l));
            arrayList2.add(Unit.INSTANCE);
        }
        arrayList.add(i73.L0(this, ib3.l, gp1.e("R"), arrayList.size(), this.l));
        this.r = us.G0(arrayList);
        ws0 ws0Var2 = this.n;
        js0.h.getClass();
        ws0Var2.getClass();
        if (ws0Var2.equals(ss0.c) || ws0Var2.equals(vs0.c) || ws0Var2.equals(ts0.c)) {
            return;
        }
        ws0Var2.equals(us0.c);
    }

    @Override // defpackage.il1
    public final boolean O() {
        return false;
    }

    @Override // defpackage.dr
    public final boolean P() {
        return false;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.m00
    public final xt2 d() {
        return xt2.f;
    }

    @Override // defpackage.rn1
    public final /* bridge */ /* synthetic */ Collection g() {
        return zc0.h;
    }

    @Override // defpackage.rn1, defpackage.dr
    public final List g0() {
        return this.r;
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

    @Override // defpackage.k00
    public final k00 i() {
        return this.m;
    }

    @Override // defpackage.il1
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.rn1
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.rn1
    public final nq m() {
        return nq.i;
    }

    @Override // defpackage.rn1
    public final sl1 n0(kd1 kd1Var) {
        return this.q;
    }

    @Override // defpackage.rn1
    public final /* bridge */ /* synthetic */ bq o0() {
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
        return pn1.l;
    }

    @Override // defpackage.rn1
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        String b = getName().b();
        b.getClass();
        return b;
    }
}
