package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a13 extends ut0 {
    public float Z;
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public int g0;
    public float R = Float.MIN_VALUE;
    public float S = Float.MIN_VALUE;
    public float T = Float.MIN_VALUE;
    public long U = 500;
    public long V = 200;
    public int W = 1;
    public int X = 1;
    public int Y = 1;
    public final Handler f0 = new Handler(Looper.getMainLooper());
    public final ek1 h0 = new ek1(20, this);

    public a13() {
        this.E = true;
    }

    @Override // defpackage.ut0
    public final void A() {
        this.g0 = 0;
        this.Y = 0;
        this.f0.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final void C() {
        super.C();
        this.R = Float.MIN_VALUE;
        this.S = Float.MIN_VALUE;
        this.T = Float.MIN_VALUE;
        this.U = 500L;
        this.V = 200L;
        this.W = 1;
        this.X = 1;
        this.E = true;
    }

    @Override // defpackage.ut0
    public final void a(boolean z) {
        super.a(z);
        k();
    }

    @Override // defpackage.ut0
    public final void v() {
        this.f0.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (K(motionEvent2)) {
            return;
        }
        int i = this.h;
        int actionMasked = motionEvent2.getActionMasked();
        if (i == 0) {
            this.b0 = 0.0f;
            this.c0 = 0.0f;
            this.Z = f73.B(motionEvent2, true);
            this.a0 = f73.C(motionEvent2, true);
        }
        if (actionMasked == 5 || actionMasked == 6) {
            this.b0 = (this.d0 - this.Z) + this.b0;
            this.c0 = (this.e0 - this.a0) + this.c0;
            this.d0 = f73.B(motionEvent2, true);
            float C = f73.C(motionEvent2, true);
            this.e0 = C;
            this.Z = this.d0;
            this.a0 = C;
        } else {
            this.d0 = f73.B(motionEvent2, true);
            this.e0 = f73.C(motionEvent2, true);
        }
        if (this.Y < motionEvent2.getPointerCount()) {
            this.Y = motionEvent2.getPointerCount();
        }
        float f = (this.d0 - this.Z) + this.b0;
        if (this.R == Float.MIN_VALUE || Math.abs(f) <= this.R) {
            float f2 = (this.e0 - this.a0) + this.c0;
            if (this.S == Float.MIN_VALUE || Math.abs(f2) <= this.S) {
                float f3 = (f * f) + (f2 * f2);
                float f4 = this.T;
                if (f4 == Float.MIN_VALUE || f3 <= f4 * f4) {
                    ek1 ek1Var = this.h0;
                    Handler handler = this.f0;
                    if (i == 0) {
                        if (actionMasked == 0 || actionMasked == 11) {
                            d();
                        }
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(ek1Var, this.U);
                        return;
                    }
                    if (i == 2) {
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked != 11) {
                                    if (actionMasked != 12) {
                                        return;
                                    }
                                }
                            }
                            handler.removeCallbacksAndMessages(null);
                            int i2 = this.g0 + 1;
                            this.g0 = i2;
                            if (i2 != this.W || this.Y < this.X) {
                                handler.postDelayed(ek1Var, this.V);
                                return;
                            } else {
                                a(false);
                                return;
                            }
                        }
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(ek1Var, this.U);
                        return;
                    }
                    return;
                }
            }
        }
        m();
    }
}
