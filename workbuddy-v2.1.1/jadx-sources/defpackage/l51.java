package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class l51 implements jr0 {
    public final /* synthetic */ int h;
    public final wn1 i;

    public /* synthetic */ l51(wn1 wn1Var, int i) {
        this.h = i;
        this.i = wn1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        wn1 wn1Var = this.i;
        switch (i) {
            case 0:
                return new m51(wn1Var);
            case 1:
                vn0 vn0Var = wn1Var.n;
                if (vn0Var == null) {
                    String str = wn1Var.getName().h;
                    str.getClass();
                    ka1.c(str, " were not set before querying module content", "Dependencies of module ");
                    return null;
                }
                List list = vn0Var.a;
                wn1Var.H0();
                list.contains(wn1Var);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((wn1) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(ws.T(list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    cw1 cw1Var = ((wn1) it2.next()).o;
                    cw1Var.getClass();
                    arrayList.add(cw1Var);
                }
                return new gu(arrayList, "CompositeProvider@ModuleDescriptor for " + wn1Var.getName());
            default:
                return wn1Var.Q(ax2.i).n;
        }
    }
}
