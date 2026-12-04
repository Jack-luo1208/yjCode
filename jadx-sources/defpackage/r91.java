package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class r91 extends ca1 implements o91 {
    public final Lazy u;
    public final Lazy v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r91(i81 i81Var, String str, String str2, Object obj) {
        super(i81Var, str, str2, null, obj);
        str.getClass();
        str2.getClass();
        p91 p91Var = new p91(this, 0);
        xe1 xe1Var = xe1.i;
        this.u = n20.N(xe1Var, p91Var);
        this.v = n20.N(xe1Var, new p91(this, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r91(i81 i81Var, r02 r02Var) {
        super(i81Var, r02Var);
        r02Var.getClass();
        p91 p91Var = new p91(this, 0);
        xe1 xe1Var = xe1.i;
        this.u = n20.N(xe1Var, p91Var);
        this.v = n20.N(xe1Var, new p91(this, 1));
    }

    @Override // defpackage.v91, defpackage.o91
    public final q91 b() {
        return (q91) this.u.getValue();
    }

    @Override // defpackage.v91, defpackage.o91
    public final z91 b() {
        return (q91) this.u.getValue();
    }

    @Override // defpackage.o91
    public final Object get(Object obj) {
        return ((q91) this.u.getValue()).call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // defpackage.ca1
    public final z91 y() {
        return (q91) this.u.getValue();
    }
}
