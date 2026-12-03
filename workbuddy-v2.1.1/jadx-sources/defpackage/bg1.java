package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class bg1 {
    public int a = -1;
    public RecyclerView b;
    public ve2 c;
    public boolean d;
    public boolean e;
    public View f;
    public final ef2 g;
    public boolean h;
    public final LinearInterpolator i;
    public final DecelerateInterpolator j;
    public PointF k;
    public final DisplayMetrics l;
    public boolean m;
    public float n;
    public int o;
    public int p;

    public bg1(Context context) {
        ef2 ef2Var = new ef2();
        ef2Var.d = -1;
        ef2Var.f = false;
        ef2Var.g = 0;
        ef2Var.a = 0;
        ef2Var.b = 0;
        ef2Var.c = Integer.MIN_VALUE;
        ef2Var.e = null;
        this.g = ef2Var;
        this.i = new LinearInterpolator();
        this.j = new DecelerateInterpolator();
        this.m = false;
        this.o = 0;
        this.p = 0;
        this.l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            ya.i("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int b(View view, int i) {
        ve2 ve2Var = this.c;
        if (ve2Var == null || !ve2Var.d()) {
            return 0;
        }
        we2 we2Var = (we2) view.getLayoutParams();
        return a((view.getLeft() - ((we2) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) we2Var).leftMargin, view.getRight() + ((we2) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) we2Var).rightMargin, ve2Var.E(), ve2Var.n - ve2Var.F(), i);
    }

    public int c(View view, int i) {
        ve2 ve2Var = this.c;
        if (ve2Var == null || !ve2Var.e()) {
            return 0;
        }
        we2 we2Var = (we2) view.getLayoutParams();
        return a((view.getTop() - ((we2) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) we2Var).topMargin, view.getBottom() + ((we2) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) we2Var).bottomMargin, ve2Var.G(), ve2Var.o - ve2Var.D(), i);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i) {
        float abs = Math.abs(i);
        if (!this.m) {
            this.n = d(this.l);
            this.m = true;
        }
        return (int) Math.ceil(abs * this.n);
    }

    public PointF f(int i) {
        Object obj = this.c;
        if (obj instanceof ff2) {
            return ((ff2) obj).a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ff2.class.getCanonicalName());
        return null;
    }

    public final void g(int i, int i2) {
        PointF f;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            i();
        }
        if (this.d && this.f == null && this.c != null && (f = f(this.a)) != null) {
            float f2 = f.x;
            if (f2 != 0.0f || f.y != 0.0f) {
                recyclerView.X((int) Math.signum(f2), (int) Math.signum(f.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        ef2 ef2Var = this.g;
        if (view != null) {
            this.b.getClass();
            jf2 I = RecyclerView.I(view);
            if ((I != null ? I.b() : -1) == this.a) {
                View view2 = this.f;
                gf2 gf2Var = recyclerView.k0;
                h(view2, ef2Var);
                ef2Var.a(recyclerView);
                i();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            gf2 gf2Var2 = recyclerView.k0;
            if (this.b.s.v() == 0) {
                i();
            } else {
                int i3 = this.o;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.o = i4;
                int i5 = this.p;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.p = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF f3 = f(this.a);
                    if (f3 != null) {
                        if (f3.x != 0.0f || f3.y != 0.0f) {
                            float f4 = f3.y;
                            float sqrt = (float) Math.sqrt((f4 * f4) + (r10 * r10));
                            float f5 = f3.x / sqrt;
                            f3.x = f5;
                            float f6 = f3.y / sqrt;
                            f3.y = f6;
                            this.k = f3;
                            this.o = (int) (f5 * 10000.0f);
                            this.p = (int) (f6 * 10000.0f);
                            int e = e(10000);
                            ef2Var.a = (int) (this.o * 1.2f);
                            ef2Var.b = (int) (this.p * 1.2f);
                            ef2Var.c = (int) (e * 1.2f);
                            ef2Var.e = this.i;
                            ef2Var.f = true;
                        }
                    }
                    ef2Var.d = this.a;
                    i();
                }
            }
            boolean z = ef2Var.d >= 0;
            ef2Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.h0.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(android.view.View r7, defpackage.ef2 r8) {
        /*
            r6 = this;
            android.graphics.PointF r0 = r6.k
            r1 = 0
            r2 = -1
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L15
            float r0 = r0.x
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto Lf
            goto L15
        Lf:
            if (r0 <= 0) goto L13
            r0 = r3
            goto L16
        L13:
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            int r0 = r6.b(r7, r0)
            android.graphics.PointF r5 = r6.k
            if (r5 == 0) goto L2a
            float r5 = r5.y
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L25
            goto L2a
        L25:
            if (r4 <= 0) goto L29
            r1 = r3
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r7 = r6.c(r7, r1)
            int r1 = r0 * r0
            int r2 = r7 * r7
            int r2 = r2 + r1
            double r1 = (double) r2
            double r1 = java.lang.Math.sqrt(r1)
            int r1 = (int) r1
            int r1 = r6.e(r1)
            double r1 = (double) r1
            r4 = 4599717252057688074(0x3fd57a786c22680a, double:0.3356)
            double r1 = r1 / r4
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            if (r1 <= 0) goto L59
            int r0 = -r0
            int r7 = -r7
            r8.a = r0
            r8.b = r7
            r8.c = r1
            android.view.animation.DecelerateInterpolator r6 = r6.j
            r8.e = r6
            r8.f = r3
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg1.h(android.view.View, ef2):void");
    }

    public final void i() {
        if (this.e) {
            this.e = false;
            this.p = 0;
            this.o = 0;
            this.k = null;
            this.b.k0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            ve2 ve2Var = this.c;
            if (ve2Var.e == this) {
                ve2Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }
}
