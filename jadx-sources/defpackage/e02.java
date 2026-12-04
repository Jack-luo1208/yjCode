package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e02 extends yi2 {
    public final yi2 h;
    public final yr1 i;
    public rd2 j;
    public long k;

    public e02(yi2 yi2Var, yr1 yr1Var) {
        yi2Var.getClass();
        this.h = yi2Var;
        this.i = yr1Var;
    }

    @Override // defpackage.yi2
    public final long m() {
        return this.h.m();
    }

    @Override // defpackage.yi2
    public final fl1 n() {
        return this.h.n();
    }

    @Override // defpackage.yi2
    public final uk r() {
        if (this.j == null) {
            this.j = new rd2(new ul(this.h.r(), this));
        }
        rd2 rd2Var = this.j;
        if (rd2Var != null) {
            return rd2Var;
        }
        a21.Z("bufferedSource");
        throw null;
    }
}
