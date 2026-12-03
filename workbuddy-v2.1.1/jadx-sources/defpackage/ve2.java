package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ve2 {
    public rz a;
    public RecyclerView b;
    public final qs2 c;
    public final qs2 d;
    public bg1 e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;

    public ve2() {
        te2 te2Var = new te2(this, 0);
        te2 te2Var2 = new te2(this, 1);
        this.c = new qs2(te2Var);
        this.d = new qs2(te2Var2);
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = true;
    }

    public static int A(View view) {
        Rect rect = ((we2) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int H(View view) {
        return ((we2) view.getLayoutParams()).a.b();
    }

    public static ue2 I(Context context, AttributeSet attributeSet, int i, int i2) {
        ue2 ue2Var = new ue2();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y32.a, i, i2);
        ue2Var.a = obtainStyledAttributes.getInt(0, 1);
        ue2Var.b = obtainStyledAttributes.getInt(10, 1);
        ue2Var.c = obtainStyledAttributes.getBoolean(9, false);
        ue2Var.d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return ue2Var;
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        we2 we2Var = (we2) view.getLayoutParams();
        Rect rect = we2Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) we2Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) we2Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) we2Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) we2Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6 == 1073741824) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int w(boolean r4, int r5, int r6, int r7, int r8) {
        /*
            int r5 = r5 - r7
            r7 = 0
            int r5 = java.lang.Math.max(r7, r5)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L1d
            if (r8 < 0) goto L12
        L10:
            r6 = r3
            goto L30
        L12:
            if (r8 != r1) goto L1a
            if (r6 == r2) goto L22
            if (r6 == 0) goto L1a
            if (r6 == r3) goto L22
        L1a:
            r6 = r7
            r8 = r6
            goto L30
        L1d:
            if (r8 < 0) goto L20
            goto L10
        L20:
            if (r8 != r1) goto L24
        L22:
            r8 = r5
            goto L30
        L24:
            if (r8 != r0) goto L1a
            if (r6 == r2) goto L2e
            if (r6 != r3) goto L2b
            goto L2e
        L2b:
            r8 = r5
            r6 = r7
            goto L30
        L2e:
            r8 = r5
            r6 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve2.w(boolean, int, int, int, int):int");
    }

    public static int z(View view) {
        Rect rect = ((we2) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public boolean A0() {
        return false;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        ne2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = tc3.a;
        return recyclerView.getLayoutDirection();
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int J(bf2 bf2Var, gf2 gf2Var) {
        return -1;
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((we2) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.q;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean L();

    public void O(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int B = recyclerView.l.B();
            for (int i2 = 0; i2 < B; i2++) {
                recyclerView.l.A(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void P(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int B = recyclerView.l.B();
            for (int i2 = 0; i2 < B; i2++) {
                recyclerView.l.A(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void Q() {
    }

    public void R(RecyclerView recyclerView) {
    }

    public abstract void S(RecyclerView recyclerView);

    public abstract View T(View view, int i, bf2 bf2Var, gf2 gf2Var);

    public void U(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        bf2 bf2Var = recyclerView.i;
        gf2 gf2Var = recyclerView.k0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        ne2 ne2Var = this.b.r;
        if (ne2Var != null) {
            accessibilityEvent.setItemCount(ne2Var.a());
        }
    }

    public void V(bf2 bf2Var, gf2 gf2Var, View view, b2 b2Var) {
    }

    public final void W(View view, b2 b2Var) {
        jf2 I = RecyclerView.I(view);
        if (I == null || I.h()) {
            return;
        }
        rz rzVar = this.a;
        if (((ArrayList) rzVar.k).contains(I.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        V(recyclerView.i, recyclerView.k0, view, b2Var);
    }

    public void X(int i, int i2) {
    }

    public void Y() {
    }

    public void Z(int i, int i2) {
    }

    public void a0(int i, int i2) {
    }

    public final void b(int i, View view, boolean z) {
        jf2 I = RecyclerView.I(view);
        if (z || I.h()) {
            cs2 cs2Var = (cs2) this.b.m.h;
            dd3 dd3Var = (dd3) cs2Var.get(I);
            if (dd3Var == null) {
                dd3Var = dd3.a();
                cs2Var.put(I, dd3Var);
            }
            dd3Var.a |= 1;
        } else {
            this.b.m.p(I);
        }
        we2 we2Var = (we2) view.getLayoutParams();
        if (I.p() || I.i()) {
            if (I.i()) {
                I.n.k(I);
            } else {
                I.j &= -33;
            }
            this.a.q(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            rz rzVar = this.a;
            if (parent == recyclerView) {
                ip ipVar = (ip) rzVar.j;
                int indexOfChild = ((me2) rzVar.i).a.indexOfChild(view);
                int b = (indexOfChild == -1 || ipVar.d(indexOfChild)) ? -1 : indexOfChild - ipVar.b(indexOfChild);
                if (i == -1) {
                    i = this.a.B();
                }
                if (b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.y());
                }
                if (b != i) {
                    ve2 ve2Var = this.b.s;
                    View u = ve2Var.u(b);
                    if (u == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + b + ve2Var.b.toString());
                    }
                    ve2Var.u(b);
                    ve2Var.a.w(b);
                    we2 we2Var2 = (we2) u.getLayoutParams();
                    jf2 I2 = RecyclerView.I(u);
                    boolean h = I2.h();
                    RecyclerView recyclerView2 = ve2Var.b;
                    if (h) {
                        cs2 cs2Var2 = (cs2) recyclerView2.m.h;
                        dd3 dd3Var2 = (dd3) cs2Var2.get(I2);
                        if (dd3Var2 == null) {
                            dd3Var2 = dd3.a();
                            cs2Var2.put(I2, dd3Var2);
                        }
                        dd3Var2.a = 1 | dd3Var2.a;
                    } else {
                        recyclerView2.m.p(I2);
                    }
                    ve2Var.a.q(u, i, we2Var2, I2.h());
                }
            } else {
                rzVar.p(i, view, false);
                we2Var.c = true;
                bg1 bg1Var = this.e;
                if (bg1Var != null && bg1Var.e) {
                    bg1Var.b.getClass();
                    jf2 I3 = RecyclerView.I(view);
                    if ((I3 != null ? I3.b() : -1) == bg1Var.a) {
                        bg1Var.f = view;
                    }
                }
            }
        }
        if (we2Var.d) {
            I.a.invalidate();
            we2Var.d = false;
        }
    }

    public void b0(int i, int i2) {
    }

    public void c(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public abstract void c0(bf2 bf2Var, gf2 gf2Var);

    public abstract boolean d();

    public abstract void d0(gf2 gf2Var);

    public abstract boolean e();

    public void e0(Parcelable parcelable) {
    }

    public boolean f(we2 we2Var) {
        return we2Var != null;
    }

    public Parcelable f0() {
        return null;
    }

    public void g0(int i) {
    }

    public void h(int i, int i2, gf2 gf2Var, at0 at0Var) {
    }

    public final void h0(bf2 bf2Var) {
        for (int v = v() - 1; v >= 0; v--) {
            if (!RecyclerView.I(u(v)).o()) {
                View u = u(v);
                k0(v);
                bf2Var.g(u);
            }
        }
    }

    public void i(int i, at0 at0Var) {
    }

    public final void i0(bf2 bf2Var) {
        ArrayList arrayList;
        int size = bf2Var.a.size();
        int i = size - 1;
        while (true) {
            arrayList = bf2Var.a;
            if (i < 0) {
                break;
            }
            View view = ((jf2) arrayList.get(i)).a;
            jf2 I = RecyclerView.I(view);
            if (!I.o()) {
                I.n(false);
                if (I.j()) {
                    this.b.removeDetachedView(view, false);
                }
                re2 re2Var = this.b.P;
                if (re2Var != null) {
                    re2Var.d(I);
                }
                I.n(true);
                jf2 I2 = RecyclerView.I(view);
                I2.n = null;
                I2.o = false;
                I2.j &= -33;
                bf2Var.h(I2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = bf2Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int j(gf2 gf2Var);

    public final void j0(View view, bf2 bf2Var) {
        rz rzVar = this.a;
        me2 me2Var = (me2) rzVar.i;
        int indexOfChild = me2Var.a.indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((ip) rzVar.j).g(indexOfChild)) {
                rzVar.V(view);
            }
            me2Var.h(indexOfChild);
        }
        bf2Var.g(view);
    }

    public abstract int k(gf2 gf2Var);

    public final void k0(int i) {
        if (u(i) != null) {
            rz rzVar = this.a;
            int H = rzVar.H(i);
            me2 me2Var = (me2) rzVar.i;
            View childAt = me2Var.a.getChildAt(H);
            if (childAt == null) {
                return;
            }
            if (((ip) rzVar.j).g(H)) {
                rzVar.V(childAt);
            }
            me2Var.h(H);
        }
    }

    public abstract int l(gf2 gf2Var);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean l0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.E()
            int r1 = r8.G()
            int r2 = r8.n
            int r3 = r8.F()
            int r2 = r2 - r3
            int r3 = r8.o
            int r4 = r8.D()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.C()
            r7 = 1
            if (r3 != r7) goto L5c
            if (r2 == 0) goto L57
            goto L64
        L57:
            int r2 = java.lang.Math.max(r6, r10)
            goto L64
        L5c:
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            int r6 = java.lang.Math.min(r4, r2)
        L63:
            r2 = r6
        L64:
            if (r1 == 0) goto L67
            goto L6b
        L67:
            int r1 = java.lang.Math.min(r5, r11)
        L6b:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lae
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L7c
            goto Lb3
        L7c:
            int r1 = r8.E()
            int r2 = r8.G()
            int r3 = r8.n
            int r4 = r8.F()
            int r3 = r3 - r4
            int r4 = r8.o
            int r5 = r8.D()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.b
            android.graphics.Rect r5 = r5.o
            r8.y(r13, r5)
            int r8 = r5.left
            int r8 = r8 - r11
            if (r8 >= r3) goto Lb3
            int r8 = r5.right
            int r8 = r8 - r11
            if (r8 <= r1) goto Lb3
            int r8 = r5.top
            int r8 = r8 - r10
            if (r8 >= r4) goto Lb3
            int r8 = r5.bottom
            int r8 = r8 - r10
            if (r8 > r2) goto Lae
            goto Lb3
        Lae:
            if (r11 != 0) goto Lb4
            if (r10 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r0
        Lb4:
            if (r12 == 0) goto Lba
            r9.scrollBy(r11, r10)
            return r7
        Lba:
            r9.Z(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve2.l0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int m(gf2 gf2Var);

    public final void m0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int n(gf2 gf2Var);

    public abstract int n0(int i, bf2 bf2Var, gf2 gf2Var);

    public abstract int o(gf2 gf2Var);

    public abstract void o0(int i);

    public final void p(bf2 bf2Var) {
        for (int v = v() - 1; v >= 0; v--) {
            View u = u(v);
            jf2 I = RecyclerView.I(u);
            if (!I.o()) {
                if (!I.f() || I.h() || this.b.r.b) {
                    u(v);
                    this.a.w(v);
                    bf2Var.i(u);
                    this.b.m.p(I);
                } else {
                    k0(v);
                    bf2Var.h(I);
                }
            }
        }
    }

    public abstract int p0(int i, bf2 bf2Var, gf2 gf2Var);

    public View q(int i) {
        int v = v();
        for (int i2 = 0; i2 < v; i2++) {
            View u = u(i2);
            jf2 I = RecyclerView.I(u);
            if (I != null && I.b() == i && !I.o() && (this.b.k0.g || !I.h())) {
                return u;
            }
        }
        return null;
    }

    public final void q0(RecyclerView recyclerView) {
        r0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public abstract we2 r();

    public final void r0(int i, int i2) {
        this.n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.D0;
        }
        this.o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.D0;
        }
    }

    public we2 s(Context context, AttributeSet attributeSet) {
        return new we2(context, attributeSet);
    }

    public void s0(Rect rect, int i, int i2) {
        int F = F() + E() + rect.width();
        int D = D() + G() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = tc3.a;
        this.b.setMeasuredDimension(g(i, F, recyclerView.getMinimumWidth()), g(i2, D, this.b.getMinimumHeight()));
    }

    public we2 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof we2 ? new we2((we2) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new we2((ViewGroup.MarginLayoutParams) layoutParams) : new we2(layoutParams);
    }

    public final void t0(int i, int i2) {
        int v = v();
        if (v == 0) {
            this.b.n(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < v; i7++) {
            View u = u(i7);
            Rect rect = this.b.o;
            y(u, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.o.set(i6, i4, i3, i5);
        s0(this.b.o, i, i2);
    }

    public final View u(int i) {
        rz rzVar = this.a;
        if (rzVar != null) {
            return rzVar.A(i);
        }
        return null;
    }

    public final void u0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.n = 0;
            this.o = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.l;
            this.n = recyclerView.getWidth();
            this.o = recyclerView.getHeight();
        }
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public final int v() {
        rz rzVar = this.a;
        if (rzVar != null) {
            return rzVar.B();
        }
        return 0;
    }

    public final boolean v0(View view, int i, int i2, we2 we2Var) {
        return (!view.isLayoutRequested() && this.h && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) we2Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) we2Var).height)) ? false : true;
    }

    public boolean w0() {
        return false;
    }

    public int x(bf2 bf2Var, gf2 gf2Var) {
        return -1;
    }

    public final boolean x0(View view, int i, int i2, we2 we2Var) {
        return (this.h && M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) we2Var).width) && M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) we2Var).height)) ? false : true;
    }

    public void y(View view, Rect rect) {
        int[] iArr = RecyclerView.D0;
        we2 we2Var = (we2) view.getLayoutParams();
        Rect rect2 = we2Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) we2Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) we2Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) we2Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) we2Var).bottomMargin);
    }

    public abstract void y0(RecyclerView recyclerView, int i);

    public final void z0(bg1 bg1Var) {
        bg1 bg1Var2 = this.e;
        if (bg1Var2 != null && bg1Var != bg1Var2 && bg1Var2.e) {
            bg1Var2.i();
        }
        this.e = bg1Var;
        RecyclerView recyclerView = this.b;
        if2 if2Var = recyclerView.h0;
        if2Var.n.removeCallbacks(if2Var);
        if2Var.j.abortAnimation();
        if (bg1Var.h) {
            Log.w("RecyclerView", "An instance of " + bg1Var.getClass().getSimpleName() + " was started more than once. Each instance of" + bg1Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        bg1Var.b = recyclerView;
        bg1Var.c = this;
        int i = bg1Var.a;
        if (i == -1) {
            ya.i("Invalid target position");
            return;
        }
        recyclerView.k0.a = i;
        bg1Var.e = true;
        bg1Var.d = true;
        bg1Var.f = recyclerView.s.q(i);
        bg1Var.b.h0.a();
        bg1Var.h = true;
    }
}
