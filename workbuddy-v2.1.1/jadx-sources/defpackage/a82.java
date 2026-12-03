package defpackage;

import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a82 implements Runnable {
    public final /* synthetic */ int h;
    public boolean i;
    public int j;
    public final /* synthetic */ FrameLayout k;

    public /* synthetic */ a82(FrameLayout frameLayout, int i) {
        this.h = i;
        this.k = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        co2 co2Var = co2.m;
        FrameLayout frameLayout = this.k;
        switch (i) {
            case 0:
                b82 b82Var = (b82) frameLayout;
                if (!b82Var.r) {
                    nb2.n(b82Var);
                    int i2 = this.j + 1;
                    this.j = i2;
                    if (i2 < 3) {
                        if (b82Var.v && !this.i) {
                            this.i = true;
                            b82Var.b(0);
                        }
                        b82Var.postOnAnimationDelayed(this, 20L);
                        break;
                    } else {
                        b82Var.w = null;
                        if (b82Var.x) {
                            nb2.c(b82Var, co2Var, 0.0f, 0.0f, false);
                        }
                        nb2.i(b82Var);
                        break;
                    }
                } else {
                    b82Var.r = false;
                    this.j = 0;
                    b82Var.postOnAnimationDelayed(this, 20L);
                    break;
                }
                break;
            case 1:
                aa2 aa2Var = (aa2) frameLayout;
                if (!aa2Var.g0) {
                    nb2.n(aa2Var);
                    int i3 = this.j + 1;
                    this.j = i3;
                    if (i3 < 3) {
                        if (aa2Var.k0 && !this.i) {
                            this.i = true;
                            aa2Var.G(0);
                        }
                        aa2Var.postOnAnimationDelayed(this, 20L);
                        break;
                    } else {
                        aa2Var.l0 = null;
                        if (aa2Var.m0) {
                            nb2.c(aa2Var, co2Var, 0.0f, 0.0f, false);
                        }
                        nb2.i(aa2Var);
                        break;
                    }
                } else {
                    aa2Var.g0 = false;
                    this.j = 0;
                    aa2Var.postOnAnimationDelayed(this, 20L);
                    break;
                }
                break;
            default:
                ab2 ab2Var = (ab2) frameLayout;
                if (!ab2Var.y) {
                    nb2.n(ab2Var);
                    int i4 = this.j + 1;
                    this.j = i4;
                    if (i4 < 3) {
                        if (ab2Var.C && !this.i) {
                            this.i = true;
                            ab2Var.b(0);
                        }
                        ab2Var.postOnAnimationDelayed(this, 20L);
                        break;
                    } else {
                        ab2Var.D = null;
                        if (ab2Var.E) {
                            nb2.c(ab2Var, co2Var, 0.0f, 0.0f, false);
                        }
                        nb2.i(ab2Var);
                        break;
                    }
                } else {
                    ab2Var.y = false;
                    this.j = 0;
                    ab2Var.postOnAnimationDelayed(this, 20L);
                    break;
                }
        }
    }
}
