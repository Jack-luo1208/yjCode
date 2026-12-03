package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yt {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public final transient HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ x7 h;

    public yt(x7 x7Var) {
        this.h = x7Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        m3 m3Var = (m3) this.e.get(str);
        if (m3Var != null) {
            k3 k3Var = m3Var.a;
            if (this.d.contains(str)) {
                k3Var.a(m3Var.b.X(i2, intent));
                this.d.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new j3(i2, intent));
        return true;
    }

    public final void b(int i, f00 f00Var, Intent intent) {
        Bundle bundle;
        int i2;
        x7 x7Var = this.h;
        a2 L = f00Var.L(x7Var, intent);
        if (L != null) {
            new Handler(Looper.getMainLooper()).post(new fa(this, i, L, 2));
            return;
        }
        Intent s = f00Var.s(x7Var, intent);
        if (s.getExtras() != null && s.getExtras().getClassLoader() == null) {
            s.setExtrasClassLoader(x7Var.getClassLoader());
        }
        if (s.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = s.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            s.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(s.getAction())) {
            String[] stringArrayExtra = s.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            ij.Q(x7Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(s.getAction())) {
            x7Var.startActivityForResult(s, i, bundle2);
            return;
        }
        h11 h11Var = (h11) s.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            i2 = i;
            try {
                x7Var.startIntentSenderForResult(h11Var.h, i2, h11Var.i, h11Var.j, h11Var.k, 0, bundle2);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new fa(this, i2, e, 3));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final rz c(String str, f00 f00Var, k3 k3Var) {
        int i;
        HashMap hashMap;
        HashMap hashMap2 = this.b;
        if (((Integer) hashMap2.get(str)) == null) {
            m0 m0Var = o52.h;
            int nextInt = o52.h.a().nextInt(2147418112);
            while (true) {
                i = nextInt + WorkletsWebSocket.MAX_HANDSHAKE_BYTES;
                Integer valueOf = Integer.valueOf(i);
                hashMap = this.a;
                if (!hashMap.containsKey(valueOf)) {
                    break;
                }
                m0 m0Var2 = o52.h;
                nextInt = o52.h.a().nextInt(2147418112);
            }
            hashMap.put(Integer.valueOf(i), str);
            hashMap2.put(str, Integer.valueOf(i));
        }
        this.e.put(str, new m3(k3Var, f00Var));
        HashMap hashMap3 = this.f;
        if (hashMap3.containsKey(str)) {
            Object obj = hashMap3.get(str);
            hashMap3.remove(str);
            k3Var.a(obj);
        }
        Bundle bundle = this.g;
        j3 j3Var = (j3) bundle.getParcelable(str);
        if (j3Var != null) {
            bundle.remove(str);
            k3Var.a(f00Var.X(j3Var.h, j3Var.i));
        }
        return new rz((Object) this, str, (Object) f00Var, 2);
    }
}
