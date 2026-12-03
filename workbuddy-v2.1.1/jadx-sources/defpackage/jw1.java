package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jw1 extends xe2 {
    public RecyclerView a;
    public final ht2 b = new ht2(this);
    public cv1 c;
    public cv1 d;

    public static int b(View view, pf pfVar) {
        return ((pfVar.g(view) / 2) + pfVar.i(view)) - ((pfVar.p() / 2) + pfVar.o());
    }

    public static View c(ve2 ve2Var, pf pfVar) {
        int v = ve2Var.v();
        View view = null;
        if (v == 0) {
            return null;
        }
        int p = (pfVar.p() / 2) + pfVar.o();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < v; i2++) {
            View u = ve2Var.u(i2);
            int abs = Math.abs(((pfVar.g(u) / 2) + pfVar.i(u)) - p);
            if (abs < i) {
                view = u;
                i = abs;
            }
        }
        return view;
    }

    public final int[] a(ve2 ve2Var, View view) {
        int[] iArr = new int[2];
        if (ve2Var.d()) {
            iArr[0] = b(view, d(ve2Var));
        } else {
            iArr[0] = 0;
        }
        if (ve2Var.e()) {
            iArr[1] = b(view, e(ve2Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final pf d(ve2 ve2Var) {
        cv1 cv1Var = this.d;
        if (cv1Var == null || ((ve2) cv1Var.b) != ve2Var) {
            this.d = new cv1(ve2Var, 0);
        }
        return this.d;
    }

    public final pf e(ve2 ve2Var) {
        cv1 cv1Var = this.c;
        if (cv1Var == null || ((ve2) cv1Var.b) != ve2Var) {
            this.c = new cv1(ve2Var, 1);
        }
        return this.c;
    }

    public final void f() {
        ve2 layoutManager;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View c = layoutManager.e() ? c(layoutManager, e(layoutManager)) : layoutManager.d() ? c(layoutManager, d(layoutManager)) : null;
        if (c == null) {
            return;
        }
        int[] a = a(layoutManager, c);
        int i = a[0];
        if (i == 0 && a[1] == 0) {
            return;
        }
        this.a.Z(i, a[1], false);
    }
}
