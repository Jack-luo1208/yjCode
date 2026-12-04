package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class te1 extends vw2 {
    public final pw m;

    public te1(vx vxVar, Function2 function2) {
        super(vxVar, false);
        this.m = a21.s(this, this, function2);
    }

    @Override // defpackage.e51
    public final void J() {
        try {
            ij.Y(Unit.INSTANCE, a21.G(this.m));
        } catch (Throwable th) {
            th = th;
            if (th instanceof f80) {
                th = ((f80) th).h;
            }
            resumeWith(f73.q(th));
            throw th;
        }
    }
}
