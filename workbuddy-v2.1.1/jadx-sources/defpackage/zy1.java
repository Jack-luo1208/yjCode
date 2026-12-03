package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zy1 {
    public final v63 a;
    public final ArrayList b;
    public final String c;
    public final zy1 d;

    public zy1(v63 v63Var, ArrayList arrayList, String str) {
        this.a = v63Var;
        this.b = arrayList;
        this.c = str;
        zy1 zy1Var = null;
        if (str != null) {
            v63 a = v63Var != null ? v63Var.a() : null;
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                v63 v63Var2 = (v63) it.next();
                arrayList2.add(v63Var2 != null ? v63Var2.a() : null);
            }
            zy1Var = new zy1(a, arrayList2, null);
        }
        this.d = zy1Var;
    }
}
