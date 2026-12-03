package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class so1 implements py1 {
    public final LinkedList a;

    public so1(ArrayList arrayList) {
        this.a = new LinkedList(arrayList);
    }

    @Override // defpackage.py1
    public final j10 a(Bitmap bitmap, px1 px1Var) {
        LinkedList linkedList = this.a;
        px1Var.getClass();
        j10 j10Var = null;
        try {
            Iterator it = linkedList.iterator();
            j10 j10Var2 = null;
            while (it.hasNext()) {
                j10Var = ((py1) it.next()).a(j10Var2 != null ? (Bitmap) j10Var2.u() : bitmap, px1Var);
                j10.n(j10Var2);
                j10Var2 = j10Var.clone();
            }
            if (j10Var != null) {
                j10 clone = j10Var.clone();
                j10Var.close();
                return clone;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + linkedList.size()).toString());
        } catch (Throwable th) {
            j10.n(null);
            throw th;
        }
    }

    @Override // defpackage.py1
    public final gm b() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(ws.T(linkedList));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((py1) it.next()).b());
        }
        return new oo1(arrayList);
    }

    @Override // defpackage.py1
    public final String getName() {
        return jv1.g("MultiPostProcessor (", us.o0(this.a, ",", null, null, null, 62), ")");
    }
}
