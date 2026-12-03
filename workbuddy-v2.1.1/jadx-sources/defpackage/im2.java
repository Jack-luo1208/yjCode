package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class im2 extends r implements gy {
    public final pw m;

    public im2(pw pwVar, vx vxVar) {
        super(vxVar, true);
        this.m = pwVar;
    }

    @Override // defpackage.e51
    public final boolean D() {
        return true;
    }

    public void V() {
    }

    @Override // defpackage.e51
    public void e(Object obj) {
        ij.Y(f00.Z(obj), a21.G(this.m));
    }

    @Override // defpackage.e51
    public void f(Object obj) {
        this.m.resumeWith(f00.Z(obj));
    }

    @Override // defpackage.gy
    public final gy getCallerFrame() {
        pw pwVar = this.m;
        if (pwVar instanceof gy) {
            return (gy) pwVar;
        }
        return null;
    }
}
