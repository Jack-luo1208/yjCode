package defpackage;

import android.view.ViewGroup;
import io.github.expo.kolibri.binary.StringScratchKt;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m8 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ z8 i;

    public /* synthetic */ m8(z8 z8Var, int i) {
        this.h = i;
        this.i = z8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.h;
        z8 z8Var = this.i;
        switch (i) {
            case 0:
                if ((z8Var.g0 & 1) != 0) {
                    z8Var.v(0);
                }
                if ((z8Var.g0 & StringScratchKt.MAX_RETAINED_STRING_UNITS) != 0) {
                    z8Var.v(108);
                }
                z8Var.f0 = false;
                z8Var.g0 = 0;
                break;
            default:
                z8Var.C.showAtLocation(z8Var.B, 55, 0, 0);
                he3 he3Var = z8Var.E;
                if (he3Var != null) {
                    he3Var.b();
                }
                if (!z8Var.G || (viewGroup = z8Var.H) == null || !viewGroup.isLaidOut()) {
                    z8Var.B.setAlpha(1.0f);
                    z8Var.B.setVisibility(0);
                    break;
                } else {
                    z8Var.B.setAlpha(0.0f);
                    he3 b = tc3.b(z8Var.B);
                    b.a(1.0f);
                    z8Var.E = b;
                    b.d(new o8(0, this));
                    break;
                }
        }
    }
}
