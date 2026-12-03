package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n12 extends jt0 {
    public static final n12 l;
    public static final q61 m = new q61(11);
    public final ol h;
    public List i;
    public byte j;
    public int k;

    static {
        n12 n12Var = new n12();
        l = n12Var;
        n12Var.i = Collections.EMPTY_LIST;
    }

    public n12() {
        this.j = (byte) -1;
        this.k = -1;
        this.h = ol.h;
    }

    public n12(ls lsVar, pg0 pg0Var) {
        this.j = (byte) -1;
        this.k = -1;
        this.i = Collections.EMPTY_LIST;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 10) {
                            if (!z2) {
                                this.i = new ArrayList();
                                z2 = true;
                            }
                            this.i.add(lsVar.g(r12.q, pg0Var));
                        } else if (!lsVar.q(n, j)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.i = Collections.unmodifiableList(this.i);
                    }
                    try {
                        j.k();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.h = mlVar.m();
                        throw th2;
                    }
                    this.h = mlVar.m();
                    throw th;
                }
            } catch (j21 e) {
                e.h = this;
                throw e;
            } catch (IOException e2) {
                j21 j21Var = new j21(e2.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
        if (z2) {
            this.i = Collections.unmodifiableList(this.i);
        }
        try {
            j.k();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.h = mlVar.m();
            throw th3;
        }
        this.h = mlVar.m();
    }

    public n12(m12 m12Var) {
        this.j = (byte) -1;
        this.k = -1;
        this.h = m12Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.j;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.i.size(); i++) {
            if (!((r12) this.i.get(i)).b()) {
                this.j = (byte) 0;
                return false;
            }
        }
        this.j = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            i2 += ms.d(1, (j0) this.i.get(i3));
        }
        int size = this.h.size() + i2;
        this.k = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        m12 m12Var = new m12(0);
        m12Var.k = Collections.EMPTY_LIST;
        return m12Var;
    }

    @Override // defpackage.j0
    public final et0 e() {
        m12 m12Var = new m12(0);
        m12Var.k = Collections.EMPTY_LIST;
        m12Var.j(this);
        return m12Var;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        for (int i = 0; i < this.i.size(); i++) {
            msVar.o(1, (j0) this.i.get(i));
        }
        msVar.r(this.h);
    }

    public final m12 i() {
        m12 m12Var = new m12(0);
        m12Var.k = Collections.EMPTY_LIST;
        m12Var.j(this);
        return m12Var;
    }
}
