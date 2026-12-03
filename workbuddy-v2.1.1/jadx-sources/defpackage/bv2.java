package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class bv2 {
    public final /* synthetic */ ev2 a;

    public /* synthetic */ bv2(ev2 ev2Var) {
        this.a = ev2Var;
    }

    public final void a(xu2 xu2Var, xu2 xu2Var2) {
        ev2 ev2Var = this.a;
        xu2 xu2Var3 = ev2Var.G;
        if (xu2Var3 != null) {
            xu2Var3.setConfigurationObserver(null);
        }
        ev2Var.G = xu2Var;
        ev2Var.H = xu2Var2;
        if (xu2Var != null) {
            xu2Var.setConfigurationObserver(ev2Var.I);
            ev2Var.C(xu2Var);
        } else {
            ev2Var.E();
            ev2Var.D();
            ev2Var.requestLayout();
        }
    }
}
