package defpackage;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bf2 {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public af2 g;
    public final /* synthetic */ RecyclerView h;

    public bf2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(jf2 jf2Var, boolean z) {
        RecyclerView.j(jf2Var);
        View view = jf2Var.a;
        RecyclerView recyclerView = this.h;
        lf2 lf2Var = recyclerView.r0;
        if (lf2Var != null) {
            kf2 kf2Var = lf2Var.e;
            tc3.p(view, kf2Var != null ? (j1) kf2Var.e.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.t;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                ya.a();
                return;
            } else if (recyclerView.k0 != null) {
                recyclerView.m.q(jf2Var);
            }
        }
        jf2Var.s = null;
        jf2Var.r = null;
        af2 c = c();
        c.getClass();
        int i = jf2Var.f;
        ArrayList arrayList2 = c.a(i).a;
        if (((ze2) c.a.get(i)).b <= arrayList2.size()) {
            return;
        }
        jf2Var.m();
        arrayList2.add(jf2Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        gf2 gf2Var = recyclerView.k0;
        if (i >= 0 && i < gf2Var.b()) {
            return !gf2Var.g ? i : recyclerView.k.h(i, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + gf2Var.b() + recyclerView.y());
    }

    public final af2 c() {
        if (this.g == null) {
            af2 af2Var = new af2();
            af2Var.a = new SparseArray();
            af2Var.b = 0;
            this.g = af2Var;
        }
        return this.g;
    }

    public final View d(int i) {
        return j(i, Long.MAX_VALUE).a;
    }

    public final void e() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.D0;
        at0 at0Var = this.h.j0;
        int[] iArr2 = at0Var.c;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        at0Var.d = 0;
    }

    public final void f(int i) {
        ArrayList arrayList = this.c;
        a((jf2) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void g(View view) {
        jf2 I = RecyclerView.I(view);
        boolean j = I.j();
        RecyclerView recyclerView = this.h;
        if (j) {
            recyclerView.removeDetachedView(view, false);
        }
        if (I.i()) {
            I.n.k(I);
        } else if (I.p()) {
            I.j &= -33;
        }
        h(I);
        if (recyclerView.P == null || I.g()) {
            return;
        }
        recyclerView.P.d(I);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(defpackage.jf2 r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.h(jf2):void");
    }

    public final void i(View view) {
        re2 re2Var;
        jf2 I = RecyclerView.I(view);
        int i = I.j & 12;
        RecyclerView recyclerView = this.h;
        if (i == 0 && I.k() && (re2Var = recyclerView.P) != null) {
            h20 h20Var = (h20) re2Var;
            if (I.c().isEmpty() && h20Var.g && !I.f()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                I.n = this;
                I.o = true;
                this.b.add(I);
                return;
            }
        }
        if (I.f() && !I.h() && !recyclerView.r.b) {
            ya.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.y()));
            return;
        }
        I.n = this;
        I.o = false;
        this.a.add(I);
    }

    /* JADX WARN: Code restructure failed: missing block: B:176:0x0434, code lost:
    
        if ((r13 + r11) >= r28) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01c4, code lost:
    
        if (r10.f != 0) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0505 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.jf2 j(int r27, long r28) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.j(int, long):jf2");
    }

    public final void k(jf2 jf2Var) {
        if (jf2Var.o) {
            this.b.remove(jf2Var);
        } else {
            this.a.remove(jf2Var);
        }
        jf2Var.n = null;
        jf2Var.o = false;
        jf2Var.j &= -33;
    }

    public final void l() {
        ve2 ve2Var = this.h.s;
        this.f = this.e + (ve2Var != null ? ve2Var.j : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            f(size);
        }
    }
}
