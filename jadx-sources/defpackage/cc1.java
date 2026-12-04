package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cc1 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d = new ArrayList(0);
    public final ArrayList e;

    public cc1(int i) {
        this.a = i;
        gn1.a.getClass();
        List a = fn1.a();
        ArrayList arrayList = new ArrayList(ws.T(a));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            arrayList.add(new w51());
        }
        this.e = arrayList;
    }
}
