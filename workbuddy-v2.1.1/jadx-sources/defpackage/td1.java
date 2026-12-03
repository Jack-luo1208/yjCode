package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class td1 implements jr0 {
    public final /* synthetic */ int h;
    public final ud1 i;

    public /* synthetic */ td1(ud1 ud1Var, int i) {
        this.h = i;
        this.i = ud1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        ud1 ud1Var = this.i;
        switch (i) {
            case 0:
                if (t40.f(ud1Var) == null) {
                    return null;
                }
                ((v31) ud1Var.n.i).w.getClass();
                return null;
            case 1:
                eg2 eg2Var = ud1Var.o;
                ArrayList typeParameters = eg2Var.getTypeParameters();
                ArrayList arrayList = new ArrayList(ws.T(typeParameters));
                Iterator it = typeParameters.iterator();
                while (it.hasNext()) {
                    tg2 tg2Var = (tg2) it.next();
                    h73 d = ((j73) ud1Var.q.j).d(tg2Var);
                    if (d == null) {
                        throw new AssertionError("Parameter " + tg2Var + " surely belongs to class " + eg2Var + ", so it must be resolved");
                    }
                    arrayList.add(d);
                }
                return arrayList;
            default:
                return tx2.r(ud1Var);
        }
    }
}
