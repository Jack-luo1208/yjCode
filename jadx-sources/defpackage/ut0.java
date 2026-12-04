package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.FabricUIManager;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ut0 {
    public static MotionEvent.PointerProperties[] O;
    public static MotionEvent.PointerCoords[] P;
    public static short Q;
    public boolean A;
    public float B;
    public float C;
    public int D;
    public boolean E;
    public wt0 F;
    public tu1 G;
    public w42 H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final int[] a = new int[17];
    public int b;
    public final int[] c;
    public int d;
    public String e;
    public View f;
    public r42 g;
    public int h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;
    public int m;
    public WritableArray n;
    public WritableArray o;
    public int p;
    public int q;
    public final tt0[] r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public float[] w;
    public short x;
    public float y;
    public float z;

    public ut0() {
        int[] iArr = new int[2];
        for (int i = 0; i < 2; i++) {
            iArr[i] = 0;
        }
        this.c = iArr;
        this.l = true;
        tt0[] tt0VarArr = new tt0[17];
        for (int i2 = 0; i2 < 17; i2++) {
            tt0VarArr[i2] = null;
        }
        this.r = tt0VarArr;
        this.v = true;
        this.I = 4;
    }

    public static WritableMap f(tt0 tt0Var) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("id", tt0Var.a);
        createMap.putDouble("x", jo0.b0(tt0Var.b));
        createMap.putDouble("y", jo0.b0(tt0Var.c));
        createMap.putDouble("absoluteX", jo0.b0(tt0Var.d));
        createMap.putDouble("absoluteY", jo0.b0(tt0Var.e));
        return createMap;
    }

    public void A() {
    }

    public void B() {
    }

    public void C() {
        this.e = null;
        this.s = false;
        this.A = false;
        this.E = false;
        E(true);
        this.w = null;
        this.J = 0;
        this.t = false;
        this.u = false;
        this.v = true;
    }

    public void D() {
    }

    public final void E(boolean z) {
        if (this.f != null && this.l != z) {
            UiThreadUtil.runOnUiThread(new rt0(0, this));
        }
        this.l = z;
    }

    public final void F(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.w == null) {
            this.w = new float[6];
        }
        float[] fArr = this.w;
        fArr.getClass();
        fArr[0] = f;
        float[] fArr2 = this.w;
        fArr2.getClass();
        fArr2[1] = f2;
        float[] fArr3 = this.w;
        fArr3.getClass();
        fArr3[2] = f3;
        float[] fArr4 = this.w;
        fArr4.getClass();
        fArr4[3] = f4;
        float[] fArr5 = this.w;
        fArr5.getClass();
        fArr5[4] = f5;
        float[] fArr6 = this.w;
        fArr6.getClass();
        fArr6[5] = f6;
    }

    public boolean G(ut0 ut0Var) {
        ut0Var.getClass();
        if (ut0Var != this && this.H != null) {
            if (ut0Var instanceof uq1) {
                return !((uq1) ut0Var).M(this);
            }
            if (ut0Var instanceof a52) {
                return true;
            }
        }
        return false;
    }

    public boolean H(List list) {
        return true;
    }

    public boolean I(ut0 ut0Var) {
        int[] iArr;
        ut0Var.getClass();
        if (ut0Var == this) {
            return true;
        }
        w42 w42Var = this.H;
        if (w42Var != null && (iArr = (int[]) w42Var.b.get(this.d)) != null) {
            for (int i : iArr) {
                if (i == ut0Var.d) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean J(ut0 ut0Var) {
        w42 w42Var;
        int[] iArr;
        ut0Var.getClass();
        if (ut0Var != this && (w42Var = this.H) != null && (iArr = (int[]) w42Var.c.get(this.d)) != null) {
            for (int i : iArr) {
                if (i == ut0Var.d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean K(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getToolType(0) == 3) {
            if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 6 && motionEvent.getActionMasked() != 5) {
                if (motionEvent.getActionMasked() != 2) {
                    int actionButton = motionEvent.getActionButton();
                    int i = this.J;
                    if (i != 0) {
                    }
                }
                if (motionEvent.getActionMasked() == 2) {
                    int buttonState = motionEvent.getButtonState();
                    int i2 = this.J;
                    if (i2 != 0 ? (i2 & buttonState) == 0 : buttonState != 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void L(int i) {
        int[] iArr;
        if (s(i)) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            iArr = this.a;
            if (i2 >= i3) {
                break;
            }
            int i4 = 0;
            while (i4 < iArr.length && iArr[i4] != i2) {
                i4++;
            }
            if (i4 == iArr.length) {
                break;
            } else {
                i2++;
            }
        }
        iArr[i] = i2;
        this.b++;
    }

    public void a(boolean z) {
        if (!this.A || z) {
            int i = this.h;
            if (i == 0 || i == 2) {
                u(4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.MotionEvent b(android.view.MotionEvent r30) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut0.b(android.view.MotionEvent):android.view.MotionEvent");
    }

    public final void c(tt0 tt0Var) {
        if (this.n == null) {
            this.n = Arguments.createArray();
        }
        WritableArray writableArray = this.n;
        writableArray.getClass();
        writableArray.pushMap(f(tt0Var));
    }

    public final void d() {
        if (this.h == 0) {
            u(2);
        }
    }

    public final void e() {
        int i = this.h;
        if (i == 4 || i == 0 || i == 2 || this.M) {
            v();
            u(3);
        }
    }

    public void g(MotionEvent motionEvent) {
        tx2 tx2Var;
        tu1 tu1Var = this.G;
        if (tu1Var != null) {
            u42 u42Var = (u42) tu1Var;
            if (this.d < 0 || this.h != 4) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= 9) {
                    tx2Var = null;
                    break;
                }
                tx2Var = v42.a[i];
                if (tx2Var.G().equals(getClass())) {
                    break;
                } else {
                    i++;
                }
            }
            if (tx2Var == null) {
                return;
            }
            int i2 = this.m;
            se0 se0Var = se0.h;
            se0 se0Var2 = se0.j;
            switch (i2) {
                case 1:
                    my1 my1Var = t42.i;
                    u42Var.b(ij.E(this, i2, tx2Var.v(this), se0Var));
                    break;
                case 2:
                    my1 my1Var2 = t42.i;
                    t42 E = ij.E(this, i2, tx2Var.v(this), se0Var2);
                    UIManager E2 = a21.E(u42Var.a);
                    E2.getClass();
                    ((FabricUIManager) E2).getEventDispatcher().a(E);
                    break;
                case 3:
                    my1 my1Var3 = t42.i;
                    u42Var.a("onGestureHandlerEvent", ij.h(tx2Var.v(this)));
                    break;
                case 4:
                    my1 my1Var4 = t42.i;
                    u42Var.a("onGestureHandlerEvent", ij.h(tx2Var.v(this)));
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                case BinaryTag.LIST /* 6 */:
                    if (this.t) {
                        se0Var = se0Var2;
                    } else if (this.u) {
                        se0Var = se0.i;
                    }
                    my1 my1Var5 = t42.i;
                    t42 E3 = ij.E(this, i2, tx2Var.v(this), se0Var);
                    r42 r42Var = this.g;
                    if (r42Var != null) {
                        r42Var.u(E3);
                        break;
                    }
                    break;
            }
        }
    }

    public void h(int i, int i2) {
        tx2 tx2Var;
        tu1 tu1Var = this.G;
        if (tu1Var != null) {
            u42 u42Var = (u42) tu1Var;
            if (this.d < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= 9) {
                    tx2Var = null;
                    break;
                }
                tx2Var = v42.a[i3];
                if (tx2Var.G().equals(getClass())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (tx2Var == null) {
                return;
            }
            int i4 = this.m;
            se0 se0Var = se0.h;
            switch (i4) {
                case 1:
                    my1 my1Var = e52.j;
                    u42Var.b(n20.Q(this, i, i2, i4, tx2Var.v(this), se0Var));
                    break;
                case 2:
                case 3:
                    my1 my1Var2 = e52.j;
                    u42Var.a("onGestureHandlerStateChange", n20.t(tx2Var.v(this), i, i2));
                    break;
                case 4:
                    my1 my1Var3 = e52.j;
                    u42Var.a("onGestureHandlerStateChange", n20.t(tx2Var.v(this), i, i2));
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                case BinaryTag.LIST /* 6 */:
                    if (this.u) {
                        se0Var = se0.i;
                    }
                    my1 my1Var4 = e52.j;
                    e52 Q2 = n20.Q(this, i, i2, i4, tx2Var.v(this), se0Var);
                    r42 r42Var = this.g;
                    if (r42Var != null) {
                        r42Var.u(Q2);
                        break;
                    }
                    break;
            }
        }
    }

    public final void i() {
        tu1 tu1Var;
        if (this.n == null || (tu1Var = this.G) == null) {
            return;
        }
        u42 u42Var = (u42) tu1Var;
        if (this.d < 0) {
            return;
        }
        int i = this.h;
        if (i == 2 || i == 4 || i == 0 || this.f != null) {
            int i2 = this.m;
            se0 se0Var = se0.h;
            if (i2 == 1) {
                my1 my1Var = f52.i;
                u42Var.b(jo0.E(this, i2, se0Var));
                return;
            }
            if (i2 == 4) {
                my1 my1Var2 = f52.i;
                u42Var.a("onGestureHandlerEvent", jo0.i(this));
                return;
            }
            if (i2 == 5 || i2 == 6) {
                if (this.u) {
                    se0Var = se0.i;
                }
                my1 my1Var3 = f52.i;
                f52 E = jo0.E(this, i2, se0Var);
                r42 r42Var = this.g;
                if (r42Var != null) {
                    r42Var.u(E);
                }
            }
        }
    }

    public final void j(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.n = null;
        this.p = 2;
        float rawX = motionEvent2.getRawX() - motionEvent2.getX();
        float rawY = motionEvent2.getRawY() - motionEvent2.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i = 0;
        for (int i2 = 0; i2 < pointerCount; i2++) {
            tt0 tt0Var = this.r[motionEvent.getPointerId(i2)];
            if (tt0Var != null && (tt0Var.b != motionEvent.getX(i2) || tt0Var.c != motionEvent.getY(i2))) {
                tt0Var.b = motionEvent.getX(i2);
                tt0Var.c = motionEvent.getY(i2);
                float x = motionEvent2.getX(i2) + rawX;
                int[] iArr = this.c;
                tt0Var.d = x - iArr[0];
                tt0Var.e = (motionEvent2.getY(i2) + rawY) - iArr[1];
                c(tt0Var);
                i++;
            }
        }
        if (i > 0) {
            l();
            i();
        }
    }

    public final void k() {
        int i = this.h;
        if (i == 2 || i == 4) {
            u(5);
        }
    }

    public final void l() {
        this.o = null;
        for (tt0 tt0Var : this.r) {
            if (tt0Var != null) {
                if (this.o == null) {
                    this.o = Arguments.createArray();
                }
                WritableArray writableArray = this.o;
                writableArray.getClass();
                writableArray.pushMap(f(tt0Var));
            }
        }
    }

    public final void m() {
        int i = this.h;
        if (i == 4 || i == 0 || i == 2) {
            w();
            u(1);
        }
    }

    public final View n() {
        View view = this.f;
        if (!(view instanceof r42)) {
            return view;
        }
        r42 r42Var = (r42) view;
        return r42Var.getChildCount() == 1 ? r42Var.getChildAt(0) : view;
    }

    public final float o() {
        return (this.y + this.B) - this.c[0];
    }

    public final float p() {
        return (this.z + this.C) - this.c[1];
    }

    public final View q() {
        int i = this.m;
        if (i == 5 || i == 6) {
            r42 r42Var = this.g;
            r42Var.getClass();
            return r42Var;
        }
        View view = this.f;
        view.getClass();
        return view;
    }

    public boolean r() {
        return false;
    }

    public final boolean s(int i) {
        return this.a[i] != -1;
    }

    public final boolean t(View view, float f, float f2) {
        float f3;
        view.getClass();
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = this.w;
        if (fArr != null) {
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = fArr[2];
            float f7 = fArr[3];
            float f8 = !Float.isNaN(f4) ? 0.0f - f4 : 0.0f;
            r3 = Float.isNaN(f5) ? 0.0f : 0.0f - f5;
            if (!Float.isNaN(f6)) {
                width += f6;
            }
            if (!Float.isNaN(f7)) {
                height += f7;
            }
            float f9 = fArr[4];
            float f10 = fArr[5];
            if (!Float.isNaN(f9)) {
                if (Float.isNaN(f4)) {
                    f8 = width - f9;
                } else if (Float.isNaN(f6)) {
                    width = f9 + f8;
                }
            }
            if (!Float.isNaN(f10)) {
                if (Float.isNaN(f5)) {
                    r3 = height - f10;
                } else if (Float.isNaN(f7)) {
                    height = f10 + r3;
                }
            }
            f3 = r3;
            r3 = f8;
        } else {
            f3 = 0.0f;
        }
        return r3 <= f && f <= width && f3 <= f2 && f2 <= height;
    }

    public final String toString() {
        String str = this.e;
        if (str == null) {
            View view = this.f;
            str = view != null ? view.getClass().getSimpleName() : null;
        }
        return getClass().getSimpleName() + "@[" + this.d + "]:" + str;
    }

    public final void u(int i) {
        b52 b52Var;
        wt0 wt0Var;
        UiThreadUtil.assertOnUiThread();
        if (this.h == i) {
            return;
        }
        if (this.q > 0 && (i == 3 || i == 1 || i == 5)) {
            this.p = 4;
            this.n = null;
            l();
            tt0[] tt0VarArr = this.r;
            for (tt0 tt0Var : tt0VarArr) {
                if (tt0Var != null) {
                    c(tt0Var);
                }
            }
            this.q = 0;
            mc.k0(tt0VarArr, 0, tt0VarArr.length);
            i();
            int i2 = this.h;
            if (i2 == 3 || i2 == 1 || i2 == 5) {
                return;
            }
        }
        int i3 = this.h;
        this.h = i;
        if (i == 4) {
            short s = Q;
            Q = (short) (s + 1);
            this.x = s;
        }
        r42 r42Var = this.g;
        if (r42Var == null && this.F == null) {
            w82.r("Manually handled gesture had not been assigned to any detector");
            return;
        }
        if (this.F == null && r42Var != null) {
            c52 c52Var = null;
            for (ViewParent parent = r42Var.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof c52) {
                    c52Var = (c52) parent;
                    if (c52Var.E) {
                        break;
                    }
                }
            }
            if (c52Var != null && (b52Var = c52Var.G) != null && (wt0Var = b52Var.c) != null) {
                PointF pointF = wt0.q;
                wt0Var.i(this, null, -1);
            }
        }
        wt0 wt0Var2 = this.F;
        wt0Var2.getClass();
        wt0Var2.m++;
        if (this.M && (i == 3 || i == 1)) {
            this.M = false;
        }
        if (i == 3 || i == 1 || i == 5) {
            for (ut0 ut0Var : us.G0(wt0Var2.g)) {
                PointF pointF2 = wt0.q;
                if (ms1.j(ut0Var, this) && wt0Var2.k.contains(Integer.valueOf(ut0Var.d))) {
                    if (i == 5) {
                        ut0Var.e();
                        if (ut0Var.h == 5) {
                            ut0Var.h(3, 2);
                        }
                        ut0Var.M = false;
                    } else {
                        wt0Var2.q(ut0Var);
                    }
                }
            }
            wt0Var2.b();
        }
        if (i == 4) {
            wt0Var2.q(this);
        } else if (i3 == 4 || i3 == 5) {
            if (this.L) {
                h(i, i3);
            } else if (i == 3 || i == 1) {
                h(i, 2);
            }
        } else if (i3 != 0 || i != 3) {
            h(i, i3);
        }
        wt0Var2.m--;
        wt0Var2.k();
        B();
    }

    public void v() {
    }

    public void w() {
    }

    public abstract void x(MotionEvent motionEvent, MotionEvent motionEvent2);

    public void y(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
    }

    public void z() {
    }
}
