package defpackage;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class de3 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        for (zd3 zd3Var : this.a.values()) {
            zd3Var.c = true;
            HashMap hashMap = zd3Var.a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        Iterator it = zd3Var.a.values().iterator();
                        while (it.hasNext()) {
                            zd3.a(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = zd3Var.b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = zd3Var.b.iterator();
                        while (it2.hasNext()) {
                            zd3.a((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
            }
            zd3Var.b();
        }
        this.a.clear();
    }
}
