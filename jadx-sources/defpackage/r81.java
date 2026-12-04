package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r81 extends n91 implements x81 {
    public final Lazy w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r81(i81 i81Var, r02 r02Var) {
        super(i81Var, r02Var);
        r02Var.getClass();
        this.w = n20.N(xe1.i, new y0(21, this));
    }

    @Override // defpackage.x81
    public final ba1 e() {
        return (q81) this.w.getValue();
    }
}
