package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bs1 extends ks2 implements eo {
    public final xn i;
    public final cs1 j;
    public final ea3 k;
    public final f63 l;
    public final boolean m;
    public final boolean n;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bs1(defpackage.xn r8, defpackage.cs1 r9, defpackage.ea3 r10, defpackage.f63 r11, boolean r12, int r13) {
        /*
            r7 = this;
            r0 = r13 & 8
            if (r0 == 0) goto Lb
            qs2 r11 = defpackage.f63.i
            r11.getClass()
            f63 r11 = defpackage.f63.j
        Lb:
            r4 = r11
            r11 = r13 & 16
            if (r11 == 0) goto L11
            r12 = 0
        L11:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs1.<init>(xn, cs1, ea3, f63, boolean, int):void");
    }

    public bs1(xn xnVar, cs1 cs1Var, ea3 ea3Var, f63 f63Var, boolean z, boolean z2) {
        xnVar.getClass();
        cs1Var.getClass();
        f63Var.getClass();
        this.i = xnVar;
        this.j = cs1Var;
        this.k = ea3Var;
        this.l = f63Var;
        this.m = z;
        this.n = z2;
    }

    @Override // defpackage.ed1
    public final sl1 c0() {
        return he0.a(de0.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // defpackage.ed1
    public final List d0() {
        return zc0.h;
    }

    @Override // defpackage.ed1
    public final f63 e0() {
        return this.l;
    }

    @Override // defpackage.ed1
    public final k63 h0() {
        return this.j;
    }

    @Override // defpackage.ed1
    public final boolean k0() {
        return this.m;
    }

    @Override // defpackage.ks2, defpackage.ea3
    public final ea3 n0(boolean z) {
        return new bs1(this.i, this.j, this.k, this.l, z, 32);
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        return new bs1(this.i, this.j, this.k, this.l, z, 32);
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return new bs1(this.i, this.j, this.k, f63Var, this.m, this.n);
    }

    @Override // defpackage.ea3
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final bs1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        cs1 cs1Var = this.j;
        cs1Var.getClass();
        m73 d = cs1Var.a.d(kd1Var);
        d1 d1Var = cs1Var.b != null ? new d1(cs1Var, kd1Var, 19, false) : null;
        cs1 cs1Var2 = cs1Var.c;
        if (cs1Var2 == null) {
            cs1Var2 = cs1Var;
        }
        cs1 cs1Var3 = new cs1(d, d1Var, cs1Var2, cs1Var.d);
        ea3 ea3Var = this.k;
        return new bs1(this.i, cs1Var3, ea3Var != null ? ea3Var : null, this.l, this.m, 32);
    }
}
