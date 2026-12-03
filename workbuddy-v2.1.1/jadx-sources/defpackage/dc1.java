package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dc1 {
    public final ArrayList a;
    public final ArrayList b;

    public dc1(int i) {
        switch (i) {
            case 2:
                this.a = new ArrayList();
                this.b = new ArrayList();
                break;
            default:
                this.a = new ArrayList(0);
                this.b = new ArrayList(0);
                break;
        }
    }

    public dc1(int i, String str, pc1 pc1Var) {
        str.getClass();
        this.a = new ArrayList(1);
        gn1.a.getClass();
        List a = fn1.a();
        ArrayList arrayList = new ArrayList(ws.T(a));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            arrayList.add(new i71());
        }
        this.b = arrayList;
    }
}
