package defpackage;

import ai.workbuddy.mobile.MainActivity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v7 implements zl2 {
    public final /* synthetic */ int a;
    public final Object b;

    public v7(MainActivity mainActivity) {
        this.a = 0;
        this.b = mainActivity;
    }

    public v7(g8 g8Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        g8Var.k("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.zl2
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((MainActivity) obj).m().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) obj));
                return bundle2;
        }
    }
}
