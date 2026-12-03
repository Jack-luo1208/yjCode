package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w61 extends et0 implements en1 {
    public int i;
    public List j;
    public List k;

    @Override // defpackage.et0
    public final j0 c() {
        a71 f = f();
        f.b();
        return f;
    }

    public final Object clone() {
        w61 w61Var = new w61();
        List list = Collections.EMPTY_LIST;
        w61Var.j = list;
        w61Var.k = list;
        w61Var.g(f());
        return w61Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // defpackage.et0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.et0 d(defpackage.ls r3, defpackage.pg0 r4) {
        /*
            r2 = this;
            r0 = 0
            q61 r1 = defpackage.a71.o     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            a71 r1 = new a71     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            a71 r4 = (defpackage.a71) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w61.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        g((a71) jt0Var);
        return this;
    }

    public final a71 f() {
        a71 a71Var = new a71(this);
        if ((this.i & 1) == 1) {
            this.j = Collections.unmodifiableList(this.j);
            this.i &= -2;
        }
        a71Var.i = this.j;
        if ((this.i & 2) == 2) {
            this.k = Collections.unmodifiableList(this.k);
            this.i &= -3;
        }
        a71Var.j = this.k;
        return a71Var;
    }

    public final void g(a71 a71Var) {
        if (a71Var == a71.n) {
            return;
        }
        if (!a71Var.i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = a71Var.i;
                this.i &= -2;
            } else {
                if ((this.i & 1) != 1) {
                    this.j = new ArrayList(this.j);
                    this.i |= 1;
                }
                this.j.addAll(a71Var.i);
            }
        }
        if (!a71Var.j.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = a71Var.j;
                this.i &= -3;
            } else {
                if ((this.i & 2) != 2) {
                    this.k = new ArrayList(this.k);
                    this.i |= 2;
                }
                this.k.addAll(a71Var.j);
            }
        }
        this.h = this.h.h(a71Var.h);
    }
}
