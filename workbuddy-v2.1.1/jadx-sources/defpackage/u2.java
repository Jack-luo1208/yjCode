package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u2 extends qo0 {
    public final /* synthetic */ int q = 0;
    public final /* synthetic */ View r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.r = actionMenuItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(y2 y2Var, y2 y2Var2) {
        super(y2Var2);
        this.r = y2Var;
    }

    @Override // defpackage.qo0
    public final xr2 b() {
        w2 w2Var;
        int i = this.q;
        View view = this.r;
        switch (i) {
            case 0:
                v2 v2Var = ((ActionMenuItemView) view).t;
                if (v2Var == null || (w2Var = ((x2) v2Var).a.B) == null) {
                    return null;
                }
                return w2Var.a();
            default:
                w2 w2Var2 = ((y2) view).k.A;
                if (w2Var2 == null) {
                    return null;
                }
                return w2Var2.a();
        }
    }

    @Override // defpackage.qo0
    public final boolean c() {
        xr2 b;
        int i = this.q;
        View view = this.r;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                gm1 gm1Var = actionMenuItemView.r;
                if (gm1Var == null || !gm1Var.a(actionMenuItemView.o) || (b = b()) == null || !b.c()) {
                }
                break;
            default:
                ((y2) view).k.n();
                break;
        }
        return true;
    }

    @Override // defpackage.qo0
    public boolean d() {
        switch (this.q) {
            case 1:
                b3 b3Var = ((y2) this.r).k;
                if (b3Var.C != null) {
                    return false;
                }
                b3Var.c();
                return true;
            default:
                return super.d();
        }
    }
}
