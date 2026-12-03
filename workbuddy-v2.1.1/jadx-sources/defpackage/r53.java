package defpackage;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class r53 extends l53 {
    public int O;
    public l53[] R;
    public ArrayList M = new ArrayList();
    public boolean N = true;
    public boolean P = false;
    public int Q = 0;

    @Override // defpackage.l53
    public final void A(View view) {
        super.A(view);
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            ((l53) this.M.get(i)).A(view);
        }
    }

    @Override // defpackage.l53
    public final void B() {
        this.F = 0L;
        int i = 0;
        q53 q53Var = new q53(this, i);
        while (i < this.M.size()) {
            l53 l53Var = (l53) this.M.get(i);
            l53Var.a(q53Var);
            l53Var.B();
            long j = l53Var.F;
            boolean z = this.N;
            long j2 = this.F;
            if (z) {
                this.F = Math.max(j2, j);
            } else {
                l53Var.H = j2;
                this.F = j2 + j;
            }
            i++;
        }
    }

    @Override // defpackage.l53
    public final l53 C(k53 k53Var) {
        super.C(k53Var);
        return this;
    }

    @Override // defpackage.l53
    public final void D(View view) {
        for (int i = 0; i < this.M.size(); i++) {
            ((l53) this.M.get(i)).D(view);
        }
        this.m.remove(view);
    }

    @Override // defpackage.l53
    public final void E(View view) {
        super.E(view);
        l53[] l53VarArr = this.R;
        this.R = null;
        if (l53VarArr == null) {
            l53VarArr = new l53[this.M.size()];
        }
        l53[] l53VarArr2 = (l53[]) this.M.toArray(l53VarArr);
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            l53VarArr2[i].E(view);
        }
        Arrays.fill(l53VarArr2, (Object) null);
        this.R = l53VarArr2;
    }

    @Override // defpackage.l53
    public final void F() {
        ArrayList arrayList;
        if (this.M.isEmpty()) {
            N();
            n();
            return;
        }
        q53 q53Var = new q53();
        q53Var.b = this;
        Iterator it = this.M.iterator();
        while (it.hasNext()) {
            ((l53) it.next()).a(q53Var);
        }
        this.O = this.M.size();
        if (this.N) {
            Iterator it2 = this.M.iterator();
            while (it2.hasNext()) {
                ((l53) it2.next()).F();
            }
            return;
        }
        int i = 1;
        while (true) {
            int size = this.M.size();
            arrayList = this.M;
            if (i >= size) {
                break;
            }
            ((l53) arrayList.get(i - 1)).a(new q53((l53) this.M.get(i), 2));
            i++;
        }
        l53 l53Var = (l53) arrayList.get(0);
        if (l53Var != null) {
            l53Var.F();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.l53
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(long r20, long r22) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r53.G(long, long):void");
    }

    @Override // defpackage.l53
    public final void I(n20 n20Var) {
        this.Q |= 8;
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            ((l53) this.M.get(i)).I(n20Var);
        }
    }

    @Override // defpackage.l53
    public final void K(f53 f53Var) {
        super.K(f53Var);
        this.Q |= 4;
        if (this.M != null) {
            for (int i = 0; i < this.M.size(); i++) {
                ((l53) this.M.get(i)).K(f53Var);
            }
        }
    }

    @Override // defpackage.l53
    public final void L(il0 il0Var) {
        this.D = il0Var;
        this.Q |= 2;
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            ((l53) this.M.get(i)).L(il0Var);
        }
    }

    @Override // defpackage.l53
    public final void M(long j) {
        this.i = j;
    }

    @Override // defpackage.l53
    public final String O(String str) {
        String O = super.O(str);
        for (int i = 0; i < this.M.size(); i++) {
            O = O + "\n" + ((l53) this.M.get(i)).O(str.concat("  "));
        }
        return O;
    }

    public final void P(l53 l53Var) {
        this.M.add(l53Var);
        l53Var.q = this;
        long j = this.j;
        if (j >= 0) {
            l53Var.H(j);
        }
        if ((this.Q & 1) != 0) {
            l53Var.J(this.k);
        }
        if ((this.Q & 2) != 0) {
            l53Var.L(this.D);
        }
        if ((this.Q & 4) != 0) {
            l53Var.K(this.E);
        }
        if ((this.Q & 8) != 0) {
            l53Var.I(null);
        }
    }

    public final l53 Q(int i) {
        if (i < 0 || i >= this.M.size()) {
            return null;
        }
        return (l53) this.M.get(i);
    }

    @Override // defpackage.l53
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void H(long j) {
        ArrayList arrayList;
        this.j = j;
        if (j < 0 || (arrayList = this.M) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((l53) this.M.get(i)).H(j);
        }
    }

    @Override // defpackage.l53
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void J(TimeInterpolator timeInterpolator) {
        this.Q |= 1;
        ArrayList arrayList = this.M;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((l53) this.M.get(i)).J(timeInterpolator);
            }
        }
        this.k = timeInterpolator;
    }

    public final void T(int i) {
        if (i == 0) {
            this.N = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(jv1.d(i, "Invalid parameter for TransitionSet ordering: "));
            }
            this.N = false;
        }
    }

    @Override // defpackage.l53
    public final void b(View view) {
        for (int i = 0; i < this.M.size(); i++) {
            ((l53) this.M.get(i)).b(view);
        }
        this.m.add(view);
    }

    @Override // defpackage.l53
    public final void d() {
        super.d();
        l53[] l53VarArr = this.R;
        this.R = null;
        if (l53VarArr == null) {
            l53VarArr = new l53[this.M.size()];
        }
        l53[] l53VarArr2 = (l53[]) this.M.toArray(l53VarArr);
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            l53VarArr2[i].d();
        }
        Arrays.fill(l53VarArr2, (Object) null);
        this.R = l53VarArr2;
    }

    @Override // defpackage.l53
    public final void e(t53 t53Var) {
        View view = t53Var.b;
        if (x(view)) {
            Iterator it = this.M.iterator();
            while (it.hasNext()) {
                l53 l53Var = (l53) it.next();
                if (l53Var.x(view)) {
                    l53Var.e(t53Var);
                    t53Var.c.add(l53Var);
                }
            }
        }
    }

    @Override // defpackage.l53
    public final void g(t53 t53Var) {
        super.g(t53Var);
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            ((l53) this.M.get(i)).g(t53Var);
        }
    }

    @Override // defpackage.l53
    public final void h(t53 t53Var) {
        View view = t53Var.b;
        if (x(view)) {
            Iterator it = this.M.iterator();
            while (it.hasNext()) {
                l53 l53Var = (l53) it.next();
                if (l53Var.x(view)) {
                    l53Var.h(t53Var);
                    t53Var.c.add(l53Var);
                }
            }
        }
    }

    @Override // defpackage.l53
    /* renamed from: k */
    public final l53 clone() {
        r53 r53Var = (r53) super.clone();
        r53Var.M = new ArrayList();
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            l53 clone = ((l53) this.M.get(i)).clone();
            r53Var.M.add(clone);
            clone.q = r53Var;
        }
        return r53Var;
    }

    @Override // defpackage.l53
    public final void m(ViewGroup viewGroup, l lVar, l lVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.i;
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            l53 l53Var = (l53) this.M.get(i);
            if (j > 0 && (this.N || i == 0)) {
                long j2 = l53Var.i;
                if (j2 > 0) {
                    l53Var.M(j2 + j);
                } else {
                    l53Var.M(j);
                }
            }
            l53Var.m(viewGroup, lVar, lVar2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.l53
    public final void o() {
        for (int i = 0; i < this.M.size(); i++) {
            ((l53) this.M.get(i)).o();
        }
        super.o();
    }

    @Override // defpackage.l53
    public final boolean u() {
        for (int i = 0; i < this.M.size(); i++) {
            if (((l53) this.M.get(i)).u()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.l53
    public final boolean v() {
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            if (!((l53) this.M.get(i)).v()) {
                return false;
            }
        }
        return true;
    }
}
