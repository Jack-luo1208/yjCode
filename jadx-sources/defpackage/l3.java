package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l3 extends f00 {
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l3(int i) {
        super(5);
        this.p = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f00
    public a2 L(x7 x7Var, Intent intent) {
        switch (this.p) {
            case 0:
                String[] strArr = (String[]) intent;
                if (strArr.length == 0) {
                    return new a2(ad0.h);
                }
                for (String str : strArr) {
                    if (str == null) {
                        ya.v("permission must be non-null");
                    } else if (((Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? x7Var.checkPermission(str, Process.myPid(), Process.myUid()) : new at1(x7Var).a.areNotificationsEnabled() ? 0 : -1) == 0) {
                    }
                    return null;
                }
                int j0 = uj1.j0(strArr.length);
                if (j0 < 16) {
                    j0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new a2(linkedHashMap);
            default:
                return super.L(x7Var, intent);
        }
    }

    @Override // defpackage.f00
    public final Object X(int i, Intent intent) {
        switch (this.p) {
            case 0:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i2 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i2 == 0));
                        }
                        break;
                    }
                }
                break;
        }
        return new j3(i, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f00
    public final Intent s(x7 x7Var, Intent intent) {
        Bundle bundleExtra;
        switch (this.p) {
            case 0:
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) intent);
                putExtra.getClass();
                return putExtra;
            case 1:
                return intent;
            default:
                h11 h11Var = (h11) intent;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent3 = h11Var.i;
                if (intent3 != null && (bundleExtra = intent3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent3.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        h11Var = new h11(h11Var.h, null, h11Var.j, h11Var.k);
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", h11Var);
                if (up0.L(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent2);
                }
                return intent2;
        }
    }
}
