package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wt0 {
    public static final PointF q = new PointF();
    public static final float[] r = new float[2];
    public static final Matrix s = new Matrix();
    public static final float[] t = new float[2];
    public static final pm0 u = new pm0(1);
    public final c52 a;
    public final z42 b;
    public final ViewGroup c;
    public final uz1 d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayDeque h = new ArrayDeque();
    public final ArrayList i = new ArrayList();
    public final SparseArray j = new SparseArray();
    public final HashSet k = new HashSet();
    public boolean l;
    public int m;
    public boolean n;
    public boolean o;
    public int p;

    public wt0(c52 c52Var, z42 z42Var, ms1 ms1Var, ViewGroup viewGroup, uz1 uz1Var) {
        this.a = c52Var;
        this.b = z42Var;
        this.c = viewGroup;
        this.d = uz1Var;
    }

    public static boolean l(ut0 ut0Var, MotionEvent motionEvent) {
        return ((ut0Var instanceof nv0) || (ut0Var instanceof a52) || !qg0.b(motionEvent)) ? false : true;
    }

    public final boolean a(View view) {
        return view.getVisibility() == 0 && view.getAlpha() >= this.e;
    }

    public final void b() {
        ArrayList arrayList = this.g;
        for (ut0 ut0Var : us.G0(arrayList)) {
            if (!ut0Var.M) {
                arrayList.remove(ut0Var);
                this.k.remove(Integer.valueOf(ut0Var.d));
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.f;
        Iterator it = us.a0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = ((oj2) it).i;
            if (!listIterator.hasPrevious()) {
                at.X(arrayList, new xp(10));
                this.n = false;
                return;
            }
            ut0 ut0Var = (ut0) listIterator.previous();
            int i = ut0Var.h;
            if (i == 3 || i == 1 || i == 5) {
                if (!ut0Var.M) {
                    ut0Var.f = null;
                    ut0Var.F = null;
                    Arrays.fill(ut0Var.a, -1);
                    ut0Var.b = 0;
                    ut0Var.q = 0;
                    tt0[] tt0VarArr = ut0Var.r;
                    mc.k0(tt0VarArr, 0, tt0VarArr.length);
                    ut0Var.p = 0;
                    ut0Var.A();
                    ut0Var.L = false;
                    ut0Var.M = false;
                    ut0Var.K = Integer.MAX_VALUE;
                }
            }
        }
    }

    public final boolean d(View view, List list, float[] fArr) {
        by1 v;
        boolean z;
        if (!m(view) && (v = ms1.v(view)) != by1.h) {
            if (!(view instanceof ViewGroup) || v == by1.j) {
                z = false;
            } else {
                ViewGroup viewGroup = (ViewGroup) view;
                z = false;
                for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    childAt.getClass();
                    if (a(childAt)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        PointF pointF = q;
                        ms1.x(f, f2, viewGroup, childAt, pointF);
                        if (!g(childAt) || ms1.w(childAt, pointF.x, pointF.y)) {
                            float f3 = fArr[0];
                            float f4 = fArr[1];
                            fArr[0] = pointF.x;
                            fArr[1] = pointF.y;
                            boolean d = d(childAt, list, fArr);
                            fArr[0] = f3;
                            fArr[1] = f4;
                            z = d;
                            if (d) {
                                break;
                            }
                        }
                    }
                }
            }
            boolean z2 = v != by1.i && ms1.w(view, fArr[0], fArr[1]);
            if (z || z2) {
                if (!list.contains(view)) {
                    list.add(view);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.ut0 r23, android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt0.e(ut0, android.view.MotionEvent):void");
    }

    public final boolean f(ViewGroup viewGroup, float[] fArr, int i, MotionEvent motionEvent) {
        if (!m(viewGroup)) {
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                childAt.getClass();
                if (a(childAt)) {
                    float f = fArr[0];
                    float f2 = fArr[1];
                    PointF pointF = q;
                    ms1.x(f, f2, viewGroup, childAt, pointF);
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    fArr[0] = pointF.x;
                    fArr[1] = pointF.y;
                    boolean p = (!g(childAt) || ms1.w(childAt, fArr[0], fArr[1])) ? p(childAt, fArr, i, motionEvent) : false;
                    fArr[0] = f3;
                    fArr[1] = f4;
                    if (p) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (defpackage.a21.h(((defpackage.ab2) r4).getOverflow(), "visible") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (defpackage.a21.h(((defpackage.b82) r4).getOverflow(), "visible") == false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(android.view.View r4) {
        /*
            r3 = this;
            boolean r3 = r4 instanceof android.view.ViewGroup
            r0 = 1
            if (r3 == 0) goto L4a
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            boolean r3 = r4.getClipChildren()
            r1 = 0
            if (r3 == 0) goto L10
        Le:
            r3 = r0
            goto L46
        L10:
            boolean r3 = r4 instanceof defpackage.ab2
            java.lang.String r2 = "visible"
            if (r3 == 0) goto L25
            ab2 r4 = (defpackage.ab2) r4
            java.lang.String r3 = r4.getOverflow()
            boolean r3 = defpackage.a21.h(r3, r2)
            if (r3 != 0) goto L23
            goto Le
        L23:
            r3 = r1
            goto L46
        L25:
            boolean r3 = r4 instanceof defpackage.b82
            if (r3 == 0) goto L36
            b82 r4 = (defpackage.b82) r4
            java.lang.String r3 = r4.getOverflow()
            boolean r3 = defpackage.a21.h(r3, r2)
            if (r3 != 0) goto L23
            goto Le
        L36:
            boolean r3 = r4 instanceof defpackage.ad2
            if (r3 == 0) goto L23
            ad2 r4 = (defpackage.ad2) r4
            java.lang.String r3 = r4.getOverflow()
            java.lang.String r4 = "hidden"
            boolean r3 = defpackage.a21.h(r3, r4)
        L46:
            if (r3 == 0) goto L49
            goto L4a
        L49:
            return r1
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt0.g(android.view.View):boolean");
    }

    public final ArrayList h() {
        ArrayList arrayList = (ArrayList) this.h.pollLast();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [zc0] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, ut0] */
    public final void i(ut0 ut0Var, View view, int i) {
        ?? r4;
        ut0Var.getClass();
        ArrayList arrayList = this.f;
        if (arrayList.contains(ut0Var)) {
            return;
        }
        ut0Var.L = false;
        ut0Var.M = false;
        ut0Var.K = Integer.MAX_VALUE;
        if (ut0Var.f != null || ut0Var.F != null) {
            w82.r("Already prepared or hasn't been reset");
            return;
        }
        Arrays.fill(ut0Var.a, -1);
        ut0Var.b = 0;
        ut0Var.h = 0;
        ut0Var.f = view;
        ut0Var.F = this;
        Activity a = qg0.a(view != null ? view.getContext() : null);
        View findViewById = a != null ? a.findViewById(R.id.content) : null;
        int[] iArr = ut0Var.c;
        if (findViewById != null) {
            findViewById.getLocationOnScreen(iArr);
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        ut0Var.z();
        if (i >= 0) {
            r4 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((ut0) next).s(i)) {
                    r4.add(next);
                }
            }
        } else {
            r4 = zc0.h;
        }
        if (!ut0Var.H(r4)) {
            ut0Var.e();
        }
        arrayList.add(ut0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    public final boolean j(View view, float[] fArr, int i, MotionEvent motionEvent, boolean z) {
        float f;
        View view2;
        boolean z2;
        ArrayList arrayList;
        float f2 = fArr[0];
        float f3 = fArr[1];
        if (z) {
            view2 = ((r42) view).getChildAt(0);
            PointF pointF = q;
            view2.getClass();
            ms1.x(fArr[0], fArr[1], (ViewGroup) view, view2, pointF);
            f = pointF.x;
            f3 = pointF.y;
        } else {
            f = f2;
            view2 = view;
        }
        ArrayList g = this.b.g(view);
        if (g != null) {
            synchronized (g) {
                Iterator it = g.iterator();
                it.getClass();
                z2 = false;
                while (it.hasNext()) {
                    ut0 ut0Var = (ut0) it.next();
                    if (ut0Var.l && ut0Var.t(view2, f, f3) && !l(ut0Var, motionEvent)) {
                        i(ut0Var, view, i);
                        ut0Var.L(i);
                        z2 = true;
                    }
                }
            }
        } else {
            z2 = false;
        }
        Integer num = null;
        if (0.0f <= f && f <= view2.getWidth() && 0.0f <= f3 && f3 <= view2.getHeight()) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup ? (ViewGroup) parent : null) != null) {
                Matrix matrix = view.getMatrix();
                float[] fArr2 = r;
                fArr2[0] = 0.0f;
                fArr2[1] = 0.0f;
                matrix.mapPoints(fArr2);
                float left = fArr2[0] + view.getLeft();
                float top = fArr2[1] + view.getTop();
                if (left < 0.0f || left + view.getWidth() > r5.getWidth() || top < 0.0f || top + view.getHeight() > r5.getHeight()) {
                    boolean z3 = false;
                    for (c52 c52Var = view.getParent(); c52Var != 0; c52Var = c52Var.getParent()) {
                        if (c52Var instanceof ViewGroup) {
                            if ((c52Var instanceof c52) && c52Var.E) {
                                break;
                            }
                            ViewGroup viewGroup = c52Var;
                            ArrayList g2 = this.b.g(c52Var);
                            if (g2 != null) {
                                synchronized (g2) {
                                    Iterator it2 = g2.iterator();
                                    it2.getClass();
                                    while (it2.hasNext()) {
                                        ut0 ut0Var2 = (ut0) it2.next();
                                        if (!l(ut0Var2, motionEvent) && ut0Var2.l && ut0Var2.t(view, fArr[0], fArr[1])) {
                                            i(ut0Var2, viewGroup, i);
                                            ut0Var2.L(i);
                                            z3 = true;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (z3) {
                        z2 = true;
                    }
                }
            }
        }
        if (view instanceof z62) {
            try {
                num = Integer.valueOf(((z62) view).b(fArr[0], fArr[1]));
            } catch (IllegalStateException unused) {
            }
            if (num != null) {
                if (num.intValue() != view.getId()) {
                    z42 z42Var = this.b;
                    int intValue = num.intValue();
                    synchronized (z42Var) {
                        arrayList = (ArrayList) z42Var.c.get(intValue);
                    }
                    if (arrayList != null) {
                        synchronized (arrayList) {
                            Iterator it3 = arrayList.iterator();
                            it3.getClass();
                            while (it3.hasNext()) {
                                ut0 ut0Var3 = (ut0) it3.next();
                                if (!l(ut0Var3, motionEvent)) {
                                    i(ut0Var3, view, i);
                                    ut0Var3.L(i);
                                    z2 = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return z2;
    }

    public final void k() {
        if (this.l || this.m != 0) {
            this.n = true;
        } else {
            c();
        }
    }

    public final boolean m(View view) {
        return (view instanceof c52) && view != this.a && ((c52) view).E;
    }

    public final void n(View view, MotionEvent motionEvent) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!a21.h(viewGroup, this.a)) {
            n(viewGroup, motionEvent);
        }
        if (viewGroup != null) {
            motionEvent.setLocation((motionEvent.getX() + viewGroup.getScrollX()) - view.getLeft(), (motionEvent.getY() + viewGroup.getScrollY()) - view.getTop());
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = s;
        matrix.invert(matrix2);
        motionEvent.transform(matrix2);
    }

    public final void o(View view, PointF pointF) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!a21.h(viewGroup, this.a)) {
            o(viewGroup, pointF);
        }
        if (viewGroup != null) {
            pointF.x += viewGroup.getScrollX() - view.getLeft();
            pointF.y += viewGroup.getScrollY() - view.getTop();
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = s;
        matrix.invert(matrix2);
        float f = pointF.x;
        float[] fArr = t;
        fArr[0] = f;
        fArr[1] = pointF.y;
        matrix2.mapPoints(fArr);
        pointF.x = fArr[0];
        pointF.y = fArr[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(android.view.View r10, float[] r11, int r12, android.view.MotionEvent r13) {
        /*
            r9 = this;
            boolean r0 = r9.m(r10)
            r1 = 0
            if (r0 == 0) goto L9
            goto Lc2
        L9:
            by1 r0 = defpackage.ms1.v(r10)
            int r0 = r0.ordinal()
            if (r0 == 0) goto Lc2
            r2 = 1
            if (r0 == r2) goto L55
            r3 = 2
            if (r0 == r3) goto L42
            r3 = 3
            if (r0 != r3) goto L3e
            boolean r0 = r10 instanceof android.view.ViewGroup
            if (r0 == 0) goto L28
            r0 = r10
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            boolean r0 = r9.f(r0, r11, r12, r13)
            goto L29
        L28:
            r0 = r1
        L29:
            r8 = 0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            boolean r9 = r3.j(r4, r5, r6, r7, r8)
            if (r9 != 0) goto L54
            if (r0 != 0) goto L54
            boolean r9 = defpackage.ms1.k(r4, r5)
            if (r9 == 0) goto Lc2
            goto L54
        L3e:
            defpackage.ka1.a()
            return r1
        L42:
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = 0
            boolean r9 = r3.j(r4, r5, r6, r7, r8)
            if (r9 != 0) goto L54
            boolean r9 = defpackage.ms1.k(r4, r5)
            if (r9 == 0) goto Lc2
        L54:
            return r2
        L55:
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            boolean r9 = r4 instanceof android.view.ViewGroup
            if (r9 == 0) goto Lb8
            r10 = r4
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10
            boolean r9 = r3.f(r10, r5, r6, r7)
            if (r9 == 0) goto L6c
            r8 = 0
            r3.j(r4, r5, r6, r7, r8)
            return r9
        L6c:
            boolean r11 = r4 instanceof defpackage.r42
            if (r11 == 0) goto Lb7
            int r11 = r10.getChildCount()
            if (r11 <= 0) goto La8
            int r11 = r10.getChildCount()
            z01 r11 = defpackage.a21.d0(r1, r11)
            boolean r12 = r11 instanceof java.util.Collection
            if (r12 == 0) goto L8c
            r12 = r11
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L8c
            goto Lb7
        L8c:
            java.util.Iterator r11 = r11.iterator()
        L90:
            r12 = r11
            y01 r12 = (defpackage.y01) r12
            boolean r13 = r12.j
            if (r13 == 0) goto Lb7
            int r12 = r12.nextInt()
            android.view.View r12 = r10.getChildAt(r12)
            r12.getClass()
            boolean r12 = r3.a(r12)
            if (r12 == 0) goto L90
        La8:
            r10 = r4
            r42 r10 = (defpackage.r42) r10
            int r10 = r10.getChildCount()
            if (r10 != r2) goto Lb3
            r8 = r2
            goto Lb4
        Lb3:
            r8 = r1
        Lb4:
            r3.j(r4, r5, r6, r7, r8)
        Lb7:
            return r9
        Lb8:
            boolean r9 = r4 instanceof android.widget.EditText
            if (r9 == 0) goto Lc2
            r8 = 0
            boolean r9 = r3.j(r4, r5, r6, r7, r8)
            return r9
        Lc2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt0.p(android.view.View, float[], int, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x008a, code lost:
    
        r18.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0080, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(defpackage.ut0 r18) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt0.q(ut0):void");
    }
}
