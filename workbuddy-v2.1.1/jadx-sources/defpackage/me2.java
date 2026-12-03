package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class me2 {
    public final /* synthetic */ RecyclerView a;

    public /* synthetic */ me2(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public void a(r3 r3Var) {
        int i = r3Var.a;
        RecyclerView recyclerView = this.a;
        if (i == 1) {
            recyclerView.s.X(r3Var.b, r3Var.c);
            return;
        }
        if (i == 2) {
            recyclerView.s.a0(r3Var.b, r3Var.c);
        } else if (i == 4) {
            recyclerView.s.b0(r3Var.b, r3Var.c);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.s.Z(r3Var.b, r3Var.c);
        }
    }

    public jf2 b(int i) {
        RecyclerView recyclerView = this.a;
        int K = recyclerView.l.K();
        int i2 = 0;
        jf2 jf2Var = null;
        while (true) {
            if (i2 >= K) {
                break;
            }
            jf2 I = RecyclerView.I(recyclerView.l.J(i2));
            if (I != null && !I.h() && I.c == i) {
                if (!((ArrayList) recyclerView.l.k).contains(I.a)) {
                    jf2Var = I;
                    break;
                }
                jf2Var = I;
            }
            i2++;
        }
        if (jf2Var != null) {
            if (!((ArrayList) recyclerView.l.k).contains(jf2Var.a)) {
                return jf2Var;
            }
        }
        return null;
    }

    public void c(int i, int i2) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.a;
        int K = recyclerView.l.K();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < K; i6++) {
            View J = recyclerView.l.J(i6);
            jf2 I = RecyclerView.I(J);
            if (I != null && !I.o() && (i4 = I.c) >= i && i4 < i5) {
                I.a(2);
                I.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
                ((we2) J.getLayoutParams()).c = true;
            }
        }
        bf2 bf2Var = recyclerView.i;
        ArrayList arrayList = bf2Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jf2 jf2Var = (jf2) arrayList.get(size);
            if (jf2Var != null && (i3 = jf2Var.c) >= i && i3 < i5) {
                jf2Var.a(2);
                bf2Var.f(size);
            }
        }
        recyclerView.o0 = true;
    }

    public void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        int K = recyclerView.l.K();
        for (int i3 = 0; i3 < K; i3++) {
            jf2 I = RecyclerView.I(recyclerView.l.J(i3));
            if (I != null && !I.o() && I.c >= i) {
                I.l(i2, false);
                recyclerView.k0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.i.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            jf2 jf2Var = (jf2) arrayList.get(i4);
            if (jf2Var != null && jf2Var.c >= i) {
                jf2Var.l(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.n0 = true;
    }

    public void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.a;
        int K = recyclerView.l.K();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < K; i11++) {
            jf2 I = RecyclerView.I(recyclerView.l.J(i11));
            if (I != null && (i9 = I.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    I.l(i2 - i, false);
                } else {
                    I.l(i5, false);
                }
                recyclerView.k0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.i.c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            jf2 jf2Var = (jf2) arrayList.get(i12);
            if (jf2Var != null && (i8 = jf2Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    jf2Var.l(i2 - i, false);
                } else {
                    jf2Var.l(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.n0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(defpackage.jf2 r8, defpackage.uc r9, defpackage.uc r10) {
        /*
            r7 = this;
            r0 = 0
            r8.n(r0)
            androidx.recyclerview.widget.RecyclerView r7 = r7.a
            re2 r0 = r7.P
            r1 = r0
            h20 r1 = (defpackage.h20) r1
            if (r9 == 0) goto L1d
            r1.getClass()
            int r3 = r9.a
            int r5 = r10.a
            if (r3 != r5) goto L1f
            int r0 = r9.b
            int r2 = r10.b
            if (r0 == r2) goto L1d
            goto L1f
        L1d:
            r2 = r8
            goto L29
        L1f:
            int r4 = r9.b
            int r6 = r10.b
            r2 = r8
            boolean r8 = r1.g(r2, r3, r4, r5, r6)
            goto L38
        L29:
            r1.l(r2)
            android.view.View r8 = r2.a
            r9 = 0
            r8.setAlpha(r9)
            java.util.ArrayList r8 = r1.i
            r8.add(r2)
            r8 = 1
        L38:
            if (r8 == 0) goto L3d
            r7.S()
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me2.f(jf2, uc, uc):void");
    }

    public void g(jf2 jf2Var, uc ucVar, uc ucVar2) {
        boolean z;
        RecyclerView recyclerView = this.a;
        recyclerView.i.k(jf2Var);
        recyclerView.f(jf2Var);
        jf2Var.n(false);
        h20 h20Var = (h20) recyclerView.P;
        h20Var.getClass();
        int i = ucVar.a;
        int i2 = ucVar.b;
        View view = jf2Var.a;
        int left = ucVar2 == null ? view.getLeft() : ucVar2.a;
        int top = ucVar2 == null ? view.getTop() : ucVar2.b;
        if (jf2Var.h() || (i == left && i2 == top)) {
            h20Var.l(jf2Var);
            h20Var.h.add(jf2Var);
            z = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z = h20Var.g(jf2Var, i, i2, left, top);
        }
        if (z) {
            recyclerView.S();
        }
    }

    public void h(int i) {
        RecyclerView recyclerView = this.a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            RecyclerView.I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
