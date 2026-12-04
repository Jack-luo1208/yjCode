package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class pl2 implements Iterable {
    public ml2 h;
    public ml2 i;
    public final WeakHashMap j = new WeakHashMap();
    public int k = 0;

    public ml2 c(Object obj) {
        ml2 ml2Var = this.h;
        while (ml2Var != null && !ml2Var.h.equals(obj)) {
            ml2Var = ml2Var.j;
        }
        return ml2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((defpackage.ll2) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof defpackage.pl2
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            pl2 r6 = (defpackage.pl2) r6
            int r1 = r5.k
            int r3 = r6.k
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            r1 = r5
            ll2 r1 = (defpackage.ll2) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            r3 = r6
            ll2 r3 = (defpackage.ll2) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r3.next()
            if (r1 != 0) goto L3b
            if (r3 != 0) goto L43
        L3b:
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L53
            ll2 r6 = (defpackage.ll2) r6
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl2.equals(java.lang.Object):boolean");
    }

    public Object h(Object obj) {
        ml2 c = c(obj);
        if (c == null) {
            return null;
        }
        this.k--;
        WeakHashMap weakHashMap = this.j;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ol2) it.next()).a(c);
            }
        }
        ml2 ml2Var = c.k;
        ml2 ml2Var2 = c.j;
        if (ml2Var != null) {
            ml2Var.j = ml2Var2;
        } else {
            this.h = ml2Var2;
        }
        ml2 ml2Var3 = c.j;
        if (ml2Var3 != null) {
            ml2Var3.k = ml2Var;
        } else {
            this.i = ml2Var;
        }
        c.j = null;
        c.k = null;
        return c.i;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ll2 ll2Var = (ll2) it;
            if (!ll2Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) ll2Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ll2 ll2Var = new ll2(this.h, this.i, 0);
        this.j.put(ll2Var, Boolean.FALSE);
        return ll2Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ll2 ll2Var = (ll2) it;
            if (!ll2Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ll2Var.next()).toString());
            if (ll2Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
