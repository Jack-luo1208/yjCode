package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xq {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public xq(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            hf1 hf1Var = (hf1) entry.getValue();
            List list = (List) this.a.get(hf1Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(hf1Var, list);
            }
            list.add((yq) entry.getKey());
        }
    }

    public static void a(List list, nf1 nf1Var, hf1 hf1Var, mf1 mf1Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                yq yqVar = (yq) list.get(size);
                Method method = yqVar.b;
                try {
                    int i = yqVar.a;
                    if (i == 0) {
                        method.invoke(mf1Var, null);
                    } else if (i == 1) {
                        method.invoke(mf1Var, nf1Var);
                    } else if (i == 2) {
                        method.invoke(mf1Var, nf1Var, hf1Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    w82.l("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
