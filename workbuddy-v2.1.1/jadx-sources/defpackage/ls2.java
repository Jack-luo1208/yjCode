package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ls2 extends ks2 {
    public final k63 i;
    public final List j;
    public final boolean k;
    public final sl1 l;
    public final Function1 m;

    public ls2(k63 k63Var, List list, boolean z, sl1 sl1Var, Function1 function1) {
        k63Var.getClass();
        list.getClass();
        sl1Var.getClass();
        this.i = k63Var;
        this.j = list;
        this.k = z;
        this.l = sl1Var;
        this.m = function1;
        if (!(sl1Var instanceof ce0) || (sl1Var instanceof f33)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + sl1Var + '\n' + k63Var);
    }

    @Override // defpackage.ed1
    public final sl1 c0() {
        return this.l;
    }

    @Override // defpackage.ed1
    public final List d0() {
        return this.j;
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
        return this.k;
    }

    @Override // defpackage.ed1
    public final ed1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = (ks2) this.m.invoke(kd1Var);
        return ks2Var == null ? this : ks2Var;
    }

    @Override // defpackage.ea3
    /* renamed from: o0 */
    public final ea3 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = (ks2) this.m.invoke(kd1Var);
        return ks2Var == null ? this : ks2Var;
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        return z == this.k ? this : z ? new ys1(this, 1) : new ys1(this, 0);
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return f63Var.isEmpty() ? this : new ns2(this, f63Var);
    }
}
