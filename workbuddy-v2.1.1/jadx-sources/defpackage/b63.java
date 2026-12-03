package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b63 extends os0 implements wv {
    public static final a63 N;
    public final sh1 K;
    public final u50 L;
    public bq M;

    static {
        ah2.a.f(new v02(b63.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0));
        N = new a63();
    }

    public b63(sh1 sh1Var, u50 u50Var, bq bqVar, b63 b63Var, w6 w6Var, int i, xt2 xt2Var) {
        super(i, w6Var, u50Var, b63Var, lu2.e, xt2Var);
        this.K = sh1Var;
        this.L = u50Var;
        d1 d1Var = new d1(this, bqVar, 20, false);
        sh1Var.getClass();
        new ph1(sh1Var, d1Var);
        this.M = bqVar;
    }

    @Override // defpackage.os0, defpackage.om
    public final om G(rn1 rn1Var, pn1 pn1Var, u40 u40Var) {
        rn1Var.getClass();
        u40Var.getClass();
        ns0 O0 = O0(r73.b);
        O0.i = rn1Var;
        O0.j = pn1Var;
        O0.k = u40Var;
        O0.m = 2;
        O0.t = false;
        os0 L0 = O0.E.L0(O0);
        L0.getClass();
        return (b63) L0;
    }

    @Override // defpackage.n00
    /* renamed from: H0 */
    public final m00 a() {
        ms0 a = super.a();
        a.getClass();
        return (b63) a;
    }

    @Override // defpackage.os0
    public final os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        k00Var.getClass();
        if (i == 0) {
            throw null;
        }
        w6Var.getClass();
        if (i != 1) {
        }
        return new b63(this.K, this.L, this.M, this, w6Var, 1, xt2Var);
    }

    @Override // defpackage.os0, defpackage.ms0, defpackage.ly2
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final b63 c(r73 r73Var) {
        r73Var.getClass();
        ms0 c = super.c(r73Var);
        c.getClass();
        b63 b63Var = (b63) c;
        ed1 ed1Var = b63Var.n;
        ed1Var.getClass();
        bq c2 = this.M.a().c(r73.d(ed1Var));
        if (c2 == null) {
            return null;
        }
        b63Var.M = c2;
        return b63Var;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final k00 a() {
        ms0 a = super.a();
        a.getClass();
        return (b63) a;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final mm a() {
        ms0 a = super.a();
        a.getClass();
        return (b63) a;
    }

    @Override // defpackage.os0, defpackage.n00, defpackage.l00, defpackage.k00
    public final ms0 a() {
        ms0 a = super.a();
        a.getClass();
        return (b63) a;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final om a() {
        ms0 a = super.a();
        a.getClass();
        return (b63) a;
    }

    @Override // defpackage.os0, defpackage.mm
    public final ed1 getReturnType() {
        ed1 ed1Var = this.n;
        ed1Var.getClass();
        return ed1Var;
    }

    @Override // defpackage.n00, defpackage.k00
    public final dr i() {
        return this.L;
    }

    @Override // defpackage.n00, defpackage.k00
    public final k00 i() {
        return this.L;
    }

    @Override // defpackage.wv
    public final boolean x() {
        return this.M.K;
    }

    @Override // defpackage.wv
    public final rn1 y() {
        rn1 y = this.M.y();
        y.getClass();
        return y;
    }
}
