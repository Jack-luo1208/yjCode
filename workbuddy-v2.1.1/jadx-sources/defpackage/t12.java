package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t12 extends gt0 {
    public static final t12 o;
    public static final q61 p = new q61(13);
    public final ol i;
    public int j;
    public int k;
    public List l;
    public byte m;
    public int n;

    static {
        t12 t12Var = new t12();
        o = t12Var;
        t12Var.k = 0;
        t12Var.l = Collections.EMPTY_LIST;
    }

    public t12() {
        this.m = (byte) -1;
        this.n = -1;
        this.i = ol.h;
    }

    public t12(ls lsVar, pg0 pg0Var) {
        this.m = (byte) -1;
        this.n = -1;
        boolean z = false;
        this.k = 0;
        this.l = Collections.EMPTY_LIST;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.j |= 1;
                            this.k = lsVar.k();
                        } else if (n == 18) {
                            if ((c & 2) != 2) {
                                this.l = new ArrayList();
                                c = 2;
                            }
                            this.l.add(lsVar.g(f12.o, pg0Var));
                        } else if (!n(lsVar, j, pg0Var, n)) {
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
                    this.l = Collections.unmodifiableList(this.l);
                }
                try {
                    j.k();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.i = mlVar.m();
                    throw th2;
                }
                this.i = mlVar.m();
                m();
                throw th;
            }
        }
        if ((c & 2) == 2) {
            this.l = Collections.unmodifiableList(this.l);
        }
        try {
            j.k();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.i = mlVar.m();
            throw th3;
        }
        this.i = mlVar.m();
        m();
    }

    public t12(s12 s12Var) {
        super(s12Var);
        this.m = (byte) -1;
        this.n = -1;
        this.i = s12Var.h;
    }

    @Override // defpackage.en1
    public final j0 a() {
        return o;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.l.size(); i++) {
            if (!((f12) this.l.get(i)).b()) {
                this.m = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.m = (byte) 1;
            return true;
        }
        this.m = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int b = (this.j & 1) == 1 ? ms.b(1, this.k) : 0;
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            b += ms.d(2, (j0) this.l.get(i2));
        }
        int size = this.i.size() + j() + b;
        this.n = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        s12 s12Var = new s12();
        s12Var.m = Collections.EMPTY_LIST;
        return s12Var;
    }

    @Override // defpackage.j0
    public final et0 e() {
        s12 s12Var = new s12();
        s12Var.m = Collections.EMPTY_LIST;
        s12Var.h(this);
        return s12Var;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & 1) == 1) {
            msVar.m(1, this.k);
        }
        for (int i = 0; i < this.l.size(); i++) {
            msVar.o(2, (j0) this.l.get(i));
        }
        jp0Var.a1(WorkletsWebSocket.HTTP_OK, msVar);
        msVar.r(this.i);
    }
}
