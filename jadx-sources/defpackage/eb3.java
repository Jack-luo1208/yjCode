package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class eb3 extends gb3 implements nw1 {
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final ed1 q;
    public final eb3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb3(mm mmVar, eb3 eb3Var, int i, w6 w6Var, gp1 gp1Var, ed1 ed1Var, boolean z, boolean z2, boolean z3, ed1 ed1Var2, xt2 xt2Var) {
        super(mmVar, w6Var, gp1Var, ed1Var, xt2Var);
        mmVar.getClass();
        w6Var.getClass();
        gp1Var.getClass();
        ed1Var.getClass();
        xt2Var.getClass();
        this.m = i;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = ed1Var2;
        this.r = eb3Var == null ? this : eb3Var;
    }

    public eb3 I0(ps0 ps0Var, gp1 gp1Var, int i) {
        w6 annotations = getAnnotations();
        annotations.getClass();
        ed1 type = getType();
        type.getClass();
        return new eb3(ps0Var, null, i, annotations, gp1Var, type, J0(), this.o, this.p, this.q, xt2.f);
    }

    public final boolean J0() {
        return this.n && ((om) i()).B() != 2;
    }

    @Override // defpackage.n00, defpackage.k00
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public final mm i() {
        k00 i = super.i();
        i.getClass();
        return (mm) i;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public final eb3 a() {
        eb3 eb3Var = this.r;
        return eb3Var == this ? this : eb3Var.a();
    }

    @Override // defpackage.fb3
    public final /* bridge */ /* synthetic */ bv a0() {
        return null;
    }

    @Override // defpackage.ly2
    public final m00 c(r73 r73Var) {
        r73Var.getClass();
        if (r73Var.a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.o00, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = v40.f;
        u40Var.getClass();
        return u40Var;
    }

    @Override // defpackage.mm
    public final Collection j() {
        Collection j = i().j();
        j.getClass();
        ArrayList arrayList = new ArrayList(ws.T(j));
        Iterator it = j.iterator();
        while (it.hasNext()) {
            arrayList.add((eb3) ((mm) it.next()).f0().get(this.m));
        }
        return arrayList;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                ((m40) tw2Var.i).d0(this, true, sb, true);
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.fb3
    public final boolean w() {
        return false;
    }
}
