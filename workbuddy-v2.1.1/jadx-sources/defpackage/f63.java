package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f63 implements Iterable, n81 {
    public static final qs2 i = new qs2(5);
    public static final f63 j = new f63(zc0.h);
    public final ec h;

    public f63(List list) {
        this.h = vc0.h;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z6 z6Var = (z6) it.next();
            z6Var.getClass();
            String c = ah2.a.b(z6.class).c();
            c.getClass();
            int k = i.k(c);
            int c2 = this.h.c();
            if (c2 != 0) {
                if (c2 == 1) {
                    ec ecVar = this.h;
                    try {
                        ecVar.getClass();
                        uu1 uu1Var = (uu1) ecVar;
                        int i2 = uu1Var.i;
                        if (i2 == k) {
                            this.h = new uu1(k, z6Var);
                        } else {
                            hc hcVar = new hc();
                            hcVar.h = new Object[20];
                            hcVar.i = 0;
                            hcVar.h(i2, uu1Var.h);
                            this.h = hcVar;
                        }
                    } catch (ClassCastException e) {
                        throw new IllegalStateException(c(ecVar, 1, "OneElementArrayMap"), e);
                    }
                }
                this.h.h(k, z6Var);
            } else {
                ec ecVar2 = this.h;
                if (!(ecVar2 instanceof vc0)) {
                    w82.r(c(ecVar2, 0, "EmptyArrayMap"));
                    throw null;
                }
                this.h = new uu1(k, z6Var);
            }
        }
    }

    public static String c(ec ecVar, int i2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Race condition happened, the size of ArrayMap is " + i2 + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(ecVar.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) i.h;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(ws.T(ecVar));
        int i3 = 0;
        for (Object obj : ecVar) {
            int i4 = i3 + 1;
            Object obj2 = null;
            if (i3 < 0) {
                vs.S();
                throw null;
            }
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (((Number) ((Map.Entry) next).getValue()).intValue() == i3) {
                        obj2 = next;
                        break;
                    }
                }
            }
            sb3.append("  " + ((Map.Entry) obj2) + '[' + i3 + "]: " + obj);
            sb3.append('\n');
            arrayList.add(sb3);
            i3 = i4;
        }
        sb3.append("]");
        sb3.append('\n');
        sb.append("Content: ".concat(sb3.toString()));
        sb.append('\n');
        return sb.toString();
    }

    public final boolean isEmpty() {
        return this.h.c() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.h.iterator();
    }
}
