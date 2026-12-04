package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ip {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public ip() {
        this.a = 0;
        this.b = 0L;
    }

    public ip(q5 q5Var) {
        this.a = 1;
        this.c = q5Var;
        this.b = -1L;
    }

    public ip(uk ukVar) {
        this.a = 2;
        ukVar.getClass();
        this.c = ukVar;
        this.b = 262144L;
    }

    public void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        ip ipVar = (ip) this.c;
        if (ipVar != null) {
            ipVar.a(i - 64);
        }
    }

    public int b(int i) {
        ip ipVar = (ip) this.c;
        if (ipVar == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + ipVar.b(i - 64);
    }

    public void c() {
        if (((ip) this.c) == null) {
            this.c = new ip();
        }
    }

    public boolean d(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        c();
        return ((ip) this.c).d(i - 64);
    }

    public long e() {
        q5 q5Var = (q5) this.c;
        long j = this.b;
        if (j != -1) {
            return j;
        }
        this.b = 0L;
        int b = q5Var.b();
        int i = 0;
        while (true) {
            long j2 = this.b;
            if (i >= b) {
                return j2;
            }
            this.b = j2 + q5Var.c(i);
            i++;
        }
    }

    public void f(int i, boolean z) {
        if (i >= 64) {
            c();
            ((ip) this.c).f(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            i(i);
        } else {
            a(i);
        }
        if (z2 || ((ip) this.c) != null) {
            c();
            ((ip) this.c).f(0, z2);
        }
    }

    public boolean g(int i) {
        if (i >= 64) {
            c();
            return ((ip) this.c).g(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        ip ipVar = (ip) this.c;
        if (ipVar != null) {
            if (ipVar.d(0)) {
                i(63);
            }
            ((ip) this.c).g(0);
        }
        return z;
    }

    public void h() {
        this.b = 0L;
        ip ipVar = (ip) this.c;
        if (ipVar != null) {
            ipVar.h();
        }
    }

    public void i(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            c();
            ((ip) this.c).i(i - 64);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((ip) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((ip) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }
}
