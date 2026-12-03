package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pc0 extends yb0 {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public pc0(EditText editText) {
        this.b = new WeakReference(editText);
    }

    public pc0(oz2 oz2Var) {
        this.b = new WeakReference(oz2Var);
    }

    @Override // defpackage.yb0
    public void a() {
        switch (this.a) {
            case 1:
                oz2 oz2Var = (oz2) this.b.get();
                if (oz2Var != null) {
                    oz2Var.c();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.yb0
    public final void b() {
        int i = this.a;
        WeakReference weakReference = this.b;
        switch (i) {
            case 0:
                qc0.a((EditText) weakReference.get(), 1);
                break;
            default:
                oz2 oz2Var = (oz2) weakReference.get();
                if (oz2Var != null) {
                    oz2Var.c();
                    break;
                }
                break;
        }
    }
}
