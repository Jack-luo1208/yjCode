package defpackage;

import java.util.IdentityHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mr2 {
    public static final IdentityHashMap d = new IdentityHashMap();
    public Object a;
    public int b;
    public final ri2 c;

    public mr2(Object obj, ri2 ri2Var, boolean z) {
        obj.getClass();
        this.a = obj;
        this.c = ri2Var;
        this.b = 1;
        if (z) {
            IdentityHashMap identityHashMap = d;
            synchronized (identityHashMap) {
                try {
                    Integer num = (Integer) identityHashMap.get(obj);
                    if (num == null) {
                        identityHashMap.put(obj, 1);
                    } else {
                        identityHashMap.put(obj, Integer.valueOf(num.intValue() + 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized Object a() {
        return this.a;
    }
}
