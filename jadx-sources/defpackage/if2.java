package defpackage;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class if2 implements Runnable {
    public int h;
    public int i;
    public OverScroller j;
    public Interpolator k;
    public boolean l;
    public boolean m;
    public final /* synthetic */ RecyclerView n;

    public if2(RecyclerView recyclerView) {
        this.n = recyclerView;
        le2 le2Var = RecyclerView.F0;
        this.k = le2Var;
        this.l = false;
        this.m = false;
        this.j = new OverScroller(recyclerView.getContext(), le2Var);
    }

    public final void a() {
        if (this.l) {
            this.m = true;
            return;
        }
        RecyclerView recyclerView = this.n;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = tc3.a;
        recyclerView.postOnAnimation(this);
    }

    public final void b(int i, int i2, int i3, Interpolator interpolator) {
        RecyclerView recyclerView = this.n;
        if (i3 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                abs = abs2;
            }
            i3 = Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.F0;
        }
        if (this.k != interpolator) {
            this.k = interpolator;
            this.j = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.i = 0;
        this.h = 0;
        recyclerView.setScrollState(2);
        this.j.startScroll(0, 0, i, i2, i4);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.n;
        int[] iArr = recyclerView.w0;
        if (recyclerView.s == null) {
            recyclerView.removeCallbacks(this);
            this.j.abortAnimation();
            return;
        }
        this.m = false;
        this.l = true;
        recyclerView.m();
        OverScroller overScroller = this.j;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.h;
            int i6 = currY - this.i;
            this.h = currX;
            this.i = currY;
            int[] iArr2 = recyclerView.w0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.r(i5, i6, 1, iArr2, null)) {
                i = i5 - iArr[0];
                i2 = i6 - iArr[1];
            } else {
                i = i5;
                i2 = i6;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(i, i2);
            }
            if (recyclerView.r != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.X(i, i2, iArr);
                i3 = iArr[0];
                i4 = iArr[1];
                i -= i3;
                i2 -= i4;
                bg1 bg1Var = recyclerView.s.e;
                if (bg1Var != null && !bg1Var.d && bg1Var.e) {
                    int b = recyclerView.k0.b();
                    if (b == 0) {
                        bg1Var.i();
                    } else if (bg1Var.a >= b) {
                        bg1Var.a = b - 1;
                        bg1Var.g(i3, i4);
                    } else {
                        bg1Var.g(i3, i4);
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.u.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.w0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.s(i3, i4, i, i2, null, 1, iArr3);
            int i7 = i - iArr[0];
            int i8 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.t(i3, i4);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i7 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i8 != 0));
            bg1 bg1Var2 = recyclerView.s.e;
            if ((bg1Var2 == null || !bg1Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i9 = i7 < 0 ? -currVelocity : i7 > 0 ? currVelocity : 0;
                    if (i8 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i8 <= 0) {
                        currVelocity = 0;
                    }
                    if (i9 < 0) {
                        recyclerView.v();
                        if (recyclerView.L.isFinished()) {
                            recyclerView.L.onAbsorb(-i9);
                        }
                    } else if (i9 > 0) {
                        recyclerView.w();
                        if (recyclerView.N.isFinished()) {
                            recyclerView.N.onAbsorb(i9);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.x();
                        if (recyclerView.M.isFinished()) {
                            recyclerView.M.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.u();
                        if (recyclerView.O.isFinished()) {
                            recyclerView.O.onAbsorb(currVelocity);
                        }
                    }
                    if (i9 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = tc3.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                at0 at0Var = recyclerView.j0;
                int[] iArr4 = at0Var.c;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                at0Var.d = 0;
            } else {
                a();
                ct0 ct0Var = recyclerView.i0;
                if (ct0Var != null) {
                    ct0Var.a(recyclerView, i3, i4);
                }
            }
        }
        bg1 bg1Var3 = recyclerView.s.e;
        if (bg1Var3 != null && bg1Var3.d) {
            bg1Var3.g(0, 0);
        }
        this.l = false;
        if (!this.m) {
            recyclerView.setScrollState(0);
            recyclerView.c0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = tc3.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
