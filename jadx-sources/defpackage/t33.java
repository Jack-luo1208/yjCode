package defpackage;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t33 implements e3, fm1 {
    public final /* synthetic */ Toolbar h;

    public /* synthetic */ t33(Toolbar toolbar) {
        this.h = toolbar;
    }

    @Override // defpackage.fm1
    public boolean h(hm1 hm1Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.fm1
    public void x(hm1 hm1Var) {
        Toolbar toolbar = this.h;
        b3 b3Var = toolbar.h.A;
        if (b3Var == null || !b3Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.N.j).iterator();
            while (it.hasNext()) {
                ((np0) it.next()).a.t(hm1Var);
            }
        }
        z33 z33Var = toolbar.V;
        if (z33Var != null) {
            z33Var.x(hm1Var);
        }
    }
}
