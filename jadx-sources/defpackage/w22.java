package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w22 extends jt0 {
    public static final w22 n;
    public static final q61 o = new q61(26);
    public final ol h;
    public int i;
    public List j;
    public int k;
    public byte l;
    public int m;

    static {
        w22 w22Var = new w22();
        n = w22Var;
        w22Var.j = Collections.EMPTY_LIST;
        w22Var.k = -1;
    }

    public w22() {
        this.l = (byte) -1;
        this.m = -1;
        this.h = ol.h;
    }

    public w22(e12 e12Var) {
        this.l = (byte) -1;
        this.m = -1;
        this.h = e12Var.h;
    }

    public w22(ls lsVar, pg0 pg0Var) {
        this.l = (byte) -1;
        this.m = -1;
        this.j = Collections.EMPTY_LIST;
        this.k = -1;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int n2 = lsVar.n();
                        if (n2 != 0) {
                            if (n2 == 10) {
                                if (!z2) {
                                    this.j = new ArrayList();
                                    z2 = true;
                                }
                                this.j.add(lsVar.g(q22.B, pg0Var));
                            } else if (n2 == 16) {
                                this.i |= 1;
                                this.k = lsVar.k();
                            } else if (!lsVar.q(n2, j)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        j21 j21Var = new j21(e.getMessage());
                        j21Var.h = this;
                        throw j21Var;
                    }
                } catch (j21 e2) {
                    e2.h = this;
                    throw e2;
                }
            } catch (Throwable th) {
                if (z2) {
                    this.j = Collections.unmodifiableList(this.j);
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
        }
        if (z2) {
            this.j = Collections.unmodifiableList(this.j);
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

    public static e12 i(w22 w22Var) {
        e12 h = e12.h();
        h.j(w22Var);
        return h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.l;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.j.size(); i++) {
            if (!((q22) this.j.get(i)).b()) {
                this.l = (byte) 0;
                return false;
            }
        }
        this.l = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.m;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            i2 += ms.d(1, (j0) this.j.get(i3));
        }
        if ((this.i & 1) == 1) {
            i2 += ms.b(2, this.k);
        }
        int size = this.h.size() + i2;
        this.m = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return e12.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        return i(this);
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        for (int i = 0; i < this.j.size(); i++) {
            msVar.o(1, (j0) this.j.get(i));
        }
        if ((this.i & 1) == 1) {
            msVar.m(2, this.k);
        }
        msVar.r(this.h);
    }
}
