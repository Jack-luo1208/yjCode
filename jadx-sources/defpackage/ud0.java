package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ud0 implements sg0 {
    @Override // defpackage.sg0
    public final int a() {
        return 2;
    }

    @Override // defpackage.sg0
    public final int b(mm mmVar, mm mmVar2, rn1 rn1Var) {
        mmVar.getClass();
        mmVar2.getClass();
        if (!(mmVar2 instanceof r31)) {
            return 3;
        }
        r31 r31Var = (r31) mmVar2;
        if (!r31Var.getTypeParameters().isEmpty()) {
            return 3;
        }
        kv1 i = lv1.i(mmVar, mmVar2);
        if ((i != null ? i.b() : 0) != 0) {
            return 3;
        }
        List f0 = r31Var.f0();
        f0.getClass();
        d53 d53Var = new d53(new pc(1, f0), k6.B);
        ed1 ed1Var = r31Var.n;
        ed1Var.getClass();
        qk0 R = bq2.R(mc.a0(new zp2[]{d53Var, new pc(4, ed1Var)}));
        pd1 pd1Var = r31Var.p;
        sa0 sa0Var = new sa0(bq2.R(mc.a0(new zp2[]{R, new pc(1, vs.Q(pd1Var != null ? pd1Var.getType() : null))})));
        while (sa0Var.hasNext()) {
            ed1 ed1Var2 = (ed1) sa0Var.next();
            if (!ed1Var2.d0().isEmpty() && !(ed1Var2.m0() instanceof u52)) {
                return 3;
            }
        }
        mm mmVar3 = (mm) mmVar.c(new r73(new p52()));
        if (mmVar3 == null) {
            return 3;
        }
        if (mmVar3 instanceof gs2) {
            gs2 gs2Var = (gs2) mmVar3;
            if (!gs2Var.getTypeParameters().isEmpty()) {
                mmVar3 = gs2Var.Z().i().build();
                mmVar3.getClass();
            }
        }
        int b = lv1.c.n(mmVar3, mmVar2, false).b();
        if (b != 0) {
            return td0.a[st2.x(b)] == 1 ? 1 : 3;
        }
        throw null;
    }
}
