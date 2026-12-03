package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c72 implements xw {
    public oc0 h;

    @Override // defpackage.ww
    public final List v(sw0 sw0Var) {
        sw0Var.getClass();
        oc0 oc0Var = this.h;
        if (oc0Var == null) {
            return zc0.h;
        }
        List<vw> v = oc0Var.v(sw0Var);
        ArrayList arrayList = new ArrayList();
        for (vw vwVar : v) {
            try {
                ArrayList arrayList2 = new ArrayList(20);
                String str = vwVar.a;
                String str2 = vwVar.b;
                f00.l(str);
                f00.n(str2, str);
                arrayList2.add(str);
                arrayList2.add(yx2.f1(str2).toString());
                arrayList.add(vwVar);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // defpackage.ww
    public final void y(sw0 sw0Var, List list) {
        sw0Var.getClass();
        oc0 oc0Var = this.h;
        if (oc0Var != null) {
            oc0Var.y(sw0Var, list);
        }
    }
}
