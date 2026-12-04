package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class x41 extends uh1 implements o80, nz0 {
    public e51 n;

    @Override // defpackage.o80
    public final void a() {
        q().M(this);
    }

    @Override // defpackage.nz0
    public final boolean b() {
        return true;
    }

    @Override // defpackage.nz0
    public final os1 d() {
        return null;
    }

    public final e51 q() {
        e51 e51Var = this.n;
        if (e51Var != null) {
            return e51Var;
        }
        a21.Z("job");
        throw null;
    }

    public abstract boolean r();

    public abstract void s(Throwable th);

    @Override // defpackage.uh1
    public final String toString() {
        return getClass().getSimpleName() + '@' + f00.I(this) + "[job@" + f00.I(q()) + ']';
    }
}
