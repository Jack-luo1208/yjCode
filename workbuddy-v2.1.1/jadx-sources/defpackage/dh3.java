package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class dh3 extends jh3 {
    public final WindowInsets.Builder e;

    public dh3() {
        this.e = ch3.b();
    }

    public dh3(wh3 wh3Var) {
        super(wh3Var);
        WindowInsets f = wh3Var.f();
        this.e = f != null ? ch3.c(f) : ch3.b();
    }

    @Override // defpackage.jh3
    public wh3 b() {
        WindowInsets build;
        a();
        build = this.e.build();
        wh3 g = wh3.g(null, build);
        m01[] m01VarArr = this.b;
        sh3 sh3Var = g.a;
        sh3Var.u(m01VarArr);
        sh3Var.t(null);
        sh3Var.y(this.c);
        sh3Var.z(this.d);
        return g;
    }

    @Override // defpackage.jh3
    public void e(m01 m01Var) {
        this.e.setMandatorySystemGestureInsets(m01Var.d());
    }

    @Override // defpackage.jh3
    public void f(m01 m01Var) {
        this.e.setStableInsets(m01Var.d());
    }

    @Override // defpackage.jh3
    public void g(m01 m01Var) {
        this.e.setSystemGestureInsets(m01Var.d());
    }

    @Override // defpackage.jh3
    public void h(m01 m01Var) {
        this.e.setSystemWindowInsets(m01Var.d());
    }

    @Override // defpackage.jh3
    public void i(m01 m01Var) {
        this.e.setTappableElementInsets(m01Var.d());
    }
}
