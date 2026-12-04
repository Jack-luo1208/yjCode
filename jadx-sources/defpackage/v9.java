package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v9 implements ba, DialogInterface.OnClickListener {
    public g4 h;
    public w9 i;
    public CharSequence j;
    public final /* synthetic */ ca k;

    public v9(ca caVar) {
        this.k = caVar;
    }

    @Override // defpackage.ba
    public final boolean c() {
        g4 g4Var = this.h;
        if (g4Var != null) {
            return g4Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.ba
    public final int d() {
        return 0;
    }

    @Override // defpackage.ba
    public final void dismiss() {
        g4 g4Var = this.h;
        if (g4Var != null) {
            g4Var.dismiss();
            this.h = null;
        }
    }

    @Override // defpackage.ba
    public final Drawable e() {
        return null;
    }

    @Override // defpackage.ba
    public final void f(CharSequence charSequence) {
        this.j = charSequence;
    }

    @Override // defpackage.ba
    public final void g(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.ba
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.ba
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.ba
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.ba
    public final void n(int i, int i2) {
        if (this.i == null) {
            return;
        }
        ca caVar = this.k;
        f4 f4Var = new f4(caVar.getPopupContext());
        b4 b4Var = (b4) f4Var.j;
        CharSequence charSequence = this.j;
        if (charSequence != null) {
            b4Var.d = charSequence;
        }
        w9 w9Var = this.i;
        int selectedItemPosition = caVar.getSelectedItemPosition();
        b4Var.o = w9Var;
        b4Var.p = this;
        b4Var.s = selectedItemPosition;
        b4Var.r = true;
        g4 j = f4Var.j();
        this.h = j;
        AlertController$RecycleListView alertController$RecycleListView = j.m.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.h.show();
    }

    @Override // defpackage.ba
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ca caVar = this.k;
        caVar.setSelection(i);
        if (caVar.getOnItemClickListener() != null) {
            caVar.performItemClick(null, i, this.i.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.ba
    public final CharSequence p() {
        return this.j;
    }

    @Override // defpackage.ba
    public final void q(ListAdapter listAdapter) {
        this.i = (w9) listAdapter;
    }
}
