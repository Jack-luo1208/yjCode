package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fr1 implements ym1 {
    public si h;
    public boolean i;
    public int j;

    @Override // defpackage.ym1
    public final void b(hm1 hm1Var, boolean z) {
    }

    @Override // defpackage.ym1
    public final boolean d(lm1 lm1Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final void e(Parcelable parcelable) {
        if (parcelable instanceof er1) {
            si siVar = this.h;
            er1 er1Var = (er1) parcelable;
            int i = er1Var.h;
            int size = siVar.T.b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                MenuItem a = siVar.T.a(i2);
                if (i == a.getItemId()) {
                    siVar.o = i;
                    siVar.p = i2;
                    siVar.setCheckedItem(a);
                    break;
                }
                i2++;
            }
            Context context = this.h.getContext();
            rw1 rw1Var = er1Var.i;
            SparseArray sparseArray = new SparseArray(rw1Var.size());
            for (int i3 = 0; i3 < rw1Var.size(); i3++) {
                int keyAt = rw1Var.keyAt(i3);
                ef efVar = (ef) rw1Var.valueAt(i3);
                sparseArray.put(keyAt, efVar != null ? new df(context, efVar) : null);
            }
            si siVar2 = this.h;
            SparseArray sparseArray2 = siVar2.C;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int keyAt2 = sparseArray.keyAt(i4);
                if (sparseArray2.indexOfKey(keyAt2) < 0) {
                    sparseArray2.append(keyAt2, (df) sparseArray.get(keyAt2));
                }
            }
            cr1[] cr1VarArr = siVar2.n;
            if (cr1VarArr != null) {
                for (cr1 cr1Var : cr1VarArr) {
                    if (cr1Var instanceof zq1) {
                        zq1 zq1Var = (zq1) cr1Var;
                        df dfVar = (df) sparseArray2.get(zq1Var.getId());
                        if (dfVar != null) {
                            zq1Var.setBadge(dfVar);
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.ym1
    public final boolean g(lm1 lm1Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final int getId() {
        return this.j;
    }

    @Override // defpackage.ym1
    public final void i(Context context, hm1 hm1Var) {
        this.h.b(hm1Var);
    }

    @Override // defpackage.ym1
    public final void j(boolean z) {
        br1 br1Var;
        int i;
        ne neVar;
        if (this.i) {
            return;
        }
        si siVar = this.h;
        if (z) {
            siVar.a();
            return;
        }
        br1 br1Var2 = siVar.T;
        if (br1Var2 == null || siVar.n == null) {
            return;
        }
        siVar.S.i = true;
        br1Var2.b();
        siVar.S.i = false;
        if (siVar.n != null && (br1Var = siVar.T) != null && br1Var.b.size() == siVar.n.length) {
            for (0; i < siVar.n.length; i + 1) {
                if (!(siVar.T.a(i) instanceof p80) || (siVar.n[i] instanceof wq1)) {
                    i = ((siVar.T.a(i) instanceof p80) || !((siVar.T.a(i).hasSubMenu() && !(siVar.n[i] instanceof gr1)) || ((siVar.T.a(i).hasSubMenu() || (siVar.n[i] instanceof zq1)) ? false : true))) ? i + 1 : 0;
                }
            }
            int i2 = siVar.o;
            int size = siVar.T.b.size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItem a = siVar.T.a(i3);
                if (a.isChecked()) {
                    siVar.setCheckedItem(a);
                    siVar.o = a.getItemId();
                    siVar.p = i3;
                }
            }
            if (i2 != siVar.o && (neVar = siVar.h) != null) {
                p53.a(siVar, neVar);
            }
            int i4 = siVar.l;
            boolean z2 = i4 != -1 ? i4 == 0 : siVar.getCurrentVisibleContentItemCount() > 3;
            for (int i5 = 0; i5 < size; i5++) {
                siVar.S.i = true;
                siVar.n[i5].setExpanded(siVar.b0);
                cr1 cr1Var = siVar.n[i5];
                if (cr1Var instanceof zq1) {
                    zq1 zq1Var = (zq1) cr1Var;
                    zq1Var.setLabelVisibilityMode(siVar.l);
                    zq1Var.setItemIconGravity(siVar.m);
                    zq1Var.setItemGravity(siVar.O);
                    zq1Var.setShifting(z2);
                }
                if (siVar.T.a(i5) instanceof lm1) {
                    siVar.n[i5].c((lm1) siVar.T.a(i5));
                }
                siVar.S.i = false;
            }
            return;
        }
        siVar.a();
    }

    @Override // defpackage.ym1
    public final boolean k(jy2 jy2Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final boolean l() {
        return false;
    }

    @Override // defpackage.ym1
    public final Parcelable m() {
        er1 er1Var = new er1();
        er1Var.h = this.h.getSelectedItemId();
        SparseArray<df> badgeDrawables = this.h.getBadgeDrawables();
        rw1 rw1Var = new rw1();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int keyAt = badgeDrawables.keyAt(i);
            df valueAt = badgeDrawables.valueAt(i);
            rw1Var.put(keyAt, valueAt != null ? valueAt.l.a : null);
        }
        er1Var.i = rw1Var;
        return er1Var;
    }
}
