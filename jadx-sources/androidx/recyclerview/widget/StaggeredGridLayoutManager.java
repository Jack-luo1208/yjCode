package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.a5;
import defpackage.at0;
import defpackage.bf2;
import defpackage.bg1;
import defpackage.ff2;
import defpackage.gf2;
import defpackage.od1;
import defpackage.pf;
import defpackage.pw2;
import defpackage.qs2;
import defpackage.qw2;
import defpackage.sw2;
import defpackage.tc3;
import defpackage.ue2;
import defpackage.ve2;
import defpackage.we2;
import defpackage.wi1;
import defpackage.wu1;
import defpackage.ya;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends ve2 implements ff2 {
    public final qs2 B;
    public final int C;
    public boolean D;
    public boolean E;
    public sw2 F;
    public final Rect G;
    public final pw2 H;
    public final boolean I;
    public int[] J;
    public final a5 K;
    public final int p;
    public final wi1[] q;
    public final pf r;
    public final pf s;
    public final int t;
    public int u;
    public final od1 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        qs2 qs2Var = new qs2();
        this.B = qs2Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new pw2(this);
        this.I = true;
        this.K = new a5(20, this);
        ue2 I = ve2.I(context, attributeSet, i, i2);
        int i3 = I.a;
        if (i3 != 0 && i3 != 1) {
            ya.i("invalid orientation.");
            throw null;
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            pf pfVar = this.r;
            this.r = this.s;
            this.s = pfVar;
            m0();
        }
        int i4 = I.b;
        c(null);
        if (i4 != this.p) {
            qs2Var.b();
            m0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new wi1[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new wi1(this, i5);
            }
            m0();
        }
        boolean z = I.c;
        c(null);
        sw2 sw2Var = this.F;
        if (sw2Var != null && sw2Var.o != z) {
            sw2Var.o = z;
        }
        this.w = z;
        m0();
        od1 od1Var = new od1();
        od1Var.a = true;
        od1Var.f = 0;
        od1Var.g = 0;
        this.v = od1Var;
        this.r = pf.e(this, this.t);
        this.s = pf.e(this, 1 - this.t);
    }

    public static int b1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // defpackage.ve2
    public final boolean A0() {
        return this.F == null;
    }

    public final boolean B0() {
        int I0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                I0 = J0();
                I0();
            } else {
                I0 = I0();
                J0();
            }
            if (I0 == 0 && N0() != null) {
                this.B.b();
                this.f = true;
                m0();
                return true;
            }
        }
        return false;
    }

    public final int C0(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return wu1.k(gf2Var, this.r, F0(z), E0(z), this, this.I, this.x);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0270, code lost:
    
        T0(r1, r7);
     */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int D0(defpackage.bf2 r25, defpackage.od1 r26, defpackage.gf2 r27) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.D0(bf2, od1, gf2):int");
    }

    public final View E0(boolean z) {
        pf pfVar = this.r;
        int o = pfVar.o();
        int k = pfVar.k();
        View view = null;
        for (int v = v() - 1; v >= 0; v--) {
            View u = u(v);
            int i = pfVar.i(u);
            int f = pfVar.f(u);
            if (f > o && i < k) {
                if (f <= k || !z) {
                    return u;
                }
                if (view == null) {
                    view = u;
                }
            }
        }
        return view;
    }

    public final View F0(boolean z) {
        pf pfVar = this.r;
        int o = pfVar.o();
        int k = pfVar.k();
        int v = v();
        View view = null;
        for (int i = 0; i < v; i++) {
            View u = u(i);
            int i2 = pfVar.i(u);
            if (pfVar.f(u) > o && i2 < k) {
                if (i2 >= o || !z) {
                    return u;
                }
                if (view == null) {
                    view = u;
                }
            }
        }
        return view;
    }

    public final void G0(bf2 bf2Var, gf2 gf2Var, boolean z) {
        int k;
        int K0 = K0(Integer.MIN_VALUE);
        if (K0 != Integer.MIN_VALUE && (k = this.r.k() - K0) > 0) {
            int i = k - (-X0(-k, bf2Var, gf2Var));
            if (!z || i <= 0) {
                return;
            }
            this.r.s(i);
        }
    }

    public final void H0(bf2 bf2Var, gf2 gf2Var, boolean z) {
        int o;
        int L0 = L0(Integer.MAX_VALUE);
        if (L0 != Integer.MAX_VALUE && (o = L0 - this.r.o()) > 0) {
            int X0 = o - X0(o, bf2Var, gf2Var);
            if (!z || X0 <= 0) {
                return;
            }
            this.r.s(-X0);
        }
    }

    public final int I0() {
        if (v() == 0) {
            return 0;
        }
        return ve2.H(u(0));
    }

    public final int J0() {
        int v = v();
        if (v == 0) {
            return 0;
        }
        return ve2.H(u(v - 1));
    }

    public final int K0(int i) {
        int g = this.q[0].g(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int g2 = this.q[i2].g(i);
            if (g2 > g) {
                g = g2;
            }
        }
        return g;
    }

    @Override // defpackage.ve2
    public final boolean L() {
        return this.C != 0;
    }

    public final int L0(int i) {
        int i2 = this.q[0].i(i);
        for (int i3 = 1; i3 < this.p; i3++) {
            int i4 = this.q[i3].i(i);
            if (i4 < i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M0(int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.M0(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View N0() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.N0():android.view.View");
    }

    @Override // defpackage.ve2
    public final void O(int i) {
        super.O(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            wi1 wi1Var = this.q[i2];
            int i3 = wi1Var.b;
            if (i3 != Integer.MIN_VALUE) {
                wi1Var.b = i3 + i;
            }
            int i4 = wi1Var.c;
            if (i4 != Integer.MIN_VALUE) {
                wi1Var.c = i4 + i;
            }
        }
    }

    public final boolean O0() {
        return C() == 1;
    }

    @Override // defpackage.ve2
    public final void P(int i) {
        super.P(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            wi1 wi1Var = this.q[i2];
            int i3 = wi1Var.b;
            if (i3 != Integer.MIN_VALUE) {
                wi1Var.b = i3 + i;
            }
            int i4 = wi1Var.c;
            if (i4 != Integer.MIN_VALUE) {
                wi1Var.c = i4 + i;
            }
        }
    }

    public final void P0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        qw2 qw2Var = (qw2) view.getLayoutParams();
        int b1 = b1(i, ((ViewGroup.MarginLayoutParams) qw2Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) qw2Var).rightMargin + rect.right);
        int b12 = b1(i2, ((ViewGroup.MarginLayoutParams) qw2Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) qw2Var).bottomMargin + rect.bottom);
        if (v0(view, b1, b12, qw2Var)) {
            view.measure(b1, b12);
        }
    }

    @Override // defpackage.ve2
    public final void Q() {
        this.B.b();
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x018b, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0187, code lost:
    
        if ((r4 < I0()) != r17.x) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0179, code lost:
    
        if (r17.x != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0189, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0(defpackage.bf2 r18, defpackage.gf2 r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Q0(bf2, gf2, boolean):void");
    }

    public final boolean R0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == O0();
    }

    @Override // defpackage.ve2
    public final void S(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final void S0(int i, gf2 gf2Var) {
        int I0;
        int i2;
        if (i > 0) {
            I0 = J0();
            i2 = 1;
        } else {
            I0 = I0();
            i2 = -1;
        }
        od1 od1Var = this.v;
        od1Var.a = true;
        Z0(I0, gf2Var);
        Y0(i2);
        od1Var.c = I0 + od1Var.d;
        od1Var.b = Math.abs(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x004d, code lost:
    
        if (r0 == 1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0051, code lost:
    
        if (r0 == 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x005b, code lost:
    
        if (O0() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0065, code lost:
    
        if (O0() == false) goto L34;
     */
    @Override // defpackage.ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View T(android.view.View r9, int r10, defpackage.bf2 r11, defpackage.gf2 r12) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.T(android.view.View, int, bf2, gf2):android.view.View");
    }

    public final void T0(bf2 bf2Var, od1 od1Var) {
        if (!od1Var.a || od1Var.i) {
            return;
        }
        int i = od1Var.b;
        int i2 = od1Var.e;
        if (i == 0) {
            if (i2 == -1) {
                U0(bf2Var, od1Var.g);
                return;
            } else {
                V0(bf2Var, od1Var.f);
                return;
            }
        }
        int i3 = this.p;
        wi1[] wi1VarArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = od1Var.f;
            int i6 = wi1VarArr[0].i(i5);
            while (i4 < i3) {
                int i7 = wi1VarArr[i4].i(i5);
                if (i7 > i6) {
                    i6 = i7;
                }
                i4++;
            }
            int i8 = i5 - i6;
            int i9 = od1Var.g;
            if (i8 >= 0) {
                i9 -= Math.min(i8, od1Var.b);
            }
            U0(bf2Var, i9);
            return;
        }
        int i10 = od1Var.g;
        int g = wi1VarArr[0].g(i10);
        while (i4 < i3) {
            int g2 = wi1VarArr[i4].g(i10);
            if (g2 < g) {
                g = g2;
            }
            i4++;
        }
        int i11 = g - od1Var.g;
        int i12 = od1Var.f;
        if (i11 >= 0) {
            i12 += Math.min(i11, od1Var.b);
        }
        V0(bf2Var, i12);
    }

    @Override // defpackage.ve2
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            View F0 = F0(false);
            View E0 = E0(false);
            if (F0 == null || E0 == null) {
                return;
            }
            int H = ve2.H(F0);
            int H2 = ve2.H(E0);
            if (H < H2) {
                accessibilityEvent.setFromIndex(H);
                accessibilityEvent.setToIndex(H2);
            } else {
                accessibilityEvent.setFromIndex(H2);
                accessibilityEvent.setToIndex(H);
            }
        }
    }

    public final void U0(bf2 bf2Var, int i) {
        for (int v = v() - 1; v >= 0; v--) {
            View u = u(v);
            pf pfVar = this.r;
            if (pfVar.i(u) < i || pfVar.r(u) < i) {
                return;
            }
            qw2 qw2Var = (qw2) u.getLayoutParams();
            qw2Var.getClass();
            if (((ArrayList) qw2Var.e.f).size() == 1) {
                return;
            }
            wi1 wi1Var = qw2Var.e;
            ArrayList arrayList = (ArrayList) wi1Var.f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            qw2 qw2Var2 = (qw2) view.getLayoutParams();
            qw2Var2.e = null;
            if (qw2Var2.a.h() || qw2Var2.a.k()) {
                wi1Var.d -= ((StaggeredGridLayoutManager) wi1Var.g).r.g(view);
            }
            if (size == 1) {
                wi1Var.b = Integer.MIN_VALUE;
            }
            wi1Var.c = Integer.MIN_VALUE;
            j0(u, bf2Var);
        }
    }

    public final void V0(bf2 bf2Var, int i) {
        while (v() > 0) {
            View u = u(0);
            pf pfVar = this.r;
            if (pfVar.f(u) > i || pfVar.q(u) > i) {
                return;
            }
            qw2 qw2Var = (qw2) u.getLayoutParams();
            qw2Var.getClass();
            if (((ArrayList) qw2Var.e.f).size() == 1) {
                return;
            }
            wi1 wi1Var = qw2Var.e;
            ArrayList arrayList = (ArrayList) wi1Var.f;
            View view = (View) arrayList.remove(0);
            qw2 qw2Var2 = (qw2) view.getLayoutParams();
            qw2Var2.e = null;
            if (arrayList.size() == 0) {
                wi1Var.c = Integer.MIN_VALUE;
            }
            if (qw2Var2.a.h() || qw2Var2.a.k()) {
                wi1Var.d -= ((StaggeredGridLayoutManager) wi1Var.g).r.g(view);
            }
            wi1Var.b = Integer.MIN_VALUE;
            j0(u, bf2Var);
        }
    }

    public final void W0() {
        if (this.t == 1 || !O0()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // defpackage.ve2
    public final void X(int i, int i2) {
        M0(i, i2, 1);
    }

    public final int X0(int i, bf2 bf2Var, gf2 gf2Var) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        S0(i, gf2Var);
        od1 od1Var = this.v;
        int D0 = D0(bf2Var, od1Var, gf2Var);
        if (od1Var.b >= D0) {
            i = i < 0 ? -D0 : D0;
        }
        this.r.s(-i);
        this.D = this.x;
        od1Var.b = 0;
        T0(bf2Var, od1Var);
        return i;
    }

    @Override // defpackage.ve2
    public final void Y() {
        this.B.b();
        m0();
    }

    public final void Y0(int i) {
        od1 od1Var = this.v;
        od1Var.e = i;
        od1Var.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // defpackage.ve2
    public final void Z(int i, int i2) {
        M0(i, i2, 8);
    }

    public final void Z0(int i, gf2 gf2Var) {
        int i2;
        int i3;
        int i4;
        od1 od1Var = this.v;
        boolean z = false;
        od1Var.b = 0;
        od1Var.c = i;
        bg1 bg1Var = this.e;
        pf pfVar = this.r;
        if (bg1Var == null || !bg1Var.e || (i4 = gf2Var.a) == -1) {
            i2 = 0;
            i3 = 0;
        } else {
            if (this.x == (i4 < i)) {
                i2 = pfVar.p();
                i3 = 0;
            } else {
                i3 = pfVar.p();
                i2 = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.n) {
            od1Var.g = pfVar.j() + i2;
            od1Var.f = -i3;
        } else {
            od1Var.f = pfVar.o() - i3;
            od1Var.g = pfVar.k() + i2;
        }
        od1Var.h = false;
        od1Var.a = true;
        if (pfVar.m() == 0 && pfVar.j() == 0) {
            z = true;
        }
        od1Var.i = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if ((r4 < I0()) != r3.x) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.x != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r1 = 1;
     */
    @Override // defpackage.ff2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF a(int r4) {
        /*
            r3 = this;
            int r0 = r3.v()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.I0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r3 = 0
            return r3
        L24:
            int r3 = r3.t
            r0 = 0
            if (r3 != 0) goto L2f
            float r3 = (float) r1
            r4.x = r3
            r4.y = r0
            return r4
        L2f:
            r4.x = r0
            float r3 = (float) r1
            r4.y = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int):android.graphics.PointF");
    }

    @Override // defpackage.ve2
    public final void a0(int i, int i2) {
        M0(i, i2, 2);
    }

    public final void a1(wi1 wi1Var, int i, int i2) {
        int i3 = wi1Var.d;
        int i4 = wi1Var.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = wi1Var.c;
            if (i5 == Integer.MIN_VALUE) {
                wi1Var.a();
                i5 = wi1Var.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = wi1Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) wi1Var.f).get(0);
            qw2 qw2Var = (qw2) view.getLayoutParams();
            wi1Var.b = ((StaggeredGridLayoutManager) wi1Var.g).r.i(view);
            qw2Var.getClass();
            i6 = wi1Var.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // defpackage.ve2
    public final void b0(int i, int i2) {
        M0(i, i2, 4);
    }

    @Override // defpackage.ve2
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // defpackage.ve2
    public final void c0(bf2 bf2Var, gf2 gf2Var) {
        Q0(bf2Var, gf2Var, true);
    }

    @Override // defpackage.ve2
    public final boolean d() {
        return this.t == 0;
    }

    @Override // defpackage.ve2
    public final void d0(gf2 gf2Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // defpackage.ve2
    public final boolean e() {
        return this.t == 1;
    }

    @Override // defpackage.ve2
    public final void e0(Parcelable parcelable) {
        if (parcelable instanceof sw2) {
            sw2 sw2Var = (sw2) parcelable;
            this.F = sw2Var;
            if (this.z != -1) {
                sw2Var.h = -1;
                sw2Var.i = -1;
                sw2Var.k = null;
                sw2Var.j = 0;
                sw2Var.l = 0;
                sw2Var.m = null;
                sw2Var.n = null;
            }
            m0();
        }
    }

    @Override // defpackage.ve2
    public final boolean f(we2 we2Var) {
        return we2Var instanceof qw2;
    }

    @Override // defpackage.ve2
    public final Parcelable f0() {
        int i;
        int o;
        int[] iArr;
        sw2 sw2Var = this.F;
        if (sw2Var != null) {
            sw2 sw2Var2 = new sw2();
            sw2Var2.j = sw2Var.j;
            sw2Var2.h = sw2Var.h;
            sw2Var2.i = sw2Var.i;
            sw2Var2.k = sw2Var.k;
            sw2Var2.l = sw2Var.l;
            sw2Var2.m = sw2Var.m;
            sw2Var2.o = sw2Var.o;
            sw2Var2.p = sw2Var.p;
            sw2Var2.q = sw2Var.q;
            sw2Var2.n = sw2Var.n;
            return sw2Var2;
        }
        sw2 sw2Var3 = new sw2();
        sw2Var3.o = this.w;
        sw2Var3.p = this.D;
        sw2Var3.q = this.E;
        qs2 qs2Var = this.B;
        if (qs2Var == null || (iArr = (int[]) qs2Var.h) == null) {
            sw2Var3.l = 0;
        } else {
            sw2Var3.m = iArr;
            sw2Var3.l = iArr.length;
            sw2Var3.n = (ArrayList) qs2Var.i;
        }
        if (v() <= 0) {
            sw2Var3.h = -1;
            sw2Var3.i = -1;
            sw2Var3.j = 0;
            return sw2Var3;
        }
        sw2Var3.h = this.D ? J0() : I0();
        View E0 = this.x ? E0(true) : F0(true);
        sw2Var3.i = E0 != null ? ve2.H(E0) : -1;
        int i2 = this.p;
        sw2Var3.j = i2;
        sw2Var3.k = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            boolean z = this.D;
            pf pfVar = this.r;
            wi1[] wi1VarArr = this.q;
            if (z) {
                i = wi1VarArr[i3].g(Integer.MIN_VALUE);
                if (i != Integer.MIN_VALUE) {
                    o = pfVar.k();
                    i -= o;
                    sw2Var3.k[i3] = i;
                } else {
                    sw2Var3.k[i3] = i;
                }
            } else {
                i = wi1VarArr[i3].i(Integer.MIN_VALUE);
                if (i != Integer.MIN_VALUE) {
                    o = pfVar.o();
                    i -= o;
                    sw2Var3.k[i3] = i;
                } else {
                    sw2Var3.k[i3] = i;
                }
            }
        }
        return sw2Var3;
    }

    @Override // defpackage.ve2
    public final void g0(int i) {
        if (i == 0) {
            B0();
        }
    }

    @Override // defpackage.ve2
    public final void h(int i, int i2, gf2 gf2Var, at0 at0Var) {
        od1 od1Var;
        int g;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        S0(i, gf2Var);
        int[] iArr = this.J;
        int i3 = this.p;
        if (iArr == null || iArr.length < i3) {
            this.J = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            od1Var = this.v;
            if (i4 >= i3) {
                break;
            }
            int i6 = od1Var.d;
            wi1[] wi1VarArr = this.q;
            if (i6 == -1) {
                int i7 = od1Var.f;
                g = i7 - wi1VarArr[i4].i(i7);
            } else {
                g = wi1VarArr[i4].g(od1Var.g) - od1Var.g;
            }
            if (g >= 0) {
                this.J[i5] = g;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = od1Var.c;
            if (i9 < 0 || i9 >= gf2Var.b()) {
                return;
            }
            at0Var.a(od1Var.c, this.J[i8]);
            od1Var.c += od1Var.d;
        }
    }

    @Override // defpackage.ve2
    public final int j(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return wu1.j(gf2Var, this.r, F0(z), E0(z), this, this.I);
    }

    @Override // defpackage.ve2
    public final int k(gf2 gf2Var) {
        return C0(gf2Var);
    }

    @Override // defpackage.ve2
    public final int l(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return wu1.l(gf2Var, this.r, F0(z), E0(z), this, this.I);
    }

    @Override // defpackage.ve2
    public final int m(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return wu1.j(gf2Var, this.r, F0(z), E0(z), this, this.I);
    }

    @Override // defpackage.ve2
    public final int n(gf2 gf2Var) {
        return C0(gf2Var);
    }

    @Override // defpackage.ve2
    public final int n0(int i, bf2 bf2Var, gf2 gf2Var) {
        return X0(i, bf2Var, gf2Var);
    }

    @Override // defpackage.ve2
    public final int o(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return wu1.l(gf2Var, this.r, F0(z), E0(z), this, this.I);
    }

    @Override // defpackage.ve2
    public final void o0(int i) {
        sw2 sw2Var = this.F;
        if (sw2Var != null && sw2Var.h != i) {
            sw2Var.k = null;
            sw2Var.j = 0;
            sw2Var.h = -1;
            sw2Var.i = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        m0();
    }

    @Override // defpackage.ve2
    public final int p0(int i, bf2 bf2Var, gf2 gf2Var) {
        return X0(i, bf2Var, gf2Var);
    }

    @Override // defpackage.ve2
    public final we2 r() {
        return this.t == 0 ? new qw2(-2, -1) : new qw2(-1, -2);
    }

    @Override // defpackage.ve2
    public final we2 s(Context context, AttributeSet attributeSet) {
        return new qw2(context, attributeSet);
    }

    @Override // defpackage.ve2
    public final void s0(Rect rect, int i, int i2) {
        int g;
        int g2;
        int F = F() + E();
        int D = D() + G();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int height = rect.height() + D;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = tc3.a;
            g2 = ve2.g(i2, height, recyclerView.getMinimumHeight());
            g = ve2.g(i, (this.u * i4) + F, this.b.getMinimumWidth());
        } else {
            int width = rect.width() + F;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = tc3.a;
            g = ve2.g(i, width, recyclerView2.getMinimumWidth());
            g2 = ve2.g(i2, (this.u * i4) + D, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(g, g2);
    }

    @Override // defpackage.ve2
    public final we2 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new qw2((ViewGroup.MarginLayoutParams) layoutParams) : new qw2(layoutParams);
    }

    @Override // defpackage.ve2
    public final void y0(RecyclerView recyclerView, int i) {
        bg1 bg1Var = new bg1(recyclerView.getContext());
        bg1Var.a = i;
        z0(bg1Var);
    }
}
