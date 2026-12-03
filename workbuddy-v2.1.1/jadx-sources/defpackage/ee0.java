package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ee0 extends ks2 {
    public final k63 i;
    public final ce0 j;
    public final ge0 k;
    public final List l;
    public final boolean m;
    public final String[] n;
    public final String o;

    public ee0(k63 k63Var, ce0 ce0Var, ge0 ge0Var, List list, boolean z, String... strArr) {
        ge0Var.getClass();
        list.getClass();
        this.i = k63Var;
        this.j = ce0Var;
        this.k = ge0Var;
        this.l = list;
        this.m = z;
        this.n = strArr;
        String str = ge0Var.h;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.o = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    @Override // defpackage.ed1
    public final sl1 c0() {
        return this.j;
    }

    @Override // defpackage.ed1
    public final List d0() {
        return this.l;
    }

    @Override // defpackage.ed1
    public final f63 e0() {
        f63.i.getClass();
        return f63.j;
    }

    @Override // defpackage.ed1
    public final k63 h0() {
        return this.i;
    }

    @Override // defpackage.ed1
    public final boolean k0() {
        return this.m;
    }

    @Override // defpackage.ed1
    /* renamed from: l0 */
    public final ed1 o0(kd1 kd1Var) {
        kd1Var.getClass();
        return this;
    }

    @Override // defpackage.ea3
    public final ea3 o0(kd1 kd1Var) {
        kd1Var.getClass();
        return this;
    }

    @Override // defpackage.ks2, defpackage.ea3
    public final ea3 p0(f63 f63Var) {
        f63Var.getClass();
        return this;
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        String[] strArr = this.n;
        return new ee0(this.i, this.j, this.k, this.l, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return this;
    }
}
