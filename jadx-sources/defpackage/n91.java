package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class n91 extends ca1 implements k91 {
    public final Lazy u;
    public final Lazy v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(i81 i81Var, String str, String str2, Object obj) {
        super(i81Var, str, str2, null, obj);
        str.getClass();
        str2.getClass();
        l91 l91Var = new l91(this, 0);
        xe1 xe1Var = xe1.i;
        this.u = n20.N(xe1Var, l91Var);
        this.v = n20.N(xe1Var, new l91(this, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(i81 i81Var, r02 r02Var) {
        super(i81Var, r02Var);
        r02Var.getClass();
        l91 l91Var = new l91(this, 0);
        xe1 xe1Var = xe1.i;
        this.u = n20.N(xe1Var, l91Var);
        this.v = n20.N(xe1Var, new l91(this, 1));
    }

    @Override // defpackage.v91, defpackage.o91
    public final m91 b() {
        return (m91) this.u.getValue();
    }

    @Override // defpackage.v91, defpackage.o91
    public final z91 b() {
        return (m91) this.u.getValue();
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        return ((m91) this.u.getValue()).call(new Object[0]);
    }

    @Override // defpackage.ca1
    public final z91 y() {
        return (m91) this.u.getValue();
    }
}
