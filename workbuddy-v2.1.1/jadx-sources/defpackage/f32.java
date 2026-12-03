package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f32 extends h32 {
    public final i12 d;
    public final f32 e;
    public final lq f;
    public final h12 g;
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f32(i12 i12Var, hp1 hp1Var, vn0 vn0Var, xt2 xt2Var, f32 f32Var) {
        super(hp1Var, vn0Var, xt2Var);
        i12Var.getClass();
        hp1Var.getClass();
        this.d = i12Var;
        this.e = f32Var;
        this.f = fr0.l(hp1Var, i12Var.l);
        h12 h12Var = (h12) ul0.f.c(i12Var.k);
        this.g = h12Var == null ? h12.CLASS : h12Var;
        this.h = ul0.g.c(i12Var.k).booleanValue();
        ul0.h.getClass();
    }

    @Override // defpackage.h32
    public final xo0 a() {
        return this.f.a();
    }
}
