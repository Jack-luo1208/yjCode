package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ps1 extends s implements u41 {
    public static final ps1 h = new ps1(is1.q);

    @Override // defpackage.u41
    public final boolean b() {
        return true;
    }

    @Override // defpackage.u41
    public final gp m(e51 e51Var) {
        return qs1.h;
    }

    @Override // defpackage.u41
    public final CancellationException n() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.u41
    public final void r(CancellationException cancellationException) {
    }

    @Override // defpackage.u41
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.u41
    public final o80 u(boolean z, boolean z2, dl dlVar) {
        return qs1.h;
    }
}
