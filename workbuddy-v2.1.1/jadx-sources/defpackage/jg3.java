package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jg3 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                jg3 jg3Var = (jg3) arrayList.get(i);
                if (this.e == jg3Var.b) {
                    c(this.c, jg3Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(cg1 cg1Var, int i) {
        int n;
        int n2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        uv uvVar = (uv) ((tv) arrayList.get(0)).S;
        cg1Var.t();
        uvVar.b(cg1Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((tv) arrayList.get(i2)).b(cg1Var, false);
        }
        if (i == 0 && uvVar.y0 > 0) {
            f73.c(uvVar, cg1Var, arrayList, 0);
        }
        if (i == 1 && uvVar.z0 > 0) {
            f73.c(uvVar, cg1Var, arrayList, 1);
        }
        try {
            cg1Var.p();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            tv tvVar = (tv) arrayList.get(i3);
            m13 m13Var = new m13();
            new WeakReference(tvVar);
            cg1.n(tvVar.H);
            cg1.n(tvVar.I);
            cg1.n(tvVar.J);
            cg1.n(tvVar.K);
            cg1.n(tvVar.L);
            this.d.add(m13Var);
        }
        if (i == 0) {
            n = cg1.n(uvVar.H);
            n2 = cg1.n(uvVar.J);
            cg1Var.t();
        } else {
            n = cg1.n(uvVar.I);
            n2 = cg1.n(uvVar.K);
            cg1Var.t();
        }
        return n2 - n;
    }

    public final void c(int i, jg3 jg3Var) {
        int i2 = jg3Var.b;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            tv tvVar = (tv) it.next();
            ArrayList arrayList = jg3Var.a;
            if (!arrayList.contains(tvVar)) {
                arrayList.add(tvVar);
            }
            if (i == 0) {
                tvVar.m0 = i2;
            } else {
                tvVar.n0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String m = st2.m(sb, this.b, "] <");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            m = m + " " + ((tv) it.next()).g0;
        }
        return m.concat(" >");
    }
}
