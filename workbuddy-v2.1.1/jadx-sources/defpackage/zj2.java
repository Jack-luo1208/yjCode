package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zj2 extends ut0 {
    public yj2 S;
    public double T;
    public double U;
    public final boolean R = true;
    public float V = Float.NaN;
    public float W = Float.NaN;
    public final uz1 X = new uz1(7, this);

    @Override // defpackage.ut0
    public final void A() {
        this.S = null;
        this.V = Float.NaN;
        this.W = Float.NaN;
        D();
    }

    @Override // defpackage.ut0
    public final void D() {
        this.U = 0.0d;
        this.T = 0.0d;
    }

    @Override // defpackage.ut0
    public final void a(boolean z) {
        if (this.h != 4) {
            D();
        }
        super.a(z);
    }

    @Override // defpackage.ut0
    public final boolean r() {
        return this.R;
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (this.h == 0) {
            int actionMasked = motionEvent2.getActionMasked();
            if (actionMasked == 0) {
                motionEvent2.getClass();
                D();
                this.S = new yj2(this.X);
                this.V = motionEvent.getX();
                this.W = motionEvent.getY();
            } else if (actionMasked == 5) {
                d();
            }
        }
        yj2 yj2Var = this.S;
        if (yj2Var != null) {
            uz1 uz1Var = yj2Var.a;
            int[] iArr = yj2Var.i;
            int actionMasked2 = motionEvent2.getActionMasked();
            if (actionMasked2 == 0) {
                yj2Var.h = false;
                iArr[0] = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                iArr[1] = -1;
            } else if (actionMasked2 != 1) {
                if (actionMasked2 != 2) {
                    if (actionMasked2 == 5) {
                        if (!yj2Var.h || yj2Var.j) {
                            iArr[1] = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                            yj2Var.a(motionEvent2);
                        }
                        if (!yj2Var.h) {
                            yj2Var.h = true;
                            yj2Var.c = motionEvent2.getEventTime();
                            yj2Var.d = Double.NaN;
                        }
                    } else if (actionMasked2 == 6 && yj2Var.h) {
                        int pointerId = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                        if (pointerId == iArr[0]) {
                            iArr[0] = iArr[1];
                            iArr[1] = -1;
                            if (!yj2Var.j) {
                                yj2Var.j = true;
                            }
                        } else if (pointerId == iArr[1]) {
                            iArr[1] = -1;
                            if (!yj2Var.j) {
                                yj2Var.j = true;
                            }
                        }
                    }
                } else if (yj2Var.h) {
                    yj2Var.a(motionEvent2);
                    if (!yj2Var.j && uz1Var != null) {
                        zj2 zj2Var = (zj2) uz1Var.i;
                        double d = zj2Var.T;
                        double d2 = yj2Var.e + d;
                        zj2Var.T = d2;
                        long j = yj2Var.b - yj2Var.c;
                        if (j > 0) {
                            zj2Var.U = (d2 - d) / j;
                        }
                        if (Math.abs(d2) >= 0.08726646259971647d && zj2Var.h == 2) {
                            zj2Var.a(false);
                        }
                    }
                }
            } else if (yj2Var.h) {
                yj2Var.j = false;
                yj2Var.h = false;
                if (uz1Var != null) {
                    zj2 zj2Var2 = (zj2) uz1Var.i;
                    if (zj2Var2.h == 4) {
                        zj2Var2.k();
                    } else {
                        zj2Var2.m();
                    }
                }
            }
        }
        yj2 yj2Var2 = this.S;
        if (yj2Var2 != null) {
            PointF pointF = new PointF(yj2Var2.f, yj2Var2.g);
            wt0 wt0Var = this.F;
            if (wt0Var != null) {
                wt0Var.o(n(), pointF);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
            }
            this.V = pointF.x;
            this.W = pointF.y;
        }
        if (motionEvent2.getActionMasked() == 1) {
            int i = this.h;
            if (i == 0) {
                e();
            } else {
                if (i != 2) {
                    return;
                }
                m();
            }
        }
    }
}
