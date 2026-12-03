package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class as2 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public Pair c = new Pair("V", null);

    public as2(jp0 jp0Var, String str, String str2) {
        this.a = str2;
    }

    public final void a(String str, k41... k41VarArr) {
        v63 v63Var;
        str.getClass();
        if (k41VarArr.length == 0) {
            v63Var = null;
        } else {
            oc ocVar = new oc(1, new c7(3, k41VarArr));
            int j0 = uj1.j0(ws.T(ocVar));
            if (j0 < 16) {
                j0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
            Iterator it = ocVar.iterator();
            while (true) {
                pa0 pa0Var = (pa0) it;
                if (!pa0Var.i.hasNext()) {
                    break;
                }
                uz0 uz0Var = (uz0) pa0Var.next();
                linkedHashMap.put(Integer.valueOf(uz0Var.a), (k41) uz0Var.b);
            }
            v63Var = new v63(linkedHashMap);
        }
        this.b.add(new Pair(str, v63Var));
    }

    public final void b(k61 k61Var) {
        k61Var.getClass();
        this.c = new Pair(k61Var.j, null);
    }

    public final void c(String str, k41... k41VarArr) {
        str.getClass();
        oc ocVar = new oc(1, new c7(3, k41VarArr));
        int j0 = uj1.j0(ws.T(ocVar));
        if (j0 < 16) {
            j0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
        Iterator it = ocVar.iterator();
        while (true) {
            pa0 pa0Var = (pa0) it;
            if (!pa0Var.i.hasNext()) {
                this.c = new Pair(str, new v63(linkedHashMap));
                return;
            } else {
                uz0 uz0Var = (uz0) pa0Var.next();
                linkedHashMap.put(Integer.valueOf(uz0Var.a), (k41) uz0Var.b);
            }
        }
    }
}
