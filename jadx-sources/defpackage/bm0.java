package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bm0 extends ut0 {
    public static final double Z = Math.cos(Math.toRadians(30.0d / 2.0d));
    public static final double a0 = Math.cos(Math.toRadians(60.0d / 2.0d));
    public int W;
    public VelocityTracker Y;
    public int R = 1;
    public int S = 1;
    public final long T = 800;
    public final long U = 2000;
    public final Handler V = new Handler(Looper.getMainLooper());
    public final x4 X = new x4(21, this);

    public static final boolean N(bm0 bm0Var, jb3 jb3Var, int i, double d) {
        jb3 jb3Var2;
        if ((bm0Var.S & i) != i) {
            return false;
        }
        jb3 jb3Var3 = jb3.d;
        switch (i) {
            case 1:
                jb3Var2 = jb3.e;
                break;
            case 2:
                jb3Var2 = jb3.d;
                break;
            case 3:
            case BinaryTag.MAP /* 7 */:
            default:
                jb3Var2 = jb3.l;
                break;
            case 4:
                jb3Var2 = jb3.f;
                break;
            case BinaryTag.DOUBLE /* 5 */:
                jb3Var2 = jb3.h;
                break;
            case BinaryTag.LIST /* 6 */:
                jb3Var2 = jb3.j;
                break;
            case 8:
                jb3Var2 = jb3.g;
                break;
            case 9:
                jb3Var2 = jb3.i;
                break;
            case 10:
                jb3Var2 = jb3.k;
                break;
        }
        jb3Var2.getClass();
        return (jb3Var.b * jb3Var2.b) + (jb3Var.a * jb3Var2.a) > d;
    }

    @Override // defpackage.ut0
    public final void A() {
        VelocityTracker velocityTracker = this.Y;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.Y = null;
        this.V.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final void C() {
        super.C();
        this.R = 1;
        this.S = 1;
    }

    public final boolean M(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        VelocityTracker velocityTracker = this.Y;
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
        jb3 jb3Var = jb3.d;
        VelocityTracker velocityTracker2 = this.Y;
        velocityTracker2.getClass();
        velocityTracker2.computeCurrentVelocity(WorkletsWebSocket.CLOSE_NORMAL);
        jb3 jb3Var2 = new jb3(velocityTracker2.getXVelocity(), velocityTracker2.getYVelocity());
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(Boolean.valueOf(N(this, jb3Var2, numArr[i].intValue(), Z)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(Boolean.valueOf(N(this, jb3Var2, numArr2[i2].intValue(), a0)));
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue()) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (((Boolean) it2.next()).booleanValue()) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        boolean z3 = z | z2;
        boolean z4 = jb3Var2.c > ((double) this.U);
        if (this.W != this.R || !z3 || !z4) {
            return false;
        }
        this.V.removeCallbacksAndMessages(null);
        a(false);
        return true;
    }

    @Override // defpackage.ut0
    public final void a(boolean z) {
        super.a(z);
        k();
    }

    @Override // defpackage.ut0
    public final void v() {
        this.V.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (K(motionEvent2)) {
            return;
        }
        int i = this.h;
        if (i == 0) {
            this.Y = VelocityTracker.obtain();
            d();
            this.W = 1;
            Handler handler = this.V;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(this.X, this.T);
        }
        if (i == 2) {
            M(motionEvent2);
            if (motionEvent2.getPointerCount() > this.W) {
                this.W = motionEvent2.getPointerCount();
            }
            if (motionEvent2.getActionMasked() != 1 || M(motionEvent2)) {
                return;
            }
            m();
        }
    }
}
