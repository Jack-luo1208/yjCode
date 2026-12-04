package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lh implements DialogInterface.OnClickListener {
    public final /* synthetic */ int h = 1;
    public final Object i;

    public lh(gl0 gl0Var) {
        this.i = gl0Var;
    }

    public lh(mh mhVar) {
        this.i = new WeakReference(mhVar);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.h;
        Object obj = this.i;
        switch (i2) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((mh) weakReference.get()).g(true);
                    break;
                }
                break;
            default:
                ((gl0) obj).w0.g(true);
                break;
        }
    }
}
