package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.lifecycle.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ul2 {
    public static final Class[] f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final zl2 e;

    public ul2() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new lp0(1, this);
    }

    public ul2(HashMap hashMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new lp0(1, this);
        linkedHashMap.putAll(hashMap);
    }

    public static Bundle a(ul2 ul2Var) {
        LinkedHashMap linkedHashMap = ul2Var.a;
        for (Map.Entry entry : tj1.t0(ul2Var.b).entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((zl2) entry.getValue()).a();
            str.getClass();
            if (a != null) {
                for (int i = 0; i < 29; i++) {
                    Class cls = f[i];
                    cls.getClass();
                    if (!cls.isInstance(a)) {
                    }
                }
                ya.s(a.getClass(), " into saved state", "Can't put value with type ");
                return null;
            }
            Object obj = ul2Var.c.get(str);
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar != null) {
                bVar.f(a);
            } else {
                linkedHashMap.put(str, a);
            }
            if (ul2Var.d.get(str) != null) {
                ya.a();
                return null;
            }
        }
        Set<String> keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str2 : keySet) {
            arrayList.add(str2);
            arrayList2.add(linkedHashMap.get(str2));
        }
        return m83.e(new Pair("keys", arrayList), new Pair("values", arrayList2));
    }
}
