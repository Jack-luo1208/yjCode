package defpackage;

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vl2 implements zl2 {
    public final g8 a;
    public boolean b;
    public Bundle c;
    public final qz2 d;

    public vl2(g8 g8Var, ee3 ee3Var) {
        g8Var.getClass();
        this.a = g8Var;
        this.d = new qz2(new qu0(1, ee3Var));
    }

    @Override // defpackage.zl2
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((wl2) this.d.getValue()).d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((ul2) entry.getValue()).e.a();
            if (!a21.h(a, Bundle.EMPTY)) {
                bundle.putBundle(str, a);
            }
        }
        this.b = false;
        return bundle;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle e = this.a.e("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (e != null) {
            bundle.putAll(e);
        }
        this.c = bundle;
        this.b = true;
    }
}
