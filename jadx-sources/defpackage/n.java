package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ o i;

    public /* synthetic */ n(o oVar, int i) {
        this.h = i;
        this.i = oVar;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        o oVar = this.i;
        switch (i) {
            case 0:
                sl1 m0 = oVar.m0();
                j jVar = new j(1, this);
                ee0 ee0Var = u73.a;
                if (he0.f(oVar)) {
                    return he0.c(ge0.r, oVar.toString());
                }
                k63 s = oVar.s();
                if (s == null) {
                    u73.a(12);
                    throw null;
                }
                if (m0 == null) {
                    u73.a(13);
                    throw null;
                }
                List d = u73.d(s.getParameters());
                f63.i.getClass();
                return m83.e0(f63.j, s, d, false, m0, jVar);
            case 1:
                return new e01(oVar.m0());
            default:
                return new pd1(oVar);
        }
    }
}
