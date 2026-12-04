package defpackage;

import androidx.activity.b;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hu1 implements pn {
    public final bu1 h;
    public final /* synthetic */ b i;

    public hu1(b bVar, bu1 bu1Var) {
        bu1Var.getClass();
        this.i = bVar;
        this.h = bu1Var;
    }

    @Override // defpackage.pn
    public final void cancel() {
        b bVar = this.i;
        wb wbVar = bVar.b;
        bu1 bu1Var = this.h;
        wbVar.remove(bu1Var);
        if (a21.h(bVar.c, bu1Var)) {
            bu1Var.a();
            bVar.c = null;
        }
        bu1Var.getClass();
        bu1Var.i.remove(this);
        jr0 jr0Var = bu1Var.j;
        if (jr0Var != null) {
            jr0Var.invoke();
        }
        bu1Var.j = null;
    }
}
