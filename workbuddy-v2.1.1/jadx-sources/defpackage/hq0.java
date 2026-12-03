package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class hq0 {
    public static final lq0 a = new lq0();
    public static final nq0 b;

    static {
        nq0 nq0Var = null;
        try {
            nq0Var = (nq0) rq0.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = nq0Var;
    }

    public static final void a(ArrayList arrayList, int i) {
        arrayList.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
