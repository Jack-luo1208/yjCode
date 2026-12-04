package defpackage;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wy extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wy(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                py2 py2Var = (py2) obj;
                py2Var.h = true;
                py2Var.notifyDataSetChanged();
                break;
            default:
                rg1 rg1Var = (rg1) obj;
                if (rg1Var.G.isShowing()) {
                    rg1Var.a();
                    break;
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                py2 py2Var = (py2) obj;
                py2Var.h = false;
                py2Var.notifyDataSetInvalidated();
                break;
            default:
                ((rg1) obj).dismiss();
                break;
        }
    }
}
