package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qe1 implements jr0 {
    public final /* synthetic */ int h;
    public final re1 i;

    public /* synthetic */ qe1(re1 re1Var, int i) {
        this.h = i;
        this.i = re1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        re1 re1Var = this.i;
        switch (i) {
            case 0:
                wn1 wn1Var = re1Var.j;
                wn1Var.H0();
                gu guVar = (gu) wn1Var.r.getValue();
                xo0 xo0Var = re1Var.k;
                guVar.getClass();
                xo0Var.getClass();
                ArrayList arrayList = new ArrayList();
                guVar.b(xo0Var, arrayList);
                return arrayList;
            case 1:
                wn1 wn1Var2 = re1Var.j;
                wn1Var2.H0();
                return Boolean.valueOf(pa3.R((gu) wn1Var2.r.getValue(), re1Var.k));
            default:
                qh1 qh1Var = re1Var.m;
                v91[] v91VarArr = re1.o;
                boolean booleanValue = ((Boolean) pa3.N(qh1Var, v91VarArr[1])).booleanValue();
                xo0 xo0Var2 = re1Var.k;
                wn1 wn1Var3 = re1Var.j;
                if (booleanValue) {
                    return rl1.b;
                }
                List list = (List) pa3.N(re1Var.l, v91VarArr[0]);
                ArrayList arrayList2 = new ArrayList(ws.T(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((zv1) it.next()).c0());
                }
                return m83.n(us.v0(arrayList2, new ky2(wn1Var3, xo0Var2)), "package view scope for " + xo0Var2 + " in " + wn1Var3.getName());
        }
    }
}
