package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bo1 {
    public final HashMap a = new HashMap();
    public final ArrayList b;
    public volatile boolean c;

    public bo1(ArrayList arrayList, List list) {
        new HashMap();
        this.b = new ArrayList();
        this.c = false;
        new WeakReference(null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l11 l11Var = (l11) it.next();
            Iterator it2 = l11Var.a().iterator();
            while (it2.hasNext()) {
                this.a.put((Class) it2.next(), l11Var);
            }
        }
        Iterator it3 = list.iterator();
        if (it3.hasNext()) {
            throw st2.d(it3);
        }
    }

    public final void a() {
        ArrayList arrayList = new ArrayList(this.a.values());
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            l11 l11Var = (l11) ((WeakReference) it.next()).get();
            if (l11Var != null) {
                arrayList.add(l11Var);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((l11) it2.next()).b(this);
        }
    }
}
