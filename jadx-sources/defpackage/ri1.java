package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ri1 extends ut0 {
    public long R;
    public final float S;
    public float T;
    public int U;
    public float V;
    public float W;
    public long X;
    public long Y;
    public final Handler Z;
    public int a0;

    public ri1(Context context) {
        context.getClass();
        this.R = 500L;
        this.Z = new Handler(Looper.getMainLooper());
        this.E = true;
        float f = context.getResources().getDisplayMetrics().density * 10.0f;
        this.S = f;
        this.T = f;
        this.U = 1;
    }

    public static Pair M(MotionEvent motionEvent, boolean z) {
        if (z) {
            int pointerCount = motionEvent.getPointerCount();
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i = 0; i < pointerCount; i++) {
                if (i != motionEvent.getActionIndex()) {
                    float x = motionEvent.getX(i) + f;
                    f2 = motionEvent.getY(i) + f2;
                    f = x;
                }
            }
            return new Pair(Float.valueOf(f / (motionEvent.getPointerCount() - 1)), Float.valueOf(f2 / (motionEvent.getPointerCount() - 1)));
        }
        z01 d0 = a21.d0(0, motionEvent.getPointerCount());
        ArrayList arrayList = new ArrayList(ws.T(d0));
        Iterator it = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                break;
            }
            arrayList.add(Float.valueOf(motionEvent.getX(y01Var.nextInt())));
        }
        float c0 = (float) us.c0(arrayList);
        z01 d02 = a21.d0(0, motionEvent.getPointerCount());
        ArrayList arrayList2 = new ArrayList(ws.T(d02));
        Iterator it2 = d02.iterator();
        while (true) {
            y01 y01Var2 = (y01) it2;
            if (!y01Var2.j) {
                return new Pair(Float.valueOf(c0), Float.valueOf((float) us.c0(arrayList2)));
            }
            arrayList2.add(Float.valueOf(motionEvent.getY(y01Var2.nextInt())));
        }
    }

    @Override // defpackage.ut0
    public final void A() {
        this.a0 = 0;
    }

    @Override // defpackage.ut0
    public final void B() {
        this.Z.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final void C() {
        super.C();
        this.R = 500L;
        this.T = this.S;
        this.U = 1;
        this.E = true;
    }

    @Override // defpackage.ut0
    public final void g(MotionEvent motionEvent) {
        this.Y = SystemClock.uptimeMillis();
        super.g(motionEvent);
    }

    @Override // defpackage.ut0
    public final void h(int i, int i2) {
        this.Y = SystemClock.uptimeMillis();
        super.h(i, i2);
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (K(motionEvent2)) {
            return;
        }
        if (this.h == 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            this.Y = uptimeMillis;
            this.X = uptimeMillis;
            d();
            Pair M = M(motionEvent2, false);
            float floatValue = ((Number) M.h).floatValue();
            float floatValue2 = ((Number) M.i).floatValue();
            this.V = floatValue;
            this.W = floatValue2;
            this.a0++;
        }
        if (motionEvent2.getActionMasked() == 5) {
            this.a0++;
            Pair M2 = M(motionEvent2, false);
            float floatValue3 = ((Number) M2.h).floatValue();
            float floatValue4 = ((Number) M2.i).floatValue();
            this.V = floatValue3;
            this.W = floatValue4;
            if (this.a0 > this.U) {
                m();
                this.a0 = 0;
            }
        }
        int i = this.h;
        Handler handler = this.Z;
        if (i == 2 && this.a0 == this.U && (motionEvent2.getActionMasked() == 0 || motionEvent2.getActionMasked() == 5 || motionEvent2.getActionMasked() == 11)) {
            handler.removeCallbacksAndMessages(null);
            long j = this.R;
            if (j > 0) {
                handler.postDelayed(new x4(27, this), j);
            } else if (j == 0) {
                a(false);
            }
        }
        if (motionEvent2.getActionMasked() == 1 || motionEvent2.getActionMasked() == 12) {
            this.a0--;
            handler.removeCallbacksAndMessages(null);
            if (this.h == 4) {
                k();
                return;
            } else {
                m();
                return;
            }
        }
        if (motionEvent2.getActionMasked() == 6) {
            int i2 = this.a0 - 1;
            this.a0 = i2;
            if (i2 < this.U && this.h != 4) {
                m();
                this.a0 = 0;
                return;
            }
            Pair M3 = M(motionEvent2, true);
            float floatValue5 = ((Number) M3.h).floatValue();
            float floatValue6 = ((Number) M3.i).floatValue();
            this.V = floatValue5;
            this.W = floatValue6;
            return;
        }
        Pair M4 = M(motionEvent2, false);
        float floatValue7 = ((Number) M4.h).floatValue();
        float floatValue8 = ((Number) M4.i).floatValue();
        float f = floatValue7 - this.V;
        float f2 = floatValue8 - this.W;
        float f3 = (f2 * f2) + (f * f);
        float f4 = this.T;
        if (f3 > f4 * f4) {
            if (this.h == 4) {
                e();
            } else {
                m();
            }
        }
    }
}
