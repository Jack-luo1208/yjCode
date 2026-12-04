package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tp0 implements rp0 {
    public final /* synthetic */ up0 a;

    public tp0(up0 up0Var) {
        this.a = up0Var;
    }

    @Override // defpackage.rp0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean V;
        up0 up0Var = this.a;
        ArrayList arrayList5 = up0Var.n;
        if (up0.L(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + up0Var.a);
        }
        if (up0Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            V = false;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        } else {
            ArrayList arrayList6 = up0Var.d;
            pe peVar = (pe) arrayList6.get(arrayList6.size() - 1);
            up0Var.h = peVar;
            Iterator it = peVar.a.iterator();
            while (it.hasNext()) {
                dp0 dp0Var = ((gq0) it.next()).b;
                if (dp0Var != null) {
                    dp0Var.t = true;
                }
            }
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            V = up0Var.V(arrayList3, arrayList4, null, -1, 0);
        }
        if (!arrayList5.isEmpty() && arrayList3.size() > 0) {
            ((Boolean) arrayList4.get(arrayList3.size() - 1)).getClass();
            LinkedHashSet<dp0> linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(up0.G((pe) it2.next()));
            }
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                qu2 qu2Var = (qu2) it3.next();
                for (dp0 dp0Var2 : linkedHashSet) {
                    qu2Var.getClass();
                }
            }
        }
        return V;
    }
}
