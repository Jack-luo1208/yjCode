package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yn extends ks2 implements eo {
    public final m73 i;
    public final bo j;
    public final boolean k;
    public final f63 l;

    public yn(m73 m73Var, bo boVar, boolean z, f63 f63Var) {
        m73Var.getClass();
        f63Var.getClass();
        this.i = m73Var;
        this.j = boVar;
        this.k = z;
        this.l = f63Var;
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
        return this.k;
    }

    @Override // defpackage.ed1
    public final ed1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        return new yn(this.i.d(kd1Var), this.j, this.k, this.l);
    }

    @Override // defpackage.ks2, defpackage.ea3
    public final ea3 n0(boolean z) {
        if (z == this.k) {
            return this;
        }
        return new yn(this.i, this.j, z, this.l);
    }

    @Override // defpackage.ea3
    /* renamed from: o0 */
    public final ea3 l0(kd1 kd1Var) {
        kd1Var.getClass();
        return new yn(this.i.d(kd1Var), this.j, this.k, this.l);
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        if (z == this.k) {
            return this;
        }
        return new yn(this.i, this.j, z, this.l);
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return new yn(this.i, this.j, this.k, f63Var);
    }

    @Override // defpackage.ks2
    public final String toString() {
        StringBuilder sb = new StringBuilder("Captured(");
        sb.append(this.i);
        sb.append(')');
        sb.append(this.k ? "?" : "");
        return sb.toString();
    }
}
