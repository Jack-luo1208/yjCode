package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n53 extends m53 {
    public final /* synthetic */ fc a;
    public final /* synthetic */ o53 b;

    public n53(o53 o53Var, fc fcVar) {
        this.b = o53Var;
        this.a = fcVar;
    }

    @Override // defpackage.m53, defpackage.k53
    public final void e(l53 l53Var) {
        ((ArrayList) this.a.get(this.b.i)).remove(l53Var);
        l53Var.C(this);
    }
}
