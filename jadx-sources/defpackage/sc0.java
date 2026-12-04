package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sc0 implements nz0 {
    public final boolean h;

    public sc0(boolean z) {
        this.h = z;
    }

    @Override // defpackage.nz0
    public final boolean b() {
        return this.h;
    }

    @Override // defpackage.nz0
    public final os1 d() {
        return null;
    }

    public final String toString() {
        return st2.n(new StringBuilder("Empty{"), this.h ? "Active" : "New", '}');
    }
}
