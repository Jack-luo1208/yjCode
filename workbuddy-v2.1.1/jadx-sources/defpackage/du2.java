package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class du2 {
    public int a;
    public int b;
    public final dp0 c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public final a l;

    public du2(int i, int i2, a aVar) {
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw null;
        }
        dp0 dp0Var = aVar.c;
        dp0Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw null;
        }
        dp0Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = dp0Var;
        this.d = new ArrayList();
        this.i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.l = aVar;
    }

    public final void a(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.h = false;
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        for (cu2 cu2Var : us.G0(this.k)) {
            cu2Var.getClass();
            if (!cu2Var.b) {
                cu2Var.b(viewGroup);
            }
            cu2Var.b = true;
        }
    }

    public final void b() {
        this.h = false;
        if (!this.f) {
            if (up0.L(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.c.t = false;
        this.l.k();
    }

    public final void c(cu2 cu2Var) {
        cu2Var.getClass();
        ArrayList arrayList = this.j;
        if (arrayList.remove(cu2Var) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(int i, int i2) {
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw null;
        }
        int x = st2.x(i2);
        dp0 dp0Var = this.c;
        if (x == 0) {
            if (this.a != 1) {
                if (up0.L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + dp0Var + " mFinalState = " + jv1.j(this.a) + " -> " + jv1.j(i) + '.');
                }
                this.a = i;
                return;
            }
            return;
        }
        if (x == 1) {
            if (this.a == 1) {
                if (up0.L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + dp0Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + jv1.i(this.b) + " to ADDING.");
                }
                this.a = 2;
                this.b = 2;
                this.i = true;
                return;
            }
            return;
        }
        if (x != 2) {
            return;
        }
        if (up0.L(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + dp0Var + " mFinalState = " + jv1.j(this.a) + " -> REMOVED. mLifecycleImpact  = " + jv1.i(this.b) + " to REMOVING.");
        }
        this.a = 1;
        this.b = 3;
        this.i = true;
    }

    public final String toString() {
        StringBuilder q = st2.q("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        q.append(jv1.j(this.a));
        q.append(" lifecycleImpact = ");
        q.append(jv1.i(this.b));
        q.append(" fragment = ");
        q.append(this.c);
        q.append('}');
        return q.toString();
    }
}
