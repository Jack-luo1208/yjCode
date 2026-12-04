package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ic1 {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;

    public ic1(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = new ArrayList(0);
        this.c = new ArrayList(0);
        this.d = new ArrayList(0);
        this.e = new ArrayList();
        this.f = new ArrayList(0);
        this.g = new ArrayList(0);
        gn1.a.getClass();
        List a = fn1.a();
        ArrayList arrayList = new ArrayList(ws.T(a));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            arrayList.add(new y51());
        }
        this.h = arrayList;
    }
}
