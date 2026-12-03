package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class re2 {
    public me2 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(jf2 jf2Var) {
        RecyclerView recyclerView;
        int i = jf2Var.j;
        if (jf2Var.f() || (i & 4) != 0 || (recyclerView = jf2Var.r) == null) {
            return;
        }
        recyclerView.F(jf2Var);
    }

    public abstract boolean a(jf2 jf2Var, jf2 jf2Var2, uc ucVar, uc ucVar2);

    public final void c(jf2 jf2Var) {
        me2 me2Var = this.a;
        if (me2Var != null) {
            RecyclerView recyclerView = me2Var.a;
            boolean z = true;
            jf2Var.n(true);
            View view = jf2Var.a;
            if (jf2Var.h != null && jf2Var.i == null) {
                jf2Var.h = null;
            }
            jf2Var.i = null;
            if ((jf2Var.j & 16) != 0) {
                return;
            }
            bf2 bf2Var = recyclerView.i;
            recyclerView.a0();
            rz rzVar = recyclerView.l;
            ip ipVar = (ip) rzVar.j;
            me2 me2Var2 = (me2) rzVar.i;
            int indexOfChild = me2Var2.a.indexOfChild(view);
            if (indexOfChild == -1) {
                rzVar.V(view);
            } else if (ipVar.d(indexOfChild)) {
                ipVar.g(indexOfChild);
                rzVar.V(view);
                me2Var2.h(indexOfChild);
            } else {
                z = false;
            }
            if (z) {
                jf2 I = RecyclerView.I(view);
                bf2Var.k(I);
                bf2Var.h(I);
            }
            recyclerView.b0(!z);
            if (z || !jf2Var.j()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(jf2 jf2Var);

    public abstract void e();

    public abstract boolean f();
}
