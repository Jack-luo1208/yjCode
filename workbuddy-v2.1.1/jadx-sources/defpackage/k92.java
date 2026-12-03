package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k92 implements LifecycleEventListener, ActivityEventListener {
    public final WeakReference h;

    public k92(xa xaVar) {
        this.h = new WeakReference(xaVar);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        activity.getClass();
        xa xaVar = (xa) this.h.get();
        if (xaVar != null) {
            xaVar.l.h.c(i, i2, intent);
            ao1 ao1Var = xaVar.i;
            zt1 zt1Var = new zt1(i, i2, intent);
            ao1Var.getClass();
            af0 af0Var = af0.n;
            if (ao1Var.c(af0Var, activity, zt1Var)) {
                return;
            }
            Iterator it = ao1Var.iterator();
            while (it.hasNext()) {
                ((xn1) it.next()).e(af0Var, activity, zt1Var);
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        xa xaVar = (xa) this.h.get();
        if (xaVar != null) {
            Activity b = xaVar.b();
            if (b != null) {
                if (!(b instanceof x7)) {
                    Activity b2 = xaVar.b();
                    w82.d(st2.j("Current Activity is of incorrect class, expected AppCompatActivity, received ", b2 != null ? b2.getLocalClassName() : null));
                    return;
                }
                q3 q3Var = xaVar.l;
                q3Var.getClass();
                ib ibVar = q3Var.h;
                ibVar.getClass();
                rz rzVar = new rz((x7) b);
                ArrayList<String> arrayList = (ArrayList) ibVar.h;
                arrayList.getClass();
                Bundle bundle = (Bundle) rzVar.j;
                bundle.putStringArrayList("launchedKeys", arrayList);
                HashMap hashMap = (HashMap) ibVar.d;
                hashMap.getClass();
                Pair[] pairArr = (Pair[]) tj1.r0(hashMap).toArray(new Pair[0]);
                bundle.putBundle("keyToRequestCode", m83.e((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
                HashMap hashMap2 = (HashMap) ibVar.g;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    if (((ArrayList) ibVar.h).contains((String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Pair[] pairArr2 = (Pair[]) tj1.r0(linkedHashMap).toArray(new Pair[0]);
                bundle.putBundle("keyToParamsForFallbackCallback", m83.e((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length)));
                Bundle bundle2 = (Bundle) ibVar.i;
                bundle2.getClass();
                bundle.putBundle("pendingResult", bundle2);
                Random random = (Random) ibVar.b;
                random.getClass();
                bundle.putSerializable("random", random);
                SharedPreferences.Editor edit = ((SharedPreferences) rzVar.i).edit();
                Parcel obtain = Parcel.obtain();
                obtain.writeBundle(bundle);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                String encodeToString = Base64.encodeToString(marshall, 0);
                encodeToString.getClass();
                edit.putString("bundle", encodeToString);
                edit.putLong("expire", new Date().getTime() + 300000);
                edit.commit();
            }
            xaVar.i.l(af0.l);
            xaVar.e = true;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        xa xaVar = (xa) this.h.get();
        if (xaVar != null) {
            xaVar.i.l(af0.k);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        xa xaVar = (xa) this.h.get();
        if (xaVar != null) {
            ao1 ao1Var = xaVar.i;
            Activity b = xaVar.b();
            if (b == null) {
                return;
            }
            if (!(b instanceof x7)) {
                Activity b2 = xaVar.b();
                w82.d(st2.j("Current Activity is of incorrect class, expected AppCompatActivity, received ", b2 != null ? b2.getLocalClassName() : null));
                return;
            }
            if (xaVar.e) {
                xaVar.e = false;
                ao1Var.p();
            }
            q3 q3Var = xaVar.l;
            x7 x7Var = (x7) b;
            q3Var.getClass();
            m9 m9Var = q3Var.j;
            m9Var.getClass();
            m9Var.j = new WeakReference(x7Var);
            x7Var.runOnUiThread(new z7(m9Var, 1, x7Var));
            ao1Var.l(af0.j);
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        xa xaVar = (xa) this.h.get();
        if (xaVar != null) {
            ao1 ao1Var = xaVar.i;
            ao1Var.getClass();
            af0 af0Var = af0.m;
            if (ao1Var.c(af0Var, intent, null)) {
                return;
            }
            Iterator it = ao1Var.iterator();
            while (it.hasNext()) {
            }
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onUserLeaveHint(Activity activity) {
        activity.getClass();
        xa xaVar = (xa) this.h.get();
        if (xaVar != null) {
            xaVar.i.l(af0.o);
        }
    }
}
