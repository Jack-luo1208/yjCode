package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m12 extends et0 implements en1 {
    public final /* synthetic */ int i;
    public int j;
    public List k;

    public /* synthetic */ m12(int i) {
        this.i = i;
    }

    @Override // defpackage.et0
    public final j0 c() {
        switch (this.i) {
            case 0:
                n12 f = f();
                if (f.b()) {
                    return f;
                }
                throw new qf();
            case 1:
                k22 g = g();
                if (g.b()) {
                    return g;
                }
                throw new qf();
            case 2:
                d32 i = i();
                i.b();
                return i;
            default:
                l22 h = h();
                h.b();
                return h;
        }
    }

    public final Object clone() {
        switch (this.i) {
            case 0:
                m12 m12Var = new m12(0);
                m12Var.k = Collections.EMPTY_LIST;
                m12Var.j(f());
                return m12Var;
            case 1:
                m12 m12Var2 = new m12(1);
                m12Var2.k = Collections.EMPTY_LIST;
                m12Var2.k(g());
                return m12Var2;
            case 2:
                m12 m12Var3 = new m12(2);
                m12Var3.k = Collections.EMPTY_LIST;
                m12Var3.m(i());
                return m12Var3;
            default:
                m12 m12Var4 = new m12(3);
                m12Var4.k = ue1.i;
                m12Var4.l(h());
                return m12Var4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    @Override // defpackage.et0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.et0 d(defpackage.ls r3, defpackage.pg0 r4) {
        /*
            r2 = this;
            int r0 = r2.i
            r1 = 0
            switch(r0) {
                case 0: goto L60;
                case 1: goto L42;
                case 2: goto L24;
                default: goto L6;
            }
        L6:
            q61 r4 = defpackage.l22.m     // Catch: java.lang.Throwable -> L14 defpackage.j21 -> L16
            r4.getClass()     // Catch: java.lang.Throwable -> L14 defpackage.j21 -> L16
            l22 r4 = new l22     // Catch: java.lang.Throwable -> L14 defpackage.j21 -> L16
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L14 defpackage.j21 -> L16
            r2.l(r4)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> L14
            l22 r4 = (defpackage.l22) r4     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r1 = r4
        L1e:
            if (r1 == 0) goto L23
            r2.l(r1)
        L23:
            throw r3
        L24:
            q61 r0 = defpackage.d32.m     // Catch: java.lang.Throwable -> L32 defpackage.j21 -> L34
            r0.getClass()     // Catch: java.lang.Throwable -> L32 defpackage.j21 -> L34
            d32 r0 = new d32     // Catch: java.lang.Throwable -> L32 defpackage.j21 -> L34
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L32 defpackage.j21 -> L34
            r2.m(r0)
            return r2
        L32:
            r3 = move-exception
            goto L3c
        L34:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> L32
            d32 r4 = (defpackage.d32) r4     // Catch: java.lang.Throwable -> L32
            throw r3     // Catch: java.lang.Throwable -> L3a
        L3a:
            r3 = move-exception
            r1 = r4
        L3c:
            if (r1 == 0) goto L41
            r2.m(r1)
        L41:
            throw r3
        L42:
            q61 r0 = defpackage.k22.m     // Catch: java.lang.Throwable -> L50 defpackage.j21 -> L52
            r0.getClass()     // Catch: java.lang.Throwable -> L50 defpackage.j21 -> L52
            k22 r0 = new k22     // Catch: java.lang.Throwable -> L50 defpackage.j21 -> L52
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L50 defpackage.j21 -> L52
            r2.k(r0)
            return r2
        L50:
            r3 = move-exception
            goto L5a
        L52:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> L50
            k22 r4 = (defpackage.k22) r4     // Catch: java.lang.Throwable -> L50
            throw r3     // Catch: java.lang.Throwable -> L58
        L58:
            r3 = move-exception
            r1 = r4
        L5a:
            if (r1 == 0) goto L5f
            r2.k(r1)
        L5f:
            throw r3
        L60:
            q61 r0 = defpackage.n12.m     // Catch: java.lang.Throwable -> L6e defpackage.j21 -> L70
            r0.getClass()     // Catch: java.lang.Throwable -> L6e defpackage.j21 -> L70
            n12 r0 = new n12     // Catch: java.lang.Throwable -> L6e defpackage.j21 -> L70
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L6e defpackage.j21 -> L70
            r2.j(r0)
            return r2
        L6e:
            r3 = move-exception
            goto L78
        L70:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> L6e
            n12 r4 = (defpackage.n12) r4     // Catch: java.lang.Throwable -> L6e
            throw r3     // Catch: java.lang.Throwable -> L76
        L76:
            r3 = move-exception
            r1 = r4
        L78:
            if (r1 == 0) goto L7d
            r2.j(r1)
        L7d:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        switch (this.i) {
            case 0:
                j((n12) jt0Var);
                break;
            case 1:
                k((k22) jt0Var);
                break;
            case 2:
                m((d32) jt0Var);
                break;
            default:
                l((l22) jt0Var);
                break;
        }
        return this;
    }

    public n12 f() {
        n12 n12Var = new n12(this);
        if ((this.j & 1) == 1) {
            this.k = Collections.unmodifiableList(this.k);
            this.j &= -2;
        }
        n12Var.i = this.k;
        return n12Var;
    }

    public k22 g() {
        k22 k22Var = new k22(this);
        if ((this.j & 1) == 1) {
            this.k = Collections.unmodifiableList(this.k);
            this.j &= -2;
        }
        k22Var.i = this.k;
        return k22Var;
    }

    public l22 h() {
        l22 l22Var = new l22(this);
        if ((this.j & 1) == 1) {
            this.k = ((ve1) this.k).f();
            this.j &= -2;
        }
        l22Var.i = (ve1) this.k;
        return l22Var;
    }

    public d32 i() {
        d32 d32Var = new d32(this);
        if ((this.j & 1) == 1) {
            this.k = Collections.unmodifiableList(this.k);
            this.j &= -2;
        }
        d32Var.i = this.k;
        return d32Var;
    }

    public void j(n12 n12Var) {
        if (n12Var == n12.l) {
            return;
        }
        if (!n12Var.i.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = n12Var.i;
                this.j &= -2;
            } else {
                if ((this.j & 1) != 1) {
                    this.k = new ArrayList(this.k);
                    this.j |= 1;
                }
                this.k.addAll(n12Var.i);
            }
        }
        this.h = this.h.h(n12Var.h);
    }

    public void k(k22 k22Var) {
        if (k22Var == k22.l) {
            return;
        }
        if (!k22Var.i.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = k22Var.i;
                this.j &= -2;
            } else {
                if ((this.j & 1) != 1) {
                    this.k = new ArrayList(this.k);
                    this.j |= 1;
                }
                this.k.addAll(k22Var.i);
            }
        }
        this.h = this.h.h(k22Var.h);
    }

    public void l(l22 l22Var) {
        if (l22Var == l22.l) {
            return;
        }
        if (!l22Var.i.isEmpty()) {
            if (((ve1) this.k).isEmpty()) {
                this.k = l22Var.i;
                this.j &= -2;
            } else {
                if ((this.j & 1) != 1) {
                    this.k = new ue1((ve1) this.k);
                    this.j |= 1;
                }
                ((ve1) this.k).addAll(l22Var.i);
            }
        }
        this.h = this.h.h(l22Var.h);
    }

    public void m(d32 d32Var) {
        if (d32Var == d32.l) {
            return;
        }
        if (!d32Var.i.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = d32Var.i;
                this.j &= -2;
            } else {
                if ((this.j & 1) != 1) {
                    this.k = new ArrayList(this.k);
                    this.j |= 1;
                }
                this.k.addAll(d32Var.i);
            }
        }
        this.h = this.h.h(d32Var.h);
    }
}
