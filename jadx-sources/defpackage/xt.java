package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class xt implements lu1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x7 b;

    public /* synthetic */ xt(x7 x7Var, int i) {
        this.a = i;
        this.b = x7Var;
    }

    @Override // defpackage.lu1
    public final void a() {
        int i = this.a;
        x7 x7Var = this.b;
        switch (i) {
            case 0:
                Bundle e = ((g8) x7Var.l.k).e("android:support:activity-result");
                if (e != null) {
                    yt ytVar = x7Var.r;
                    HashMap hashMap = ytVar.b;
                    HashMap hashMap2 = ytVar.a;
                    Bundle bundle = ytVar.g;
                    ArrayList<Integer> integerArrayList = e.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = e.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ytVar.d = e.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        bundle.putAll(e.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                        for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                            String str = stringArrayList.get(i2);
                            if (hashMap.containsKey(str)) {
                                Integer num = (Integer) hashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    hashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i2);
                            num2.intValue();
                            String str2 = stringArrayList.get(i2);
                            hashMap2.put(num2, str2);
                            ytVar.b.put(str2, num2);
                        }
                        break;
                    }
                }
                break;
            default:
                fp0 fp0Var = (fp0) x7Var.z.i;
                fp0Var.x.b(fp0Var, fp0Var, null);
                break;
        }
    }
}
