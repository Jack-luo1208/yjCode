package defpackage;

import android.view.MenuItem;
import android.view.Window;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z33 implements x33, fm1 {
    public final /* synthetic */ a43 h;

    @Override // defpackage.fm1
    public boolean h(hm1 hm1Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.x33
    public boolean onMenuItemClick(MenuItem menuItem) {
        return this.h.g.onMenuItemSelected(0, menuItem);
    }

    @Override // defpackage.fm1
    public void x(hm1 hm1Var) {
        a43 a43Var = this.h;
        boolean o = a43Var.f.a.o();
        Window.Callback callback = a43Var.g;
        if (o) {
            callback.onPanelClosed(108, hm1Var);
        } else if (callback.onPreparePanel(0, null, hm1Var)) {
            callback.onMenuOpened(108, hm1Var);
        }
    }
}
