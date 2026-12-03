package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class wt implements zl2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x7 b;

    public /* synthetic */ wt(x7 x7Var, int i) {
        this.a = i;
        this.b = x7Var;
    }

    @Override // defpackage.zl2
    public final Bundle a() {
        int i = this.a;
        x7 x7Var = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                yt ytVar = x7Var.r;
                ytVar.getClass();
                HashMap hashMap = ytVar.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ytVar.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) ytVar.g.clone());
                return bundle;
        }
        while (x7.p(x7Var.o())) {
        }
        x7Var.A.d(hf1.ON_STOP);
        return new Bundle();
    }
}
