package defpackage;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z61 extends jt0 {
    public static final z61 t;
    public static final q61 u = new q61(4);
    public final ol h;
    public int i;
    public int j;
    public int k;
    public Object l;
    public y61 m;
    public List n;
    public int o;
    public List p;
    public int q;
    public byte r;
    public int s;

    static {
        z61 z61Var = new z61();
        t = z61Var;
        z61Var.j = 1;
        z61Var.k = 0;
        z61Var.l = "";
        z61Var.m = y61.NONE;
        List list = Collections.EMPTY_LIST;
        z61Var.n = list;
        z61Var.p = list;
    }

    public z61() {
        this.o = -1;
        this.q = -1;
        this.r = (byte) -1;
        this.s = -1;
        this.h = ol.h;
    }

    public z61(ls lsVar) {
        this.o = -1;
        this.q = -1;
        this.r = (byte) -1;
        this.s = -1;
        this.j = 1;
        boolean z = false;
        this.k = 0;
        this.l = "";
        y61 y61Var = y61.NONE;
        this.m = y61Var;
        List list = Collections.EMPTY_LIST;
        this.n = list;
        this.p = list;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.i |= 1;
                            this.j = lsVar.k();
                        } else if (n == 16) {
                            this.i |= 2;
                            this.k = lsVar.k();
                        } else if (n == 24) {
                            int k = lsVar.k();
                            y61 y61Var2 = k != 0 ? k != 1 ? k != 2 ? null : y61.DESC_TO_CLASS_ID : y61.INTERNAL_TO_CLASS_ID : y61Var;
                            if (y61Var2 == null) {
                                j.v(n);
                                j.v(k);
                            } else {
                                this.i |= 8;
                                this.m = y61Var2;
                            }
                        } else if (n == 32) {
                            if ((i & 16) != 16) {
                                this.n = new ArrayList();
                                i |= 16;
                            }
                            this.n.add(Integer.valueOf(lsVar.k()));
                        } else if (n == 34) {
                            int d = lsVar.d(lsVar.k());
                            if ((i & 16) != 16 && lsVar.b() > 0) {
                                this.n = new ArrayList();
                                i |= 16;
                            }
                            while (lsVar.b() > 0) {
                                this.n.add(Integer.valueOf(lsVar.k()));
                            }
                            lsVar.c(d);
                        } else if (n == 40) {
                            if ((i & 32) != 32) {
                                this.p = new ArrayList();
                                i |= 32;
                            }
                            this.p.add(Integer.valueOf(lsVar.k()));
                        } else if (n == 42) {
                            int d2 = lsVar.d(lsVar.k());
                            if ((i & 32) != 32 && lsVar.b() > 0) {
                                this.p = new ArrayList();
                                i |= 32;
                            }
                            while (lsVar.b() > 0) {
                                this.p.add(Integer.valueOf(lsVar.k()));
                            }
                            lsVar.c(d2);
                        } else if (n == 50) {
                            ug1 e = lsVar.e();
                            this.i |= 4;
                            this.l = e;
                        } else if (!lsVar.q(n, j)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.n = Collections.unmodifiableList(this.n);
                    }
                    if ((i & 32) == 32) {
                        this.p = Collections.unmodifiableList(this.p);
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
            } catch (j21 e2) {
                e2.h = this;
                throw e2;
            } catch (IOException e3) {
                j21 j21Var = new j21(e3.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
        if ((i & 16) == 16) {
            this.n = Collections.unmodifiableList(this.n);
        }
        if ((i & 32) == 32) {
            this.p = Collections.unmodifiableList(this.p);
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

    public z61(x61 x61Var) {
        this.o = -1;
        this.q = -1;
        this.r = (byte) -1;
        this.s = -1;
        this.h = x61Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        if (this.r == 1) {
            return true;
        }
        this.r = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        List list2;
        ol olVar;
        int i = this.s;
        if (i != -1) {
            return i;
        }
        int b = (this.i & 1) == 1 ? ms.b(1, this.j) : 0;
        if ((this.i & 2) == 2) {
            b += ms.b(2, this.k);
        }
        if ((this.i & 8) == 8) {
            b += ms.a(3, this.m.h);
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.n.size();
            list = this.n;
            if (i2 >= size) {
                break;
            }
            i3 += ms.c(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int i4 = b + i3;
        if (!list.isEmpty()) {
            i4 = i4 + 1 + ms.c(i3);
        }
        this.o = i3;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int size2 = this.p.size();
            list2 = this.p;
            if (i5 >= size2) {
                break;
            }
            i6 += ms.c(((Integer) list2.get(i5)).intValue());
            i5++;
        }
        int i7 = i4 + i6;
        if (!list2.isEmpty()) {
            i7 = i7 + 1 + ms.c(i6);
        }
        this.q = i6;
        if ((this.i & 4) == 4) {
            Object obj = this.l;
            if (obj instanceof String) {
                try {
                    olVar = new ug1(((String) obj).getBytes("UTF-8"));
                    this.l = olVar;
                } catch (UnsupportedEncodingException e) {
                    w82.l("UTF-8 not supported?", e);
                    return 0;
                }
            } else {
                olVar = (ol) obj;
            }
            i7 += olVar.size() + ms.f(olVar.size()) + ms.h(6);
        }
        int size3 = this.h.size() + i7;
        this.s = size3;
        return size3;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return x61.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        x61 g = x61.g();
        g.h(this);
        return g;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        ol olVar;
        c();
        if ((this.i & 1) == 1) {
            msVar.m(1, this.j);
        }
        if ((this.i & 2) == 2) {
            msVar.m(2, this.k);
        }
        if ((this.i & 8) == 8) {
            msVar.l(3, this.m.h);
        }
        if (this.n.size() > 0) {
            msVar.v(34);
            msVar.v(this.o);
        }
        for (int i = 0; i < this.n.size(); i++) {
            msVar.n(((Integer) this.n.get(i)).intValue());
        }
        if (this.p.size() > 0) {
            msVar.v(42);
            msVar.v(this.q);
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            msVar.n(((Integer) this.p.get(i2)).intValue());
        }
        if ((this.i & 4) == 4) {
            Object obj = this.l;
            if (obj instanceof String) {
                try {
                    olVar = new ug1(((String) obj).getBytes("UTF-8"));
                    this.l = olVar;
                } catch (UnsupportedEncodingException e) {
                    w82.l("UTF-8 not supported?", e);
                    return;
                }
            } else {
                olVar = (ol) obj;
            }
            msVar.x(6, 2);
            msVar.v(olVar.size());
            msVar.r(olVar);
        }
        msVar.r(this.h);
    }
}
