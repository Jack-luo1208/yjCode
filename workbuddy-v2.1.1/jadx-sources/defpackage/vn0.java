package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vn0 {
    public final List a;

    public vn0(int i, List list) {
        switch (i) {
            case 1:
                this.a = list;
                return;
            default:
                list.getClass();
                List G0 = us.G0(list);
                this.a = G0;
                if (G0.isEmpty()) {
                    ya.i("[RNScreens] At least one detent must be provided.");
                    throw null;
                }
                if (G0.size() > 3) {
                    ya.f(st2.g("[RNScreens] Maximum of 3 detents supported, got ", G0.size(), "."));
                    throw null;
                }
                if (b()) {
                    return;
                }
                Iterator it = G0.iterator();
                while (it.hasNext()) {
                    double doubleValue = ((Number) it.next()).doubleValue();
                    if (0.0d > doubleValue || doubleValue > 1.0d) {
                        w82.h("[RNScreens] Detent values must be within 0.0 and 1.0, got ", doubleValue);
                        throw null;
                    }
                }
                List list2 = this.a;
                list2.getClass();
                if (list2.equals(us.B0(us.G0(us.J0(list2))))) {
                    return;
                }
                ya.i("[RNScreens] Detents must be sorted in strictly ascending order.");
                throw null;
        }
    }

    public vn0(w22 w22Var) {
        w22Var.getClass();
        List list = w22Var.j;
        if ((w22Var.i & 1) == 1) {
            int i = w22Var.k;
            list.getClass();
            ArrayList arrayList = new ArrayList(ws.T(list));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vs.S();
                    throw null;
                }
                q22 q22Var = (q22) obj;
                if (i2 >= i) {
                    q22Var.getClass();
                    p22 r = q22.r(q22Var);
                    r.k |= 2;
                    r.m = true;
                    q22Var = r.g();
                    if (!q22Var.b()) {
                        throw new qf();
                    }
                }
                arrayList.add(q22Var);
                i2 = i3;
            }
            list = arrayList;
        }
        list.getClass();
        this.a = list;
    }

    public q22 a(int i) {
        return (q22) this.a.get(i);
    }

    public boolean b() {
        List list = this.a;
        return list.size() == 1 && ((Number) list.get(0)).doubleValue() == -1.0d;
    }

    public int c(int i) {
        return (int) (((Number) this.a.get(r2.size() - 1)).doubleValue() * i);
    }
}
