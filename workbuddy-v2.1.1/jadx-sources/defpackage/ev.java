package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ev {
    public int b;
    public boolean c;
    public final tv d;
    public final int e;
    public ev f;
    public tt2 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public ev(tv tvVar, int i) {
        this.d = tvVar;
        this.e = i;
    }

    public final void a(ev evVar, int i) {
        b(evVar, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(ev evVar, int i, int i2, boolean z) {
        if (evVar == null) {
            j();
            return true;
        }
        if (!z && !i(evVar)) {
            return false;
        }
        this.f = evVar;
        if (evVar.a == null) {
            evVar.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, jg3 jg3Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                m83.q(((ev) it.next()).d, i, arrayList, jg3Var);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        ev evVar;
        if (this.d.f0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (evVar = this.f) == null || evVar.d.f0 != 8) ? this.g : i;
    }

    public final ev f() {
        int i = this.e;
        int x = st2.x(i);
        tv tvVar = this.d;
        switch (x) {
            case 0:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
                return null;
            case 1:
                return tvVar.J;
            case 2:
                return tvVar.K;
            case 3:
                return tvVar.H;
            case 4:
                return tvVar.I;
            default:
                throw new AssertionError(st2.w(i));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ev) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0063 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(defpackage.ev r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L5
            goto L65
        L5:
            tv r1 = r10.d
            int r10 = r10.e
            r2 = 6
            int r3 = r9.e
            r4 = 1
            if (r10 != r3) goto L1c
            if (r3 != r2) goto L63
            boolean r10 = r1.D
            if (r10 == 0) goto L65
            tv r9 = r9.d
            boolean r9 = r9.D
            if (r9 != 0) goto L63
            goto L65
        L1c:
            int r9 = defpackage.st2.x(r3)
            r5 = 8
            r6 = 9
            r7 = 4
            r8 = 2
            switch(r9) {
                case 0: goto L65;
                case 1: goto L53;
                case 2: goto L3f;
                case 3: goto L53;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L33;
                case 7: goto L65;
                case 8: goto L65;
                default: goto L29;
            }
        L29:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r10 = defpackage.st2.w(r3)
            r9.<init>(r10)
            throw r9
        L33:
            if (r10 == r2) goto L65
            if (r10 == r5) goto L65
            if (r10 == r6) goto L65
            goto L63
        L3a:
            if (r10 == r8) goto L65
            if (r10 != r7) goto L63
            goto L65
        L3f:
            r9 = 3
            if (r10 == r9) goto L48
            r9 = 5
            if (r10 != r9) goto L46
            goto L48
        L46:
            r9 = r0
            goto L49
        L48:
            r9 = r4
        L49:
            boolean r1 = r1 instanceof defpackage.ju0
            if (r1 == 0) goto L52
            if (r9 != 0) goto L63
            if (r10 != r6) goto L65
            goto L63
        L52:
            return r9
        L53:
            if (r10 == r8) goto L5a
            if (r10 != r7) goto L58
            goto L5a
        L58:
            r9 = r0
            goto L5b
        L5a:
            r9 = r4
        L5b:
            boolean r1 = r1 instanceof defpackage.ju0
            if (r1 == 0) goto L64
            if (r9 != 0) goto L63
            if (r10 != r5) goto L65
        L63:
            return r4
        L64:
            return r9
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev.i(ev):boolean");
    }

    public final void j() {
        HashSet hashSet;
        ev evVar = this.f;
        if (evVar != null && (hashSet = evVar.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        tt2 tt2Var = this.i;
        if (tt2Var == null) {
            this.i = new tt2(1);
        } else {
            tt2Var.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.g0 + ":" + st2.w(this.e);
    }
}
