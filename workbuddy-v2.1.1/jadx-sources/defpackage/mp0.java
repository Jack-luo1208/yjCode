package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mp0 implements k3 {
    public final /* synthetic */ int h;
    public final /* synthetic */ up0 i;

    public /* synthetic */ mp0(vp0 vp0Var, int i) {
        this.h = i;
        this.i = vp0Var;
    }

    @Override // defpackage.k3
    public final void a(Object obj) {
        int i = this.h;
        up0 up0Var = this.i;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                }
                qp0 qp0Var = (qp0) up0Var.F.pollFirst();
                if (qp0Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = qp0Var.h;
                    if (up0Var.c.e(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    }
                }
                break;
            case 1:
                j3 j3Var = (j3) obj;
                qp0 qp0Var2 = (qp0) up0Var.F.pollLast();
                if (qp0Var2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = qp0Var2.h;
                    int i3 = qp0Var2.i;
                    dp0 e = up0Var.c.e(str2);
                    if (e == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        e.x(i3, j3Var.h, j3Var.i);
                        break;
                    }
                }
            default:
                j3 j3Var2 = (j3) obj;
                qp0 qp0Var3 = (qp0) up0Var.F.pollFirst();
                if (qp0Var3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = qp0Var3.h;
                    int i4 = qp0Var3.i;
                    dp0 e2 = up0Var.c.e(str3);
                    if (e2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        e2.x(i4, j3Var2.h, j3Var2.i);
                        break;
                    }
                }
        }
    }
}
