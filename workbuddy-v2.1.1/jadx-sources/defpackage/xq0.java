package defpackage;

import android.graphics.Bitmap;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xq0 implements rh {
    public final tw2 h;
    public final c5 i;
    public final uq0 j;
    public final boolean k;
    public final String l;
    public final int m;
    public final int n;
    public lk o;
    public final int p;
    public int q;
    public boolean r;
    public final wq0 s;

    public xq0(String str, tw2 tw2Var, c5 c5Var, uq0 uq0Var, boolean z) {
        this.h = tw2Var;
        this.i = c5Var;
        this.j = uq0Var;
        this.k = z;
        this.l = str == null ? String.valueOf(hashCode()) : str;
        this.m = ((d5) tw2Var.i).c.k();
        this.n = ((d5) tw2Var.i).c.h();
        long z2 = 1000 / (((d5) tw2Var.i).f / tw2Var.z());
        int i = (int) (z2 < 1 ? 1L : z2);
        this.p = i;
        this.q = i;
        this.r = true;
        this.s = new wq0(this);
    }

    @Override // defpackage.rh
    public final void a() {
        lk g = g();
        if (g != null) {
            ConcurrentHashMap concurrentHashMap = uq0.f;
            String str = this.l;
            str.getClass();
            uq0.f.put(str, new da3(g, new Date()));
        }
        this.o = null;
        this.r = false;
    }

    @Override // defpackage.rh
    public final void b() {
        g();
        a();
    }

    @Override // defpackage.rh
    public final void c(d10 d10Var, qh qhVar, ph phVar, int i) {
        d10Var.getClass();
    }

    @Override // defpackage.rh
    public final j10 d(int i, int i2, int i3) {
        jp0 jp0Var;
        j10 j;
        yq0 yq0Var = yq0.h;
        uc f = f(i2, i3);
        lk g = g();
        int i4 = 1;
        Object obj = null;
        if (g != null) {
            int i5 = f.a;
            int i6 = f.b;
            if (g.g) {
                j10 j10Var = g.h;
                if (j10Var != null && (j = j10Var.j()) != null) {
                    jp0Var = new jp0(j, i4, yq0Var);
                } else if (i5 == 0 || i6 == 0) {
                    jp0Var = new jp0(obj, i4, yq0.j);
                } else {
                    j10 a = g.a.a(i5, i6, Bitmap.Config.ARGB_8888);
                    g.b.p(0, (Bitmap) a.u());
                    g.h = a;
                    jp0Var = new jp0(a.clone(), i4, yq0Var);
                }
            } else {
                Integer num = (Integer) g.n.get(Integer.valueOf(i));
                if (g.e && (i5 == 0 || i6 == 0)) {
                    jp0Var = g.d(i);
                } else if (num == null) {
                    jp0Var = g.d(i);
                } else {
                    g.m = num.intValue();
                    kk kkVar = (kk) g.i.get(num);
                    if (kkVar == null || kkVar.b || !kkVar.a.y()) {
                        kkVar = null;
                    }
                    if (kkVar != null) {
                        il0 il0Var = g.l;
                        int i7 = g.j;
                        int intValue = num.intValue();
                        int g2 = il0Var.g(g.f + i7);
                        if (i7 >= g2 ? !((i7 > intValue || intValue > il0Var.h) && (intValue < 0 || intValue > g2)) : !(i7 > intValue || intValue > g2)) {
                            g.f(i5, i6);
                        }
                        jp0Var = new jp0(kkVar.a.clone(), i4, yq0Var);
                    } else {
                        g.f(i5, i6);
                        jp0Var = g.d(num.intValue());
                    }
                }
            }
        } else {
            jp0Var = null;
        }
        if (jp0Var != null) {
            AtomicInteger atomicInteger = u5.a;
            wq0 wq0Var = this.s;
            wq0Var.getClass();
            ConcurrentHashMap concurrentHashMap = u5.d;
            if (!concurrentHashMap.contains(wq0Var)) {
                concurrentHashMap.put(wq0Var, Integer.valueOf((int) (wq0Var.a * 0.2f)));
            }
            int ordinal = ((yq0) jp0Var.j).ordinal();
            if (ordinal == 0) {
                u5.a.incrementAndGet();
            } else if (ordinal == 1) {
                u5.b.incrementAndGet();
            } else {
                if (ordinal != 2) {
                    ka1.a();
                    return null;
                }
                u5.c.incrementAndGet();
            }
        }
        this.r = true;
        if (jp0Var != null) {
            return (j10) jp0Var.i;
        }
        return null;
    }

    @Override // defpackage.rh
    public final void e(int i, int i2) {
        if (i <= 0 || i2 <= 0 || this.m <= 0 || this.n <= 0) {
            return;
        }
        this.r = true;
        uc f = f(i, i2);
        lk g = g();
        if (g != null) {
            int i3 = f.a;
            int i4 = f.b;
            if (g.g) {
                return;
            }
            g.f(i3, i4);
        }
    }

    public final uc f(int i, int i2) {
        int i3 = this.n;
        boolean z = this.k;
        int i4 = this.m;
        if (!z) {
            return new uc(i4, i3);
        }
        if (i < i4 || i2 < i3) {
            double d = i4 / i3;
            if (i2 > i) {
                if (i2 > i3) {
                    i2 = i3;
                }
                i4 = (int) (i2 * d);
                i3 = i2;
            } else {
                if (i > i4) {
                    i = i4;
                }
                i3 = (int) (i / d);
                i4 = i;
            }
        }
        return new uc(i4, i3);
    }

    public final lk g() {
        lk lkVar;
        if (this.o == null) {
            uq0 uq0Var = this.j;
            String str = this.l;
            c5 c5Var = this.i;
            tw2 tw2Var = this.h;
            str.getClass();
            ConcurrentHashMap concurrentHashMap = uq0.f;
            synchronized (concurrentHashMap) {
                da3 da3Var = (da3) concurrentHashMap.get(str);
                if (da3Var != null) {
                    concurrentHashMap.remove(str);
                    lkVar = da3Var.a;
                } else {
                    lkVar = new lk(uq0Var.a, c5Var, new il0(uq0Var.b), tw2Var, uq0Var.c, uq0Var.d, uq0Var.e);
                }
            }
            this.o = lkVar;
        }
        return this.o;
    }
}
