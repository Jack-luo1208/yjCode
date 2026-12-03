package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.ag1;
import defpackage.at0;
import defpackage.bf2;
import defpackage.bg1;
import defpackage.ff2;
import defpackage.gf2;
import defpackage.jf2;
import defpackage.jv1;
import defpackage.pf;
import defpackage.ue2;
import defpackage.ve2;
import defpackage.we2;
import defpackage.wu1;
import defpackage.xf1;
import defpackage.ya;
import defpackage.yf1;
import defpackage.zf1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class LinearLayoutManager extends ve2 implements ff2 {
    public final xf1 A;
    public final yf1 B;
    public final int C;
    public final int[] D;
    public int p;
    public zf1 q;
    public pf r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public ag1 z;

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new xf1();
        this.B = new yf1();
        this.C = 2;
        this.D = new int[2];
        a1(i);
        c(null);
        if (this.t) {
            this.t = false;
            m0();
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new xf1();
        this.B = new yf1();
        this.C = 2;
        this.D = new int[2];
        ue2 I = ve2.I(context, attributeSet, i, i2);
        a1(I.a);
        boolean z = I.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            m0();
        }
        b1(I.d);
    }

    @Override // defpackage.ve2
    public boolean A0() {
        return this.z == null && this.s == this.v;
    }

    public void B0(gf2 gf2Var, int[] iArr) {
        int i;
        int p = gf2Var.a != -1 ? this.r.p() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = p;
            p = 0;
        }
        iArr[0] = p;
        iArr[1] = i;
    }

    public void C0(gf2 gf2Var, zf1 zf1Var, at0 at0Var) {
        int i = zf1Var.d;
        if (i < 0 || i >= gf2Var.b()) {
            return;
        }
        at0Var.a(i, Math.max(0, zf1Var.g));
    }

    public final int D0(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        H0();
        pf pfVar = this.r;
        boolean z = !this.w;
        return wu1.j(gf2Var, pfVar, K0(z), J0(z), this, this.w);
    }

    public final int E0(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        H0();
        pf pfVar = this.r;
        boolean z = !this.w;
        return wu1.k(gf2Var, pfVar, K0(z), J0(z), this, this.w, this.u);
    }

    public final int F0(gf2 gf2Var) {
        if (v() == 0) {
            return 0;
        }
        H0();
        pf pfVar = this.r;
        boolean z = !this.w;
        return wu1.l(gf2Var, pfVar, K0(z), J0(z), this, this.w);
    }

    public final int G0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE : this.p == 0 ? 1 : Integer.MIN_VALUE : this.p == 1 ? -1 : Integer.MIN_VALUE : this.p == 0 ? -1 : Integer.MIN_VALUE : (this.p != 1 && T0()) ? -1 : 1 : (this.p != 1 && T0()) ? 1 : -1;
    }

    public final void H0() {
        if (this.q == null) {
            zf1 zf1Var = new zf1();
            zf1Var.a = true;
            zf1Var.h = 0;
            zf1Var.i = 0;
            zf1Var.k = null;
            this.q = zf1Var;
        }
    }

    public final int I0(bf2 bf2Var, zf1 zf1Var, gf2 gf2Var, boolean z) {
        int i;
        int i2 = zf1Var.c;
        int i3 = zf1Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                zf1Var.g = i3 + i2;
            }
            W0(bf2Var, zf1Var);
        }
        int i4 = zf1Var.c + zf1Var.h;
        while (true) {
            if ((!zf1Var.l && i4 <= 0) || (i = zf1Var.d) < 0 || i >= gf2Var.b()) {
                break;
            }
            yf1 yf1Var = this.B;
            yf1Var.a = 0;
            yf1Var.b = false;
            yf1Var.c = false;
            yf1Var.d = false;
            U0(bf2Var, gf2Var, zf1Var, yf1Var);
            if (!yf1Var.b) {
                int i5 = zf1Var.b;
                int i6 = yf1Var.a;
                zf1Var.b = (zf1Var.f * i6) + i5;
                if (!yf1Var.c || zf1Var.k != null || !gf2Var.g) {
                    zf1Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = zf1Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    zf1Var.g = i8;
                    int i9 = zf1Var.c;
                    if (i9 < 0) {
                        zf1Var.g = i8 + i9;
                    }
                    W0(bf2Var, zf1Var);
                }
                if (z && yf1Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - zf1Var.c;
    }

    public final View J0(boolean z) {
        return this.u ? N0(0, v(), z) : N0(v() - 1, -1, z);
    }

    public final View K0(boolean z) {
        return this.u ? N0(v() - 1, -1, z) : N0(0, v(), z);
    }

    @Override // defpackage.ve2
    public final boolean L() {
        return true;
    }

    public final int L0() {
        View N0 = N0(v() - 1, -1, false);
        if (N0 == null) {
            return -1;
        }
        return ve2.H(N0);
    }

    public final View M0(int i, int i2) {
        int i3;
        int i4;
        H0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.i(u(i)) < this.r.o()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.g(i, i2, i3, i4) : this.d.g(i, i2, i3, i4);
    }

    public final View N0(int i, int i2, boolean z) {
        H0();
        int i3 = z ? 24579 : 320;
        return this.p == 0 ? this.c.g(i, i2, i3, 320) : this.d.g(i, i2, i3, 320);
    }

    public View O0(bf2 bf2Var, gf2 gf2Var, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        H0();
        int v = v();
        if (z2) {
            i2 = v() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = v;
            i2 = 0;
            i3 = 1;
        }
        int b = gf2Var.b();
        int o = this.r.o();
        int k = this.r.k();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i2 != i) {
            View u = u(i2);
            int H = ve2.H(u);
            int i4 = this.r.i(u);
            int f = this.r.f(u);
            if (H >= 0 && H < b) {
                if (!((we2) u.getLayoutParams()).a.h()) {
                    boolean z3 = f <= o && i4 < o;
                    boolean z4 = i4 >= k && f > k;
                    if (!z3 && !z4) {
                        return u;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = u;
                        }
                        view2 = u;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = u;
                        }
                        view2 = u;
                    }
                } else if (view3 == null) {
                    view3 = u;
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    public final int P0(int i, bf2 bf2Var, gf2 gf2Var, boolean z) {
        int k;
        int k2 = this.r.k() - i;
        if (k2 <= 0) {
            return 0;
        }
        int i2 = -Z0(-k2, bf2Var, gf2Var);
        int i3 = i + i2;
        if (!z || (k = this.r.k() - i3) <= 0) {
            return i2;
        }
        this.r.s(k);
        return k + i2;
    }

    public final int Q0(int i, bf2 bf2Var, gf2 gf2Var, boolean z) {
        int o;
        int o2 = i - this.r.o();
        if (o2 <= 0) {
            return 0;
        }
        int i2 = -Z0(o2, bf2Var, gf2Var);
        int i3 = i + i2;
        if (!z || (o = i3 - this.r.o()) <= 0) {
            return i2;
        }
        this.r.s(-o);
        return i2 - o;
    }

    public final View R0() {
        return u(this.u ? 0 : v() - 1);
    }

    @Override // defpackage.ve2
    public final void S(RecyclerView recyclerView) {
    }

    public final View S0() {
        return u(this.u ? v() - 1 : 0);
    }

    @Override // defpackage.ve2
    public View T(View view, int i, bf2 bf2Var, gf2 gf2Var) {
        int G0;
        Y0();
        if (v() != 0 && (G0 = G0(i)) != Integer.MIN_VALUE) {
            H0();
            c1(G0, (int) (this.r.p() * 0.33333334f), false, gf2Var);
            zf1 zf1Var = this.q;
            zf1Var.g = Integer.MIN_VALUE;
            zf1Var.a = false;
            I0(bf2Var, zf1Var, gf2Var, true);
            boolean z = this.u;
            View M0 = G0 == -1 ? z ? M0(v() - 1, -1) : M0(0, v()) : z ? M0(0, v()) : M0(v() - 1, -1);
            View S0 = G0 == -1 ? S0() : R0();
            if (!S0.hasFocusable()) {
                return M0;
            }
            if (M0 != null) {
                return S0;
            }
        }
        return null;
    }

    public final boolean T0() {
        return C() == 1;
    }

    @Override // defpackage.ve2
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            View N0 = N0(0, v(), false);
            accessibilityEvent.setFromIndex(N0 == null ? -1 : ve2.H(N0));
            accessibilityEvent.setToIndex(L0());
        }
    }

    public void U0(bf2 bf2Var, gf2 gf2Var, zf1 zf1Var, yf1 yf1Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View b = zf1Var.b(bf2Var);
        if (b == null) {
            yf1Var.b = true;
            return;
        }
        we2 we2Var = (we2) b.getLayoutParams();
        List list = zf1Var.k;
        boolean z = this.u;
        int i5 = zf1Var.f;
        if (list == null) {
            if (z == (i5 == -1)) {
                b(-1, b, false);
            } else {
                b(0, b, false);
            }
        } else {
            if (z == (i5 == -1)) {
                b(-1, b, true);
            } else {
                b(0, b, true);
            }
        }
        we2 we2Var2 = (we2) b.getLayoutParams();
        Rect J = this.b.J(b);
        int i6 = J.left + J.right;
        int i7 = J.top + J.bottom;
        int w = ve2.w(d(), this.n, this.l, F() + E() + ((ViewGroup.MarginLayoutParams) we2Var2).leftMargin + ((ViewGroup.MarginLayoutParams) we2Var2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) we2Var2).width);
        int w2 = ve2.w(e(), this.o, this.m, D() + G() + ((ViewGroup.MarginLayoutParams) we2Var2).topMargin + ((ViewGroup.MarginLayoutParams) we2Var2).bottomMargin + i7, ((ViewGroup.MarginLayoutParams) we2Var2).height);
        if (v0(b, w, w2, we2Var2)) {
            b.measure(w, w2);
        }
        yf1Var.a = this.r.g(b);
        if (this.p == 1) {
            if (T0()) {
                i4 = this.n - F();
                i2 = i4 - this.r.h(b);
            } else {
                int E = E();
                i4 = this.r.h(b) + E;
                i2 = E;
            }
            int i8 = zf1Var.f;
            i3 = zf1Var.b;
            int i9 = yf1Var.a;
            if (i8 == -1) {
                int i10 = i3 - i9;
                i = i3;
                i3 = i10;
            } else {
                i = i9 + i3;
            }
        } else {
            int G = G();
            int h = this.r.h(b) + G;
            int i11 = zf1Var.f;
            int i12 = zf1Var.b;
            int i13 = yf1Var.a;
            if (i11 == -1) {
                int i14 = i12 - i13;
                i4 = i12;
                i3 = G;
                i = h;
                i2 = i14;
            } else {
                int i15 = i12 + i13;
                i = h;
                i2 = i12;
                i3 = G;
                i4 = i15;
            }
        }
        ve2.N(b, i2, i3, i4, i);
        if (we2Var.a.h() || we2Var.a.k()) {
            yf1Var.c = true;
        }
        yf1Var.d = b.hasFocusable();
    }

    public void V0(bf2 bf2Var, gf2 gf2Var, xf1 xf1Var, int i) {
    }

    public final void W0(bf2 bf2Var, zf1 zf1Var) {
        if (!zf1Var.a || zf1Var.l) {
            return;
        }
        int i = zf1Var.g;
        int i2 = zf1Var.i;
        if (zf1Var.f == -1) {
            int v = v();
            if (i < 0) {
                return;
            }
            int j = (this.r.j() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < v; i3++) {
                    View u = u(i3);
                    if (this.r.i(u) < j || this.r.r(u) < j) {
                        X0(bf2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = v - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View u2 = u(i5);
                if (this.r.i(u2) < j || this.r.r(u2) < j) {
                    X0(bf2Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int v2 = v();
        if (!this.u) {
            for (int i7 = 0; i7 < v2; i7++) {
                View u3 = u(i7);
                if (this.r.f(u3) > i6 || this.r.q(u3) > i6) {
                    X0(bf2Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = v2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View u4 = u(i9);
            if (this.r.f(u4) > i6 || this.r.q(u4) > i6) {
                X0(bf2Var, i8, i9);
                return;
            }
        }
    }

    public final void X0(bf2 bf2Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View u = u(i);
                k0(i);
                bf2Var.g(u);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View u2 = u(i3);
            k0(i3);
            bf2Var.g(u2);
        }
    }

    public final void Y0() {
        if (this.p == 1 || !T0()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    public final int Z0(int i, bf2 bf2Var, gf2 gf2Var) {
        if (v() != 0 && i != 0) {
            H0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int abs = Math.abs(i);
            c1(i2, abs, true, gf2Var);
            zf1 zf1Var = this.q;
            int I0 = I0(bf2Var, zf1Var, gf2Var, false) + zf1Var.g;
            if (I0 >= 0) {
                if (abs > I0) {
                    i = i2 * I0;
                }
                this.r.s(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // defpackage.ff2
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < ve2.H(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final void a1(int i) {
        if (i != 0 && i != 1) {
            ya.i(jv1.d(i, "invalid orientation:"));
            return;
        }
        c(null);
        if (i != this.p || this.r == null) {
            pf e = pf.e(this, i);
            this.r = e;
            this.A.a = e;
            this.p = i;
            m0();
        }
    }

    public void b1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        m0();
    }

    @Override // defpackage.ve2
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // defpackage.ve2
    public void c0(bf2 bf2Var, gf2 gf2Var) {
        View view;
        View view2;
        View O0;
        int i;
        int i2;
        int i3;
        int i4;
        ?? r4;
        List list;
        int i5;
        int i6;
        int P0;
        int i7;
        View q;
        int i8;
        int i9;
        int i10;
        int i11 = -1;
        if (!(this.z == null && this.x == -1) && gf2Var.b() == 0) {
            h0(bf2Var);
            return;
        }
        ag1 ag1Var = this.z;
        if (ag1Var != null && (i10 = ag1Var.h) >= 0) {
            this.x = i10;
        }
        H0();
        boolean z = false;
        this.q.a = false;
        Y0();
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) this.a.k).contains(view)) {
            view = null;
        }
        xf1 xf1Var = this.A;
        if (!xf1Var.e || this.x != -1 || this.z != null) {
            xf1Var.c();
            xf1Var.d = this.u ^ this.v;
            if (!gf2Var.g && (i = this.x) != -1) {
                if (i < 0 || i >= gf2Var.b()) {
                    this.x = -1;
                    this.y = Integer.MIN_VALUE;
                } else {
                    int i12 = this.x;
                    xf1Var.b = i12;
                    ag1 ag1Var2 = this.z;
                    if (ag1Var2 != null && ag1Var2.h >= 0) {
                        boolean z2 = ag1Var2.j;
                        xf1Var.d = z2;
                        pf pfVar = this.r;
                        if (z2) {
                            xf1Var.c = pfVar.k() - this.z.i;
                        } else {
                            xf1Var.c = pfVar.o() + this.z.i;
                        }
                    } else if (this.y == Integer.MIN_VALUE) {
                        View q2 = q(i12);
                        if (q2 == null) {
                            if (v() > 0) {
                                xf1Var.d = (this.x < ve2.H(u(0))) == this.u;
                            }
                            xf1Var.a();
                        } else if (this.r.g(q2) > this.r.p()) {
                            xf1Var.a();
                        } else {
                            int i13 = this.r.i(q2) - this.r.o();
                            pf pfVar2 = this.r;
                            if (i13 < 0) {
                                xf1Var.c = pfVar2.o();
                                xf1Var.d = false;
                            } else if (pfVar2.k() - this.r.f(q2) < 0) {
                                xf1Var.c = this.r.k();
                                xf1Var.d = true;
                            } else {
                                boolean z3 = xf1Var.d;
                                pf pfVar3 = this.r;
                                if (z3) {
                                    int f = pfVar3.f(q2);
                                    pf pfVar4 = this.r;
                                    i2 = (Integer.MIN_VALUE == pfVar4.a ? 0 : pfVar4.p() - pfVar4.a) + f;
                                } else {
                                    i2 = pfVar3.i(q2);
                                }
                                xf1Var.c = i2;
                            }
                        }
                    } else {
                        boolean z4 = this.u;
                        xf1Var.d = z4;
                        pf pfVar5 = this.r;
                        if (z4) {
                            xf1Var.c = pfVar5.k() - this.y;
                        } else {
                            xf1Var.c = pfVar5.o() + this.y;
                        }
                    }
                    xf1Var.e = true;
                }
            }
            if (v() != 0) {
                RecyclerView recyclerView2 = this.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.a.k).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    we2 we2Var = (we2) view2.getLayoutParams();
                    if (!we2Var.a.h() && we2Var.a.b() >= 0 && we2Var.a.b() < gf2Var.b()) {
                        xf1Var.b(view2, ve2.H(view2));
                        xf1Var.e = true;
                    }
                }
                boolean z5 = this.s;
                boolean z6 = this.v;
                if (z5 == z6 && (O0 = O0(bf2Var, gf2Var, xf1Var.d, z6)) != null) {
                    int H = ve2.H(O0);
                    boolean z7 = xf1Var.d;
                    pf pfVar6 = xf1Var.a;
                    if (z7) {
                        int f2 = pfVar6.f(O0);
                        pf pfVar7 = xf1Var.a;
                        xf1Var.c = (Integer.MIN_VALUE == pfVar7.a ? 0 : pfVar7.p() - pfVar7.a) + f2;
                    } else {
                        xf1Var.c = pfVar6.i(O0);
                    }
                    xf1Var.b = H;
                    if (!gf2Var.g && A0()) {
                        int i14 = this.r.i(O0);
                        int f3 = this.r.f(O0);
                        int o = this.r.o();
                        int k = this.r.k();
                        boolean z8 = f3 <= o && i14 < o;
                        boolean z9 = i14 >= k && f3 > k;
                        if (z8 || z9) {
                            if (xf1Var.d) {
                                o = k;
                            }
                            xf1Var.c = o;
                        }
                    }
                    xf1Var.e = true;
                }
            }
            xf1Var.a();
            xf1Var.b = this.v ? gf2Var.b() - 1 : 0;
            xf1Var.e = true;
        } else if (view != null && (this.r.i(view) >= this.r.k() || this.r.f(view) <= this.r.o())) {
            xf1Var.b(view, ve2.H(view));
        }
        zf1 zf1Var = this.q;
        zf1Var.f = zf1Var.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        B0(gf2Var, iArr);
        int o2 = this.r.o() + Math.max(0, iArr[0]);
        int l = this.r.l() + Math.max(0, iArr[1]);
        if (gf2Var.g && (i7 = this.x) != -1 && this.y != Integer.MIN_VALUE && (q = q(i7)) != null) {
            boolean z10 = this.u;
            pf pfVar8 = this.r;
            if (z10) {
                i9 = pfVar8.k() - this.r.f(q);
                i8 = this.y;
            } else {
                i8 = pfVar8.i(q) - this.r.o();
                i9 = this.y;
            }
            int i15 = i9 - i8;
            if (i15 > 0) {
                o2 += i15;
            } else {
                l -= i15;
            }
        }
        boolean z11 = xf1Var.d;
        boolean z12 = this.u;
        if (!z11 ? !z12 : z12) {
            i11 = 1;
        }
        V0(bf2Var, gf2Var, xf1Var, i11);
        p(bf2Var);
        this.q.l = this.r.m() == 0 && this.r.j() == 0;
        this.q.getClass();
        this.q.i = 0;
        boolean z13 = xf1Var.d;
        int i16 = xf1Var.b;
        if (z13) {
            e1(i16, xf1Var.c);
            zf1 zf1Var2 = this.q;
            zf1Var2.h = o2;
            I0(bf2Var, zf1Var2, gf2Var, false);
            zf1 zf1Var3 = this.q;
            i4 = zf1Var3.b;
            int i17 = zf1Var3.d;
            int i18 = zf1Var3.c;
            if (i18 > 0) {
                l += i18;
            }
            d1(xf1Var.b, xf1Var.c);
            zf1 zf1Var4 = this.q;
            zf1Var4.h = l;
            zf1Var4.d += zf1Var4.e;
            I0(bf2Var, zf1Var4, gf2Var, false);
            zf1 zf1Var5 = this.q;
            i3 = zf1Var5.b;
            int i19 = zf1Var5.c;
            if (i19 > 0) {
                e1(i17, i4);
                zf1 zf1Var6 = this.q;
                zf1Var6.h = i19;
                I0(bf2Var, zf1Var6, gf2Var, false);
                i4 = this.q.b;
            }
        } else {
            d1(i16, xf1Var.c);
            zf1 zf1Var7 = this.q;
            zf1Var7.h = l;
            I0(bf2Var, zf1Var7, gf2Var, false);
            zf1 zf1Var8 = this.q;
            i3 = zf1Var8.b;
            int i20 = zf1Var8.d;
            int i21 = zf1Var8.c;
            if (i21 > 0) {
                o2 += i21;
            }
            e1(xf1Var.b, xf1Var.c);
            zf1 zf1Var9 = this.q;
            zf1Var9.h = o2;
            zf1Var9.d += zf1Var9.e;
            I0(bf2Var, zf1Var9, gf2Var, false);
            zf1 zf1Var10 = this.q;
            int i22 = zf1Var10.b;
            int i23 = zf1Var10.c;
            if (i23 > 0) {
                d1(i20, i3);
                zf1 zf1Var11 = this.q;
                zf1Var11.h = i23;
                I0(bf2Var, zf1Var11, gf2Var, false);
                i3 = this.q.b;
            }
            i4 = i22;
        }
        if (v() > 0) {
            if (this.u ^ this.v) {
                int P02 = P0(i3, bf2Var, gf2Var, true);
                i5 = i4 + P02;
                i6 = i3 + P02;
                P0 = Q0(i5, bf2Var, gf2Var, false);
            } else {
                int Q0 = Q0(i4, bf2Var, gf2Var, true);
                i5 = i4 + Q0;
                i6 = i3 + Q0;
                P0 = P0(i6, bf2Var, gf2Var, false);
            }
            i4 = i5 + P0;
            i3 = i6 + P0;
        }
        if (gf2Var.k && v() != 0 && !gf2Var.g && A0()) {
            List list2 = bf2Var.d;
            int size = list2.size();
            int H2 = ve2.H(u(0));
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i24 < size) {
                jf2 jf2Var = (jf2) list2.get(i24);
                boolean h = jf2Var.h();
                View view3 = jf2Var.a;
                if (!h) {
                    boolean z14 = jf2Var.b() < H2 ? true : z;
                    boolean z15 = this.u;
                    pf pfVar9 = this.r;
                    if (z14 != z15) {
                        i25 += pfVar9.g(view3);
                    } else {
                        i26 += pfVar9.g(view3);
                    }
                }
                i24++;
                z = false;
            }
            this.q.k = list2;
            if (i25 > 0) {
                e1(ve2.H(S0()), i4);
                zf1 zf1Var12 = this.q;
                zf1Var12.h = i25;
                r4 = 0;
                zf1Var12.c = 0;
                zf1Var12.a(null);
                I0(bf2Var, this.q, gf2Var, false);
            } else {
                r4 = 0;
            }
            if (i26 > 0) {
                d1(ve2.H(R0()), i3);
                zf1 zf1Var13 = this.q;
                zf1Var13.h = i26;
                zf1Var13.c = r4;
                list = null;
                zf1Var13.a(null);
                I0(bf2Var, this.q, gf2Var, r4);
            } else {
                list = null;
            }
            this.q.k = list;
        }
        if (gf2Var.g) {
            xf1Var.c();
        } else {
            pf pfVar10 = this.r;
            pfVar10.a = pfVar10.p();
        }
        this.s = this.v;
    }

    public final void c1(int i, int i2, boolean z, gf2 gf2Var) {
        int o;
        this.q.l = this.r.m() == 0 && this.r.j() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        B0(gf2Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        zf1 zf1Var = this.q;
        int i3 = z2 ? max2 : max;
        zf1Var.h = i3;
        if (!z2) {
            max = max2;
        }
        zf1Var.i = max;
        if (z2) {
            zf1Var.h = this.r.l() + i3;
            View R0 = R0();
            zf1 zf1Var2 = this.q;
            zf1Var2.e = this.u ? -1 : 1;
            int H = ve2.H(R0);
            zf1 zf1Var3 = this.q;
            zf1Var2.d = H + zf1Var3.e;
            zf1Var3.b = this.r.f(R0);
            o = this.r.f(R0) - this.r.k();
        } else {
            View S0 = S0();
            zf1 zf1Var4 = this.q;
            zf1Var4.h = this.r.o() + zf1Var4.h;
            zf1 zf1Var5 = this.q;
            zf1Var5.e = this.u ? 1 : -1;
            int H2 = ve2.H(S0);
            zf1 zf1Var6 = this.q;
            zf1Var5.d = H2 + zf1Var6.e;
            zf1Var6.b = this.r.i(S0);
            o = (-this.r.i(S0)) + this.r.o();
        }
        zf1 zf1Var7 = this.q;
        zf1Var7.c = i2;
        if (z) {
            zf1Var7.c = i2 - o;
        }
        zf1Var7.g = o;
    }

    @Override // defpackage.ve2
    public final boolean d() {
        return this.p == 0;
    }

    @Override // defpackage.ve2
    public void d0(gf2 gf2Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.c();
    }

    public final void d1(int i, int i2) {
        this.q.c = this.r.k() - i2;
        zf1 zf1Var = this.q;
        zf1Var.e = this.u ? -1 : 1;
        zf1Var.d = i;
        zf1Var.f = 1;
        zf1Var.b = i2;
        zf1Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.ve2
    public final boolean e() {
        return this.p == 1;
    }

    @Override // defpackage.ve2
    public final void e0(Parcelable parcelable) {
        if (parcelable instanceof ag1) {
            ag1 ag1Var = (ag1) parcelable;
            this.z = ag1Var;
            if (this.x != -1) {
                ag1Var.h = -1;
            }
            m0();
        }
    }

    public final void e1(int i, int i2) {
        this.q.c = i2 - this.r.o();
        zf1 zf1Var = this.q;
        zf1Var.d = i;
        zf1Var.e = this.u ? 1 : -1;
        zf1Var.f = -1;
        zf1Var.b = i2;
        zf1Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.ve2
    public final Parcelable f0() {
        ag1 ag1Var = this.z;
        if (ag1Var != null) {
            ag1 ag1Var2 = new ag1();
            ag1Var2.h = ag1Var.h;
            ag1Var2.i = ag1Var.i;
            ag1Var2.j = ag1Var.j;
            return ag1Var2;
        }
        ag1 ag1Var3 = new ag1();
        if (v() <= 0) {
            ag1Var3.h = -1;
            return ag1Var3;
        }
        H0();
        boolean z = this.s ^ this.u;
        ag1Var3.j = z;
        if (z) {
            View R0 = R0();
            ag1Var3.i = this.r.k() - this.r.f(R0);
            ag1Var3.h = ve2.H(R0);
            return ag1Var3;
        }
        View S0 = S0();
        ag1Var3.h = ve2.H(S0);
        ag1Var3.i = this.r.i(S0) - this.r.o();
        return ag1Var3;
    }

    @Override // defpackage.ve2
    public final void h(int i, int i2, gf2 gf2Var, at0 at0Var) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        H0();
        c1(i > 0 ? 1 : -1, Math.abs(i), true, gf2Var);
        C0(gf2Var, this.q, at0Var);
    }

    @Override // defpackage.ve2
    public final void i(int i, at0 at0Var) {
        boolean z;
        int i2;
        ag1 ag1Var = this.z;
        if (ag1Var == null || (i2 = ag1Var.h) < 0) {
            Y0();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = ag1Var.j;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            at0Var.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // defpackage.ve2
    public final int j(gf2 gf2Var) {
        return D0(gf2Var);
    }

    @Override // defpackage.ve2
    public int k(gf2 gf2Var) {
        return E0(gf2Var);
    }

    @Override // defpackage.ve2
    public int l(gf2 gf2Var) {
        return F0(gf2Var);
    }

    @Override // defpackage.ve2
    public final int m(gf2 gf2Var) {
        return D0(gf2Var);
    }

    @Override // defpackage.ve2
    public int n(gf2 gf2Var) {
        return E0(gf2Var);
    }

    @Override // defpackage.ve2
    public int n0(int i, bf2 bf2Var, gf2 gf2Var) {
        if (this.p == 1) {
            return 0;
        }
        return Z0(i, bf2Var, gf2Var);
    }

    @Override // defpackage.ve2
    public int o(gf2 gf2Var) {
        return F0(gf2Var);
    }

    @Override // defpackage.ve2
    public final void o0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        ag1 ag1Var = this.z;
        if (ag1Var != null) {
            ag1Var.h = -1;
        }
        m0();
    }

    @Override // defpackage.ve2
    public int p0(int i, bf2 bf2Var, gf2 gf2Var) {
        if (this.p == 0) {
            return 0;
        }
        return Z0(i, bf2Var, gf2Var);
    }

    @Override // defpackage.ve2
    public final View q(int i) {
        int v = v();
        if (v == 0) {
            return null;
        }
        int H = i - ve2.H(u(0));
        if (H >= 0 && H < v) {
            View u = u(H);
            if (ve2.H(u) == i) {
                return u;
            }
        }
        return super.q(i);
    }

    @Override // defpackage.ve2
    public we2 r() {
        return new we2(-2, -2);
    }

    @Override // defpackage.ve2
    public final boolean w0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int v = v();
            for (int i = 0; i < v; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ve2
    public void y0(RecyclerView recyclerView, int i) {
        bg1 bg1Var = new bg1(recyclerView.getContext());
        bg1Var.a = i;
        z0(bg1Var);
    }
}
