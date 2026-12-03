package defpackage;

import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class z72 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ float i;
    public final /* synthetic */ FrameLayout j;

    public /* synthetic */ z72(FrameLayout frameLayout, float f, int i) {
        this.h = i;
        this.j = frameLayout;
        this.i = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        float f = this.i;
        FrameLayout frameLayout = this.j;
        switch (i) {
            case 0:
                b82 b82Var = (b82) frameLayout;
                b82Var.w = null;
                int signum = (int) Math.signum(f);
                if (b82Var.A) {
                    signum = 0;
                }
                b82Var.b(signum);
                b82Var.l(signum, 0);
                break;
            case 1:
                aa2 aa2Var = (aa2) frameLayout;
                aa2Var.l0 = null;
                int i2 = (int) (-Math.signum(f));
                if (aa2Var.p0) {
                    i2 = 0;
                }
                aa2Var.G(i2);
                aa2Var.I(0, i2);
                break;
            default:
                ab2 ab2Var = (ab2) frameLayout;
                ab2Var.D = null;
                int i3 = (int) (-Math.signum(f));
                if (ab2Var.H) {
                    i3 = 0;
                }
                ab2Var.b(i3);
                ab2Var.j(0, i3);
                break;
        }
    }
}
