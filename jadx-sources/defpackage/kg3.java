package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class kg3 implements x30 {
    public int a;
    public tv b;
    public ok2 c;
    public int d;
    public final b70 e = new b70(this);
    public int f = 0;
    public boolean g = false;
    public final z30 h = new z30(this);
    public final z30 i = new z30(this);
    public int j = 1;

    public kg3(tv tvVar) {
        this.b = tvVar;
    }

    public static void b(z30 z30Var, z30 z30Var2, int i) {
        z30Var.l.add(z30Var2);
        z30Var.f = i;
        z30Var2.k.add(z30Var);
    }

    public static z30 h(ev evVar) {
        ev evVar2 = evVar.f;
        if (evVar2 == null) {
            return null;
        }
        tv tvVar = evVar2.d;
        int x = st2.x(evVar2.e);
        if (x == 1) {
            return tvVar.d.h;
        }
        if (x == 2) {
            return tvVar.e.h;
        }
        if (x == 3) {
            return tvVar.d.i;
        }
        if (x == 4) {
            return tvVar.e.i;
        }
        if (x != 5) {
            return null;
        }
        return tvVar.e.k;
    }

    public static z30 i(ev evVar, int i) {
        ev evVar2 = evVar.f;
        if (evVar2 == null) {
            return null;
        }
        tv tvVar = evVar2.d;
        kg3 kg3Var = i == 0 ? tvVar.d : tvVar.e;
        int x = st2.x(evVar2.e);
        if (x == 1 || x == 2) {
            return kg3Var.h;
        }
        if (x == 3 || x == 4) {
            return kg3Var.i;
        }
        return null;
    }

    public final void c(z30 z30Var, z30 z30Var2, int i, b70 b70Var) {
        z30Var.l.add(z30Var2);
        z30Var.l.add(this.e);
        z30Var.h = i;
        z30Var.i = b70Var;
        z30Var2.k.add(z30Var);
        b70Var.k.add(z30Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        tv tvVar = this.b;
        if (i2 == 0) {
            int i3 = tvVar.u;
            int max = Math.max(tvVar.t, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
        } else {
            int i4 = tvVar.x;
            int max2 = Math.max(tvVar.w, i);
            if (i4 > 0) {
                max2 = Math.min(i4, i);
            }
            if (max2 != i) {
                return max2;
            }
        }
        return i;
    }

    public long j() {
        if (this.e.j) {
            return r2.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9.a == 3) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.ev r12, defpackage.ev r13, int r14) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg3.l(ev, ev, int):void");
    }
}
