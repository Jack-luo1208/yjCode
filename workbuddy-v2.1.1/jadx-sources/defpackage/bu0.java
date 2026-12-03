package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bu0 extends bq1 {
    public final /* synthetic */ ArrayList u;
    public final /* synthetic */ cu0 v;

    public bu0(ArrayList arrayList, cu0 cu0Var) {
        this.u = arrayList;
        this.v = cu0Var;
    }

    @Override // defpackage.bq1
    public final void a(om omVar) {
        omVar.getClass();
        lv1.r(omVar, null);
        this.u.add(omVar);
    }

    @Override // defpackage.bq1
    public final void j(om omVar, om omVar2) {
        omVar2.getClass();
        throw new IllegalStateException(("Conflict in scope of " + this.v.b + ": " + omVar + " vs " + omVar2).toString());
    }
}
