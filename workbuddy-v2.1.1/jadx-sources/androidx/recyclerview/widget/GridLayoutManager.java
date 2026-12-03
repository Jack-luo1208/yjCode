package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import defpackage.at0;
import defpackage.b2;
import defpackage.bf2;
import defpackage.gf2;
import defpackage.gu0;
import defpackage.jp0;
import defpackage.jv1;
import defpackage.tc3;
import defpackage.ve2;
import defpackage.w82;
import defpackage.we2;
import defpackage.xf1;
import defpackage.ya;
import defpackage.zf1;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final jp0 K;
    public final Rect L;

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new jp0(4);
        this.L = new Rect();
        m1(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new jp0(4);
        this.L = new Rect();
        m1(ve2.I(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final boolean A0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void C0(gf2 gf2Var, zf1 zf1Var, at0 at0Var) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = zf1Var.d) >= 0 && i < gf2Var.b() && i2 > 0; i3++) {
            at0Var.a(zf1Var.d, Math.max(0, zf1Var.g));
            this.K.getClass();
            i2--;
            zf1Var.d += zf1Var.e;
        }
    }

    @Override // defpackage.ve2
    public final int J(bf2 bf2Var, gf2 gf2Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (gf2Var.b() < 1) {
            return 0;
        }
        return i1(gf2Var.b() - 1, bf2Var, gf2Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View O0(bf2 bf2Var, gf2 gf2Var, boolean z, boolean z2) {
        int i;
        int i2;
        int v = v();
        int i3 = 1;
        if (z2) {
            i2 = v() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = v;
            i2 = 0;
        }
        int b = gf2Var.b();
        H0();
        int o = this.r.o();
        int k = this.r.k();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View u = u(i2);
            int H = ve2.H(u);
            if (H >= 0 && H < b && j1(H, bf2Var, gf2Var) == 0) {
                if (((we2) u.getLayoutParams()).a.h()) {
                    if (view2 == null) {
                        view2 = u;
                    }
                } else {
                    if (this.r.i(u) < k && this.r.f(u) >= o) {
                        return u;
                    }
                    if (view == null) {
                        view = u;
                    }
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        if (r13 == (r2 > r8)) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0021, code lost:
    
        if (((java.util.ArrayList) r22.a.k).contains(r3) != false) goto L10;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View T(android.view.View r23, int r24, defpackage.bf2 r25, defpackage.gf2 r26) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.T(android.view.View, int, bf2, gf2):android.view.View");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        r22.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v31 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0(defpackage.bf2 r19, defpackage.gf2 r20, defpackage.zf1 r21, defpackage.yf1 r22) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.U0(bf2, gf2, zf1, yf1):void");
    }

    @Override // defpackage.ve2
    public final void V(bf2 bf2Var, gf2 gf2Var, View view, b2 b2Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof gu0)) {
            W(view, b2Var);
            return;
        }
        gu0 gu0Var = (gu0) layoutParams;
        int i1 = i1(gu0Var.a.b(), bf2Var, gf2Var);
        int i = this.p;
        int i2 = gu0Var.e;
        int i3 = gu0Var.f;
        if (i == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, i1, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i1, 1, i2, i3, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void V0(bf2 bf2Var, gf2 gf2Var, xf1 xf1Var, int i) {
        n1();
        if (gf2Var.b() > 0 && !gf2Var.g) {
            boolean z = i == 1;
            int j1 = j1(xf1Var.b, bf2Var, gf2Var);
            if (z) {
                while (j1 > 0) {
                    int i2 = xf1Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    xf1Var.b = i3;
                    j1 = j1(i3, bf2Var, gf2Var);
                }
            } else {
                int b = gf2Var.b() - 1;
                int i4 = xf1Var.b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int j12 = j1(i5, bf2Var, gf2Var);
                    if (j12 <= j1) {
                        break;
                    }
                    i4 = i5;
                    j1 = j12;
                }
                xf1Var.b = i4;
            }
        }
        g1();
    }

    @Override // defpackage.ve2
    public final void X(int i, int i2) {
        jp0 jp0Var = this.K;
        jp0Var.Q0();
        ((SparseIntArray) jp0Var.j).clear();
    }

    @Override // defpackage.ve2
    public final void Y() {
        jp0 jp0Var = this.K;
        jp0Var.Q0();
        ((SparseIntArray) jp0Var.j).clear();
    }

    @Override // defpackage.ve2
    public final void Z(int i, int i2) {
        jp0 jp0Var = this.K;
        jp0Var.Q0();
        ((SparseIntArray) jp0Var.j).clear();
    }

    @Override // defpackage.ve2
    public final void a0(int i, int i2) {
        jp0 jp0Var = this.K;
        jp0Var.Q0();
        ((SparseIntArray) jp0Var.j).clear();
    }

    @Override // defpackage.ve2
    public final void b0(int i, int i2) {
        jp0 jp0Var = this.K;
        jp0Var.Q0();
        ((SparseIntArray) jp0Var.j).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void b1(boolean z) {
        if (z) {
            w82.t("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.b1(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final void c0(bf2 bf2Var, gf2 gf2Var) {
        boolean z = gf2Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int v = v();
            for (int i = 0; i < v; i++) {
                gu0 gu0Var = (gu0) u(i).getLayoutParams();
                int b = gu0Var.a.b();
                sparseIntArray2.put(b, gu0Var.f);
                sparseIntArray.put(b, gu0Var.e);
            }
        }
        super.c0(bf2Var, gf2Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final void d0(gf2 gf2Var) {
        super.d0(gf2Var);
        this.E = false;
    }

    @Override // defpackage.ve2
    public final boolean f(we2 we2Var) {
        return we2Var instanceof gu0;
    }

    public final void f1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    public final void g1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int h1(int i, int i2) {
        if (this.p != 1 || !T0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int i1(int i, bf2 bf2Var, gf2 gf2Var) {
        boolean z = gf2Var.g;
        jp0 jp0Var = this.K;
        if (!z) {
            int i2 = this.F;
            jp0Var.getClass();
            return jp0.P0(i, i2);
        }
        int b = bf2Var.b(i);
        if (b != -1) {
            int i3 = this.F;
            jp0Var.getClass();
            return jp0.P0(b, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    public final int j1(int i, bf2 bf2Var, gf2 gf2Var) {
        boolean z = gf2Var.g;
        jp0 jp0Var = this.K;
        if (!z) {
            int i2 = this.F;
            jp0Var.getClass();
            return i % i2;
        }
        int i3 = this.J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int b = bf2Var.b(i);
        if (b != -1) {
            int i4 = this.F;
            jp0Var.getClass();
            return b % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final int k(gf2 gf2Var) {
        return E0(gf2Var);
    }

    public final int k1(int i, bf2 bf2Var, gf2 gf2Var) {
        boolean z = gf2Var.g;
        jp0 jp0Var = this.K;
        if (!z) {
            jp0Var.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (bf2Var.b(i) != -1) {
            jp0Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final int l(gf2 gf2Var) {
        return F0(gf2Var);
    }

    public final void l1(int i, View view, boolean z) {
        int i2;
        int i3;
        gu0 gu0Var = (gu0) view.getLayoutParams();
        Rect rect = gu0Var.b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) gu0Var).topMargin + ((ViewGroup.MarginLayoutParams) gu0Var).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) gu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) gu0Var).rightMargin;
        int h1 = h1(gu0Var.e, gu0Var.f);
        if (this.p == 1) {
            i3 = ve2.w(false, h1, i, i5, ((ViewGroup.MarginLayoutParams) gu0Var).width);
            i2 = ve2.w(true, this.r.p(), this.m, i4, ((ViewGroup.MarginLayoutParams) gu0Var).height);
        } else {
            int w = ve2.w(false, h1, i, i4, ((ViewGroup.MarginLayoutParams) gu0Var).height);
            int w2 = ve2.w(true, this.r.p(), this.l, i5, ((ViewGroup.MarginLayoutParams) gu0Var).width);
            i2 = w;
            i3 = w2;
        }
        we2 we2Var = (we2) view.getLayoutParams();
        if (z ? x0(view, i3, i2, we2Var) : v0(view, i3, i2, we2Var)) {
            view.measure(i3, i2);
        }
    }

    public final void m1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            ya.i(jv1.d(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.F = i;
        this.K.Q0();
        m0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final int n(gf2 gf2Var) {
        return E0(gf2Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final int n0(int i, bf2 bf2Var, gf2 gf2Var) {
        n1();
        g1();
        return super.n0(i, bf2Var, gf2Var);
    }

    public final void n1() {
        int D;
        int G;
        if (this.p == 1) {
            D = this.n - F();
            G = E();
        } else {
            D = this.o - D();
            G = G();
        }
        f1(D - G);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final int o(gf2 gf2Var) {
        return F0(gf2Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final int p0(int i, bf2 bf2Var, gf2 gf2Var) {
        n1();
        g1();
        return super.p0(i, bf2Var, gf2Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.ve2
    public final we2 r() {
        return this.p == 0 ? new gu0(-2, -1) : new gu0(-1, -2);
    }

    @Override // defpackage.ve2
    public final we2 s(Context context, AttributeSet attributeSet) {
        gu0 gu0Var = new gu0(context, attributeSet);
        gu0Var.e = -1;
        gu0Var.f = 0;
        return gu0Var;
    }

    @Override // defpackage.ve2
    public final void s0(Rect rect, int i, int i2) {
        int g;
        int g2;
        if (this.G == null) {
            super.s0(rect, i, i2);
        }
        int F = F() + E();
        int D = D() + G();
        if (this.p == 1) {
            int height = rect.height() + D;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = tc3.a;
            g2 = ve2.g(i2, height, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            g = ve2.g(i, iArr[iArr.length - 1] + F, this.b.getMinimumWidth());
        } else {
            int width = rect.width() + F;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = tc3.a;
            g = ve2.g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            g2 = ve2.g(i2, iArr2[iArr2.length - 1] + D, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(g, g2);
    }

    @Override // defpackage.ve2
    public final we2 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            gu0 gu0Var = new gu0((ViewGroup.MarginLayoutParams) layoutParams);
            gu0Var.e = -1;
            gu0Var.f = 0;
            return gu0Var;
        }
        gu0 gu0Var2 = new gu0(layoutParams);
        gu0Var2.e = -1;
        gu0Var2.f = 0;
        return gu0Var2;
    }

    @Override // defpackage.ve2
    public final int x(bf2 bf2Var, gf2 gf2Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (gf2Var.b() < 1) {
            return 0;
        }
        return i1(gf2Var.b() - 1, bf2Var, gf2Var) + 1;
    }
}
