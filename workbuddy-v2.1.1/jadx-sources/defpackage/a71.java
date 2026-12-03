package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a71 extends jt0 {
    public static final a71 n;
    public static final q61 o = new q61(3);
    public final ol h;
    public List i;
    public List j;
    public int k;
    public byte l;
    public int m;

    static {
        a71 a71Var = new a71();
        n = a71Var;
        List list = Collections.EMPTY_LIST;
        a71Var.i = list;
        a71Var.j = list;
    }

    public a71() {
        this.k = -1;
        this.l = (byte) -1;
        this.m = -1;
        this.h = ol.h;
    }

    public a71(ls lsVar, pg0 pg0Var) {
        this.k = -1;
        this.l = (byte) -1;
        this.m = -1;
        List list = Collections.EMPTY_LIST;
        this.i = list;
        this.j = list;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int n2 = lsVar.n();
                    if (n2 != 0) {
                        if (n2 == 10) {
                            if ((i & 1) != 1) {
                                this.i = new ArrayList();
                                i |= 1;
                            }
                            this.i.add(lsVar.g(z61.u, pg0Var));
                        } else if (n2 == 40) {
                            if ((i & 2) != 2) {
                                this.j = new ArrayList();
                                i |= 2;
                            }
                            this.j.add(Integer.valueOf(lsVar.k()));
                        } else if (n2 == 42) {
                            int d = lsVar.d(lsVar.k());
                            if ((i & 2) != 2 && lsVar.b() > 0) {
                                this.j = new ArrayList();
                                i |= 2;
                            }
                            while (lsVar.b() > 0) {
                                this.j.add(Integer.valueOf(lsVar.k()));
                            }
                            lsVar.c(d);
                        } else if (!lsVar.q(n2, j)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 1) == 1) {
                        this.i = Collections.unmodifiableList(this.i);
                    }
                    if ((i & 2) == 2) {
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
            } catch (j21 e) {
                e.h = this;
                throw e;
            } catch (IOException e2) {
                j21 j21Var = new j21(e2.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
        if ((i & 1) == 1) {
            this.i = Collections.unmodifiableList(this.i);
        }
        if ((i & 2) == 2) {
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

    public a71(w61 w61Var) {
        this.k = -1;
        this.l = (byte) -1;
        this.m = -1;
        this.h = w61Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        if (this.l == 1) {
            return true;
        }
        this.l = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        int i = this.m;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.i.size(); i4++) {
            i3 += ms.d(1, (j0) this.i.get(i4));
        }
        int i5 = 0;
        while (true) {
            int size = this.j.size();
            list = this.j;
            if (i2 >= size) {
                break;
            }
            i5 += ms.c(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int i6 = i3 + i5;
        if (!list.isEmpty()) {
            i6 = i6 + 1 + ms.c(i5);
        }
        this.k = i5;
        int size2 = this.h.size() + i6;
        this.m = size2;
        return size2;
    }

    @Override // defpackage.j0
    public final et0 d() {
        w61 w61Var = new w61();
        List list = Collections.EMPTY_LIST;
        w61Var.j = list;
        w61Var.k = list;
        return w61Var;
    }

    @Override // defpackage.j0
    public final et0 e() {
        w61 w61Var = new w61();
        List list = Collections.EMPTY_LIST;
        w61Var.j = list;
        w61Var.k = list;
        w61Var.g(this);
        return w61Var;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        for (int i = 0; i < this.i.size(); i++) {
            msVar.o(1, (j0) this.i.get(i));
        }
        if (this.j.size() > 0) {
            msVar.v(42);
            msVar.v(this.k);
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            msVar.n(((Integer) this.j.get(i2)).intValue());
        }
        msVar.r(this.h);
    }
}
