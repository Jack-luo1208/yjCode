package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m13 {
    public p73 a(k63 k63Var, List list) {
        k63Var.getClass();
        list.getClass();
        List parameters = k63Var.getParameters();
        parameters.getClass();
        h73 h73Var = (h73) us.r0(parameters);
        if (h73Var != null) {
            int i = 1;
            if (h73Var.D()) {
                List parameters2 = k63Var.getParameters();
                parameters2.getClass();
                ArrayList arrayList = new ArrayList(ws.T(parameters2));
                Iterator it = parameters2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((h73) it.next()).s());
                }
                return new dx2(i, tj1.s0(us.M0(arrayList, list)));
            }
        }
        return new tz0((h73[]) parameters.toArray(new h73[0]), (m73[]) list.toArray(new m73[0]), false);
    }
}
