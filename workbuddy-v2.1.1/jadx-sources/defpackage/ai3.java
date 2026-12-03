package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ai3 extends zh3 {
    @Override // defpackage.zh3, defpackage.f73
    public final boolean J() {
        int systemBarsAppearance;
        systemBarsAppearance = this.e.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }

    @Override // defpackage.zh3, defpackage.f73
    public final void T(boolean z) {
        this.e.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // defpackage.zh3, defpackage.f73
    public final void U(boolean z) {
        this.e.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // defpackage.zh3, defpackage.f73
    public final void X() {
        this.e.setSystemBarsBehavior(2);
    }
}
