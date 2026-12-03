package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f12 extends jt0 {
    public static final f12 n;
    public static final q61 o = new q61(5);
    public final ol h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public int m;

    static {
        f12 f12Var = new f12();
        n = f12Var;
        f12Var.j = 0;
        f12Var.k = Collections.EMPTY_LIST;
    }

    public f12() {
        this.l = (byte) -1;
        this.m = -1;
        this.h = ol.h;
    }

    public f12(e12 e12Var) {
        this.l = (byte) -1;
        this.m = -1;
        this.h = e12Var.h;
    }

    public f12(ls lsVar, pg0 pg0Var) {
        this.l = (byte) -1;
        this.m = -1;
        boolean z = false;
        this.j = 0;
        this.k = Collections.EMPTY_LIST;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int n2 = lsVar.n();
                    if (n2 != 0) {
                        if (n2 == 8) {
                            this.i |= 1;
                            this.j = lsVar.k();
                        } else if (n2 == 18) {
                            if ((c & 2) != 2) {
                                this.k = new ArrayList();
                                c = 2;
                            }
                            this.k.add(lsVar.g(d12.o, pg0Var));
                        } else if (!lsVar.q(n2, j)) {
                        }
                    }
                    z = true;
                } catch (j21 e) {
                    e.h = this;
                    throw e;
                } catch (IOException e2) {
                    j21 j21Var = new j21(e2.getMessage());
                    j21Var.h = this;
                    throw j21Var;
                }
            } catch (Throwable th) {
                if ((c & 2) == 2) {
                    this.k = Collections.unmodifiableList(this.k);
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
        if ((c & 2) == 2) {
            this.k = Collections.unmodifiableList(this.k);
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

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.l;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.i & 1) != 1) {
            this.l = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.k.size(); i++) {
            if (!((d12) this.k.get(i)).b()) {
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
        int b = (this.i & 1) == 1 ? ms.b(1, this.j) : 0;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            b += ms.d(2, (j0) this.k.get(i2));
        }
        int size = this.h.size() + b;
        this.m = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        e12 e12Var = new e12(0);
        e12Var.k = Collections.EMPTY_LIST;
        return e12Var;
    }

    @Override // defpackage.j0
    public final et0 e() {
        e12 e12Var = new e12(0);
        e12Var.k = Collections.EMPTY_LIST;
        e12Var.i(this);
        return e12Var;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.m(1, this.j);
        }
        for (int i = 0; i < this.k.size(); i++) {
            msVar.o(2, (j0) this.k.get(i));
        }
        msVar.r(this.h);
    }
}
