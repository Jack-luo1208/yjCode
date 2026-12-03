package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lh4;", "Lu60;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "n20", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class h4 extends u60 implements DialogInterface.OnClickListener {
    public final v60 u0;

    public h4() {
        this.u0 = null;
    }

    public h4(v60 v60Var, Bundle bundle) {
        this.u0 = v60Var;
        U(bundle);
    }

    @Override // defpackage.u60
    public final Dialog X() {
        x7 Q = Q();
        Bundle bundle = this.m;
        if (bundle == null) {
            ya.p(this, " does not have any arguments.", "Fragment ");
            return null;
        }
        TypedArray obtainStyledAttributes = Q.obtainStyledAttributes(b42.j);
        obtainStyledAttributes.getClass();
        boolean hasValue = obtainStyledAttributes.hasValue(117);
        obtainStyledAttributes.recycle();
        if (!hasValue) {
            AlertDialog.Builder builder = new AlertDialog.Builder(Q);
            if (bundle.containsKey("title")) {
                String string = bundle.getString("title");
                f73.i(string);
                builder.setCustomTitle(n20.E(Q, string));
            }
            if (bundle.containsKey("button_positive")) {
                builder.setPositiveButton(bundle.getString("button_positive"), this);
            }
            if (bundle.containsKey("button_negative")) {
                builder.setNegativeButton(bundle.getString("button_negative"), this);
            }
            if (bundle.containsKey("button_neutral")) {
                builder.setNeutralButton(bundle.getString("button_neutral"), this);
            }
            if (bundle.containsKey("message")) {
                builder.setMessage(bundle.getString("message"));
            }
            if (bundle.containsKey("items")) {
                builder.setItems(bundle.getCharSequenceArray("items"), this);
            }
            AlertDialog create = builder.create();
            create.getClass();
            return create;
        }
        f4 f4Var = new f4(Q);
        b4 b4Var = (b4) f4Var.j;
        if (bundle.containsKey("title")) {
            String string2 = bundle.getString("title");
            f73.i(string2);
            b4Var.e = n20.E(Q, string2);
        }
        if (bundle.containsKey("button_positive")) {
            b4Var.g = bundle.getString("button_positive");
            b4Var.h = this;
        }
        if (bundle.containsKey("button_negative")) {
            b4Var.i = bundle.getString("button_negative");
            b4Var.j = this;
        }
        if (bundle.containsKey("button_neutral")) {
            b4Var.k = bundle.getString("button_neutral");
            b4Var.l = this;
        }
        if (bundle.containsKey("message")) {
            b4Var.f = bundle.getString("message");
        }
        if (bundle.containsKey("items")) {
            b4Var.n = bundle.getCharSequenceArray("items");
            b4Var.p = this;
        }
        return f4Var.j();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.getClass();
        v60 v60Var = this.u0;
        if (v60Var != null) {
            v60Var.onClick(dialogInterface, i);
        }
    }

    @Override // defpackage.u60, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        v60 v60Var = this.u0;
        if (v60Var != null) {
            v60Var.onDismiss(dialogInterface);
        }
    }
}
