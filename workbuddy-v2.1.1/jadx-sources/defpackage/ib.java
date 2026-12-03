package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.a;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ib {
    public final Object a;
    public Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public final Object i;

    public ib(w40 w40Var, hp1 hp1Var, k00 k00Var, vn0 vn0Var, zb3 zb3Var, tg tgVar, i50 i50Var, g43 g43Var, List list) {
        hp1Var.getClass();
        k00Var.getClass();
        zb3Var.getClass();
        tgVar.getClass();
        list.getClass();
        this.a = w40Var;
        this.b = hp1Var;
        this.c = k00Var;
        this.d = vn0Var;
        this.e = zb3Var;
        this.f = tgVar;
        this.g = i50Var;
        this.h = new g43(this, g43Var, list, "Deserializer for \"" + k00Var.getName() + '\"', i50Var != null ? i50Var.l() : "[container not found]");
        this.i = new nl1(this);
    }

    public ib(xa xaVar) {
        this.a = xaVar;
        this.b = new Random();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.h = new ArrayList();
        this.f = new HashMap();
        this.g = new HashMap();
        this.i = new Bundle();
    }

    public ib a(k00 k00Var, List list, hp1 hp1Var, vn0 vn0Var, zb3 zb3Var, tg tgVar) {
        list.getClass();
        hp1Var.getClass();
        zb3Var.getClass();
        tgVar.getClass();
        w40 w40Var = (w40) this.a;
        int i = tgVar.b;
        if ((i != 1 || tgVar.c < 4) && i <= 1) {
            zb3Var = (zb3) this.e;
        }
        return new ib(w40Var, hp1Var, k00Var, vn0Var, zb3Var, tgVar, (i50) this.g, (g43) this.h, list);
    }

    public void c(int i, int i2, Intent intent) {
        a aVar;
        String str = (String) ((HashMap) this.c).get(Integer.valueOf(i));
        if (str == null) {
            return;
        }
        eb ebVar = (eb) ((HashMap) this.f).get(str);
        HashMap hashMap = (HashMap) this.g;
        fb fbVar = (fb) ((HashMap) this.e).get(str);
        if1 if1Var = (fbVar == null || (aVar = fbVar.a) == null) ? null : aVar.d;
        if ((ebVar != null ? ebVar.b : null) != null && ((ArrayList) this.h).contains(str)) {
            Object obj = hashMap.get(str);
            obj.getClass();
            ebVar.b.a(ebVar.c.H((Serializable) obj, i2, intent));
            ((ArrayList) this.h).remove(str);
            return;
        }
        if (if1Var == null || if1Var.compareTo(if1.k) < 0 || ebVar == null || !((ArrayList) this.h).contains(str)) {
            ((Bundle) this.i).putParcelable(str, new j3(i2, intent));
            return;
        }
        Object obj2 = hashMap.get(str);
        obj2.getClass();
        ebVar.c.H((Serializable) obj2, i2, intent);
        ((ArrayList) this.h).remove(str);
    }

    public x7 d() {
        Activity b = ((xa) this.a).b();
        x7 x7Var = b instanceof x7 ? (x7) b : null;
        if (x7Var != null) {
            return x7Var;
        }
        ya.i("Current Activity is not available at the moment");
        return null;
    }

    public void e(int i, oc0 oc0Var, zh0 zh0Var) {
        Intent intent;
        Bundle bundle;
        int i2;
        Parcelable parcelableExtra;
        int i3;
        Object parcelableExtra2;
        d();
        List list = zh0Var.i;
        if (zh0Var.k == hx1.h) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            String str = (String) us.k0(list);
            if (str == null) {
                str = "*/*";
            }
            intent.setType(str);
            if (list.size() > 1) {
                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) list.toArray(new String[0]));
            }
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", zh0Var.j);
        } else {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            intent.putExtra("android.provider.extra.INITIAL_URI", zh0Var.h);
        }
        if (intent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = intent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode == -1837081951) {
                i2 = i;
                if (action.equals("androidx.activity.result.contract.action.REQUEST_PERMISSIONS")) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    ij.Q(d(), stringArrayExtra, i2);
                    return;
                }
                d().startActivityForResult(intent, i2, bundle2);
            }
            if (hashCode == -591152331 && action.equals("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")) {
                if (i4 >= 33) {
                    parcelableExtra2 = intent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", h11.class);
                    parcelableExtra = (Parcelable) parcelableExtra2;
                } else {
                    parcelableExtra = intent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                }
                parcelableExtra.getClass();
                h11 h11Var = (h11) parcelableExtra;
                try {
                    i3 = i;
                    try {
                        d().startIntentSenderForResult(h11Var.h, i3, h11Var.i, h11Var.j, h11Var.k, 0, bundle2);
                        return;
                    } catch (IntentSender.SendIntentException e) {
                        e = e;
                        new Handler(Looper.getMainLooper()).post(new db(this, i3, e, 0));
                        return;
                    }
                } catch (IntentSender.SendIntentException e2) {
                    e = e2;
                    i3 = i;
                }
            }
        }
        i2 = i;
        d().startActivityForResult(intent, i2, bundle2);
    }

    public hb f(final String str, nf1 nf1Var, oc0 oc0Var, ya yaVar) {
        int i;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.c;
        a h = nf1Var.h();
        ((HashMap) this.f).put(str, new eb(yaVar, null, oc0Var));
        HashMap hashMap3 = (HashMap) this.d;
        if (hashMap3.get(str) == null) {
            int nextInt = ((Random) this.b).nextInt(2147418112);
            while (true) {
                i = nextInt + WorkletsWebSocket.MAX_HANDSHAKE_BYTES;
                if (!hashMap2.containsKey(Integer.valueOf(i))) {
                    break;
                }
                nextInt = ((Random) this.b).nextInt(2147418112);
            }
            hashMap2.put(Integer.valueOf(i), str);
            hashMap3.put(str, Integer.valueOf(i));
        }
        lf1 lf1Var = new lf1() { // from class: bb
            @Override // defpackage.lf1
            public final void d(nf1 nf1Var2, hf1 hf1Var) {
                Parcelable parcelable;
                Object parcelable2;
                Parcelable parcelable3;
                Object parcelable4;
                Integer num;
                ib ibVar = ib.this;
                HashMap hashMap4 = (HashMap) ibVar.f;
                Bundle bundle = (Bundle) ibVar.i;
                int i2 = gb.a[hf1Var.ordinal()];
                String str2 = str;
                if (i2 == 1) {
                    eb ebVar = (eb) hashMap4.get(str2);
                    if (ebVar == null) {
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 33) {
                        parcelable2 = bundle.getParcelable(str2, j3.class);
                        parcelable = (Parcelable) parcelable2;
                    } else {
                        parcelable = bundle.getParcelable(str2);
                    }
                    j3 j3Var = (j3) parcelable;
                    if (j3Var != null) {
                        bundle.remove(str2);
                        Object obj = ((HashMap) ibVar.g).get(str2);
                        obj.getClass();
                        ci0 H = ebVar.c.H((Serializable) obj, j3Var.h, j3Var.i);
                        k3 k3Var = ebVar.b;
                        if (k3Var != null) {
                            k3Var.a(H);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i2 != 2) {
                    return;
                }
                HashMap hashMap5 = (HashMap) ibVar.e;
                if (!((ArrayList) ibVar.h).contains(str2) && (num = (Integer) ((HashMap) ibVar.d).remove(str2)) != null) {
                }
                hashMap4.remove(str2);
                if (bundle.containsKey(str2)) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        parcelable4 = bundle.getParcelable(str2, j3.class);
                        parcelable3 = (Parcelable) parcelable4;
                    } else {
                        parcelable3 = bundle.getParcelable(str2);
                    }
                    Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + " : " + parcelable3);
                    bundle.remove(str2);
                }
                fb fbVar = (fb) hashMap5.get(str2);
                if (fbVar != null) {
                    ArrayList arrayList = fbVar.b;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        fbVar.a.f((lf1) it.next());
                    }
                    arrayList.clear();
                }
            }
        };
        fb fbVar = (fb) hashMap.get(str);
        if (fbVar == null) {
            fbVar = new fb(h);
        }
        fbVar.a.a(lf1Var);
        fbVar.b.add(lf1Var);
        hashMap.put(str, fbVar);
        return new hb(oc0Var, this, str, yaVar);
    }

    public void g(x7 x7Var) {
        LinkedHashMap linkedHashMap;
        qz2 qz2Var = (qz2) new rz(x7Var).k;
        ArrayList<String> stringArrayList = ((Bundle) qz2Var.getValue()).getStringArrayList("launchedKeys");
        if (stringArrayList != null) {
            this.h = stringArrayList;
        }
        Bundle bundle = ((Bundle) qz2Var.getValue()).getBundle("keyToParamsForFallbackCallback");
        LinkedHashMap linkedHashMap2 = null;
        if (bundle != null) {
            Set<String> keySet = bundle.keySet();
            keySet.getClass();
            int j0 = uj1.j0(ws.T(keySet));
            if (j0 < 16) {
                j0 = 16;
            }
            linkedHashMap = new LinkedHashMap(j0);
            for (Object obj : keySet) {
                String str = (String) obj;
                Serializable serializable = Build.VERSION.SDK_INT >= 33 ? bundle.getSerializable(str, Serializable.class) : bundle.getSerializable(str);
                if (serializable == null) {
                    w82.r(jv1.g("For a key '", str, "' there should be a serializable class available"));
                    return;
                }
                linkedHashMap.put(obj, serializable);
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            ((HashMap) this.g).putAll(linkedHashMap);
        }
        Bundle bundle2 = ((Bundle) qz2Var.getValue()).getBundle("pendingResult");
        if (bundle2 != null) {
            ((Bundle) this.i).putAll(bundle2);
        }
        Bundle bundle3 = (Bundle) qz2Var.getValue();
        Serializable serializable2 = Build.VERSION.SDK_INT >= 33 ? bundle3.getSerializable("random", Serializable.class) : bundle3.getSerializable("random");
        if (serializable2 != null) {
            this.b = (Random) serializable2;
        }
        Bundle bundle4 = ((Bundle) qz2Var.getValue()).getBundle("keyToRequestCode");
        if (bundle4 != null) {
            Set<String> keySet2 = bundle4.keySet();
            keySet2.getClass();
            int j02 = uj1.j0(ws.T(keySet2));
            linkedHashMap2 = new LinkedHashMap(j02 >= 16 ? j02 : 16);
            for (Object obj2 : keySet2) {
                linkedHashMap2.put(obj2, Integer.valueOf(bundle4.getInt((String) obj2)));
            }
        }
        if (linkedHashMap2 != null) {
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str2 = (String) entry.getKey();
                int intValue = ((Number) entry.getValue()).intValue();
                ((HashMap) this.d).put(str2, Integer.valueOf(intValue));
                ((HashMap) this.c).put(Integer.valueOf(intValue), str2);
            }
        }
    }
}
