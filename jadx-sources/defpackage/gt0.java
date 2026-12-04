package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gt0 extends jt0 {
    public final sh0 h;

    public gt0() {
        this.h = new sh0();
    }

    public gt0(ft0 ft0Var) {
        ft0Var.i.f();
        ft0Var.j = false;
        this.h = ft0Var.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            r3 = this;
            sh0 r3 = r3.h
            xs2 r3 = r3.a
            r0 = 0
            r1 = r0
        L6:
            java.util.List r2 = r3.i
            int r2 = r2.size()
            if (r1 >= r2) goto L20
            java.util.List r2 = r3.i
            java.lang.Object r2 = r2.get(r1)
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r2 = defpackage.sh0.e(r2)
            if (r2 != 0) goto L1d
            goto L3a
        L1d:
            int r1 = r1 + 1
            goto L6
        L20:
            java.lang.Iterable r3 = r3.c()
            java.util.Iterator r3 = r3.iterator()
        L28:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            boolean r1 = defpackage.sh0.e(r1)
            if (r1 != 0) goto L28
        L3a:
            return r0
        L3b:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt0.i():boolean");
    }

    public final int j() {
        xs2 xs2Var = this.h.a;
        int i = 0;
        for (int i2 = 0; i2 < xs2Var.i.size(); i2++) {
            Map.Entry entry = (Map.Entry) xs2Var.i.get(i2);
            i += sh0.d((ht0) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : xs2Var.c()) {
            i += sh0.d((ht0) entry2.getKey(), entry2.getValue());
        }
        return i;
    }

    public final Object k(it0 it0Var) {
        o(it0Var);
        ht0 ht0Var = it0Var.d;
        Object obj = this.h.a.get(ht0Var);
        if (obj == null) {
            return it0Var.b;
        }
        if (!ht0Var.j) {
            return it0Var.a(obj);
        }
        if (ht0Var.i.h != mi3.p) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(it0Var.a(it.next()));
        }
        return arrayList;
    }

    public final boolean l(it0 it0Var) {
        o(it0Var);
        ht0 ht0Var = it0Var.d;
        sh0 sh0Var = this.h;
        sh0Var.getClass();
        if (!ht0Var.j) {
            return sh0Var.a.get(ht0Var) != null;
        }
        ya.i("hasField() can only be called on non-repeated fields.");
        return false;
    }

    public final void m() {
        this.h.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(defpackage.ls r9, defpackage.ms r10, defpackage.pg0 r11, int r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt0.n(ls, ms, pg0, int):boolean");
    }

    public final void o(it0 it0Var) {
        if (it0Var.a == a()) {
            return;
        }
        ya.i("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }
}
