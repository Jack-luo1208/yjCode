package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a4 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ e4 h;
    public final /* synthetic */ b4 i;

    public a4(b4 b4Var, e4 e4Var) {
        this.i = b4Var;
        this.h = e4Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        b4 b4Var = this.i;
        DialogInterface.OnClickListener onClickListener = b4Var.p;
        e4 e4Var = this.h;
        onClickListener.onClick(e4Var.b, i);
        if (b4Var.r) {
            return;
        }
        e4Var.b.dismiss();
    }
}
