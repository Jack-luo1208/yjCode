package defpackage;

import android.os.Bundle;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class qn1 {
    public WeakReference a = new WeakReference(null);
    public final qz2 b = new qz2(new c7(17, this));

    public abstract un1 a();

    public final xa b() {
        Object obj = this.a.get();
        if (obj != null) {
            return (xa) obj;
        }
        ya.i("You attempted to access the app context before the module was created. Defer accessing the context until after the module initializes.");
        return null;
    }

    public final void c(String str, Bundle bundle) {
        oe0 oe0Var = (oe0) this.b.getValue();
        if (oe0Var != null) {
            oe0Var.d(str, bundle);
        }
    }
}
