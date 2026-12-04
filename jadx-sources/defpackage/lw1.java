package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lw1 extends ut0 {
    public float S;
    public float T;
    public final float U;
    public float V;
    public boolean W;
    public boolean X;
    public float l0;
    public float m0;
    public float n0;
    public float o0;
    public float p0;
    public float q0;
    public VelocityTracker r0;
    public boolean s0;
    public long t0;
    public final boolean R = true;
    public float Y = Float.MAX_VALUE;
    public float Z = Float.MIN_VALUE;
    public float a0 = Float.MIN_VALUE;
    public float b0 = Float.MAX_VALUE;
    public float c0 = Float.MAX_VALUE;
    public float d0 = Float.MIN_VALUE;
    public float e0 = Float.MIN_VALUE;
    public float f0 = Float.MAX_VALUE;
    public float g0 = Float.MAX_VALUE;
    public float h0 = Float.MAX_VALUE;
    public float i0 = Float.MAX_VALUE;
    public int j0 = 1;
    public int k0 = 10;
    public final ek1 u0 = new ek1(4, this);
    public final Handler v0 = new Handler(Looper.getMainLooper());
    public iy2 w0 = new iy2();

    public lw1(Context context) {
        this.V = Float.MIN_VALUE;
        context.getClass();
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.U = scaledTouchSlop;
        this.V = scaledTouchSlop;
    }

    @Override // defpackage.ut0
    public final void A() {
        this.v0.removeCallbacksAndMessages(null);
        VelocityTracker velocityTracker = this.r0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.r0 = null;
        }
        this.w0 = new iy2();
    }

    @Override // defpackage.ut0
    public final void C() {
        super.C();
        this.Y = Float.MAX_VALUE;
        this.Z = Float.MIN_VALUE;
        this.a0 = Float.MIN_VALUE;
        this.b0 = Float.MAX_VALUE;
        this.c0 = Float.MAX_VALUE;
        this.d0 = Float.MIN_VALUE;
        this.e0 = Float.MIN_VALUE;
        this.f0 = Float.MAX_VALUE;
        this.g0 = Float.MAX_VALUE;
        this.h0 = Float.MAX_VALUE;
        this.i0 = Float.MAX_VALUE;
        this.V = this.U;
        this.W = false;
        this.X = false;
        this.j0 = 1;
        this.k0 = 10;
        this.t0 = 0L;
        this.s0 = false;
    }

    @Override // defpackage.ut0
    public final void D() {
        this.l0 = this.p0;
        this.m0 = this.q0;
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
    public final void v() {
        this.v0.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (K(motionEvent2)) {
            return;
        }
        if (motionEvent.getToolType(0) == 2) {
            this.w0 = n20.D(motionEvent);
        }
        int i = this.h;
        int actionMasked = motionEvent2.getActionMasked();
        if (actionMasked == 5 || actionMasked == 6) {
            this.n0 = (this.p0 - this.l0) + this.n0;
            this.o0 = (this.q0 - this.m0) + this.o0;
            this.p0 = f73.B(motionEvent2, this.s0);
            float C = f73.C(motionEvent2, this.s0);
            this.q0 = C;
            this.l0 = this.p0;
            this.m0 = C;
        } else {
            this.p0 = f73.B(motionEvent2, this.s0);
            this.q0 = f73.C(motionEvent2, this.s0);
        }
        Handler handler = this.v0;
        if (i != 0 || motionEvent2.getPointerCount() < this.j0) {
            VelocityTracker velocityTracker = this.r0;
            if (velocityTracker != null) {
                jj1.e(velocityTracker, motionEvent2);
                VelocityTracker velocityTracker2 = this.r0;
                velocityTracker2.getClass();
                velocityTracker2.computeCurrentVelocity(WorkletsWebSocket.CLOSE_NORMAL);
                VelocityTracker velocityTracker3 = this.r0;
                velocityTracker3.getClass();
                this.S = velocityTracker3.getXVelocity();
                VelocityTracker velocityTracker4 = this.r0;
                velocityTracker4.getClass();
                this.T = velocityTracker4.getYVelocity();
            }
        } else {
            D();
            this.n0 = 0.0f;
            this.o0 = 0.0f;
            this.S = 0.0f;
            this.T = 0.0f;
            VelocityTracker obtain = VelocityTracker.obtain();
            this.r0 = obtain;
            jj1.e(obtain, motionEvent2);
            d();
            long j = this.t0;
            if (j > 0) {
                handler.postDelayed(this.u0, j);
            }
        }
        if (actionMasked == 1 || actionMasked == 12) {
            if (i == 4) {
                k();
                return;
            } else {
                m();
                return;
            }
        }
        if (actionMasked == 5 && motionEvent2.getPointerCount() > this.k0) {
            if (i == 4) {
                e();
                return;
            } else {
                m();
                return;
            }
        }
        if (actionMasked == 6 && i == 4 && motionEvent2.getPointerCount() < this.j0) {
            m();
            return;
        }
        if (i == 2) {
            float f = (this.p0 - this.l0) + this.n0;
            float f2 = (this.q0 - this.m0) + this.o0;
            if (this.t0 > 0) {
                float f3 = (f2 * f2) + (f * f);
                float f4 = this.U;
                if (f3 > f4 * f4) {
                    handler.removeCallbacksAndMessages(null);
                    m();
                }
            }
            float f5 = this.a0;
            if (f5 == Float.MIN_VALUE || f >= f5) {
                float f6 = this.b0;
                if (f6 == Float.MAX_VALUE || f <= f6) {
                    float f7 = this.e0;
                    if (f7 == Float.MIN_VALUE || f2 >= f7) {
                        float f8 = this.f0;
                        if (f8 == Float.MAX_VALUE || f2 <= f8) {
                            float f9 = this.Y;
                            if (f9 == Float.MAX_VALUE || f >= f9) {
                                float f10 = this.Z;
                                if (f10 == Float.MIN_VALUE || f <= f10) {
                                    float f11 = this.c0;
                                    if (f11 == Float.MAX_VALUE || f2 >= f11) {
                                        float f12 = this.d0;
                                        if (f12 == Float.MIN_VALUE || f2 <= f12) {
                                            float f13 = (f2 * f2) + (f * f);
                                            float f14 = this.V;
                                            if (f14 == Float.MAX_VALUE || f13 < f14 * f14) {
                                                float f15 = this.S;
                                                if (this.g0 == Float.MAX_VALUE || Math.abs(f15) < Math.abs(this.g0)) {
                                                    float f16 = this.T;
                                                    if (this.h0 == Float.MAX_VALUE || Math.abs(f16) < Math.abs(this.h0)) {
                                                        float f17 = (f16 * f16) + (f15 * f15);
                                                        float f18 = this.i0;
                                                        if (f18 == Float.MAX_VALUE || f17 < f18 * f18) {
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            a(false);
                            return;
                        }
                    }
                }
            }
            m();
        }
    }
}
