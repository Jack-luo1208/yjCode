package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x9 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ x9(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        CharSequence convertSelectionToString;
        int i2 = this.h;
        Object obj = this.i;
        switch (i2) {
            case 0:
                z9 z9Var = (z9) obj;
                ca caVar = z9Var.N;
                caVar.setSelection(i);
                if (caVar.getOnItemClickListener() != null) {
                    caVar.performItemClick(view, i, z9Var.K.getItemId(i));
                }
                z9Var.dismiss();
                break;
            case 1:
                xj1 xj1Var = (xj1) obj;
                rg1 rg1Var = xj1Var.l;
                convertSelectionToString = xj1Var.convertSelectionToString(i < 0 ? !rg1Var.G.isShowing() ? null : rg1Var.j.getSelectedItem() : xj1Var.getAdapter().getItem(i));
                xj1Var.setText(convertSelectionToString, false);
                AdapterView.OnItemClickListener onItemClickListener = xj1Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !rg1Var.G.isShowing() ? null : rg1Var.j.getSelectedView();
                        i = !rg1Var.G.isShowing() ? -1 : rg1Var.j.getSelectedItemPosition();
                        j = !rg1Var.G.isShowing() ? Long.MIN_VALUE : rg1Var.j.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(rg1Var.j, view, i, j);
                }
                rg1Var.dismiss();
                break;
            default:
                ((fz) obj).n(i);
                break;
        }
    }
}
