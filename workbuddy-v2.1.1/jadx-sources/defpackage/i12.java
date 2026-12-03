package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i12 extends gt0 {
    public static final i12 S;
    public static final q61 T = new q61(8);
    public List A;
    public List B;
    public int C;
    public int D;
    public q22 E;
    public int F;
    public List G;
    public int H;
    public List I;
    public List J;
    public int K;
    public List L;
    public w22 M;
    public List N;
    public d32 O;
    public List P;
    public byte Q;
    public int R;
    public final ol i;
    public int j;
    public int k;
    public int l;
    public int m;
    public List n;
    public List o;
    public List p;
    public int q;
    public List r;
    public int s;
    public List t;
    public List u;
    public int v;
    public List w;
    public List x;
    public List y;
    public List z;

    static {
        i12 i12Var = new i12();
        S = i12Var;
        i12Var.p();
    }

    public i12() {
        this.q = -1;
        this.s = -1;
        this.v = -1;
        this.C = -1;
        this.H = -1;
        this.K = -1;
        this.Q = (byte) -1;
        this.R = -1;
        this.i = ol.h;
    }

    public i12(g12 g12Var) {
        super(g12Var);
        this.q = -1;
        this.s = -1;
        this.v = -1;
        this.C = -1;
        this.H = -1;
        this.K = -1;
        this.Q = (byte) -1;
        this.R = -1;
        this.i = g12Var.h;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public i12(ls lsVar, pg0 pg0Var) {
        char c;
        char c2;
        this.q = -1;
        this.s = -1;
        this.v = -1;
        this.C = -1;
        this.H = -1;
        this.K = -1;
        this.Q = (byte) -1;
        this.R = -1;
        p();
        ml p = ol.p();
        boolean z = true;
        ms j = ms.j(p, 1);
        boolean z2 = false;
        char c3 = 0;
        while (true) {
            boolean z3 = z;
            if (z2) {
                if (((c3 == true ? 1 : 0) & 32) == 32) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                if (((c3 == true ? 1 : 0) & 8) == 8) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if (((c3 == true ? 1 : 0) & 16) == 16) {
                    this.o = Collections.unmodifiableList(this.o);
                }
                if (((c3 == true ? 1 : 0) & 64) == 64) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                if (((c3 == true ? 1 : 0) & 512) == 512) {
                    this.w = Collections.unmodifiableList(this.w);
                }
                if (((c3 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                    this.x = Collections.unmodifiableList(this.x);
                }
                if (((c3 == true ? 1 : 0) & 2048) == 2048) {
                    this.y = Collections.unmodifiableList(this.y);
                }
                if (((c3 == true ? 1 : 0) & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
                    this.z = Collections.unmodifiableList(this.z);
                }
                if (((c3 == true ? 1 : 0) & 8192) == 8192) {
                    this.A = Collections.unmodifiableList(this.A);
                }
                if (((c3 == true ? 1 : 0) & 16384) == 16384) {
                    this.B = Collections.unmodifiableList(this.B);
                }
                if (((c3 == true ? 1 : 0) & 128) == 128) {
                    this.t = Collections.unmodifiableList(this.t);
                }
                if (((c3 == true ? 1 : 0) & 256) == 256) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                if (((c3 == true ? 1 : 0) & 262144) == 262144) {
                    this.G = Collections.unmodifiableList(this.G);
                }
                if (((c3 == true ? 1 : 0) & 524288) == 524288) {
                    this.I = Collections.unmodifiableList(this.I);
                }
                if (((c3 == true ? 1 : 0) & 1048576) == 1048576) {
                    this.J = Collections.unmodifiableList(this.J);
                }
                if (((c3 == true ? 1 : 0) & 2097152) == 2097152) {
                    this.L = Collections.unmodifiableList(this.L);
                }
                if (((c3 == true ? 1 : 0) & 8388608) == 8388608) {
                    this.N = Collections.unmodifiableList(this.N);
                }
                if (((c3 == true ? 1 : 0) & 33554432) == 33554432) {
                    this.P = Collections.unmodifiableList(this.P);
                }
                try {
                    j.i();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.i = p.m();
                    throw th;
                }
                this.i = p.m();
                m();
                return;
            }
            try {
                int n = lsVar.n();
                e12 e12Var = null;
                switch (n) {
                    case 0:
                        z2 = z3;
                        z = z3;
                        c3 = c3;
                    case 8:
                        this.j |= 1;
                        this.k = lsVar.f();
                        z = z3;
                        c3 = c3;
                    case 16:
                        int i = (c3 == true ? 1 : 0) & 32;
                        c3 = c3;
                        if (i != 32) {
                            this.p = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | ' ';
                        }
                        this.p.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 18:
                        int d = lsVar.d(lsVar.k());
                        int i2 = (c3 == true ? 1 : 0) & 32;
                        c3 = c3;
                        if (i2 != 32) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.p = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | ' ';
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.p.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d);
                        z = z3;
                        c3 = c3;
                    case 24:
                        this.j |= 2;
                        this.l = lsVar.f();
                        z = z3;
                        c3 = c3;
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        this.j |= 4;
                        this.m = lsVar.f();
                        z = z3;
                        c3 = c3;
                    case 42:
                        int i3 = (c3 == true ? 1 : 0) & 8;
                        c3 = c3;
                        if (i3 != 8) {
                            this.n = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | '\b';
                        }
                        this.n.add(lsVar.g(v22.u, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 50:
                        int i4 = (c3 == true ? 1 : 0) & 16;
                        c3 = c3;
                        if (i4 != 16) {
                            this.o = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 16;
                        }
                        this.o.add(lsVar.g(q22.B, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 56:
                        int i5 = (c3 == true ? 1 : 0) & 64;
                        c3 = c3;
                        if (i5 != 64) {
                            this.r = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | '@';
                        }
                        this.r.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 58:
                        int d2 = lsVar.d(lsVar.k());
                        int i6 = (c3 == true ? 1 : 0) & 64;
                        c3 = c3;
                        if (i6 != 64) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.r = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | '@';
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.r.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d2);
                        z = z3;
                        c3 = c3;
                    case 66:
                        int i7 = (c3 == true ? 1 : 0) & 512;
                        c3 = c3;
                        if (i7 != 512) {
                            this.w = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 512;
                        }
                        this.w.add(lsVar.g(l12.s, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 74:
                        int i8 = (c3 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                        c3 = c3;
                        if (i8 != 1024) {
                            this.x = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 1024;
                        }
                        this.x.add(lsVar.g(y12.G, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 82:
                        int i9 = (c3 == true ? 1 : 0) & 2048;
                        c3 = c3;
                        if (i9 != 2048) {
                            this.y = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 2048;
                        }
                        this.y.add(lsVar.g(g22.K, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 90:
                        int i10 = (c3 == true ? 1 : 0) & StringScratchKt.MAX_RETAINED_STRING_UNITS;
                        c3 = c3;
                        if (i10 != 4096) {
                            this.z = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 4096;
                        }
                        this.z.add(lsVar.g(s22.x, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 106:
                        int i11 = (c3 == true ? 1 : 0) & 8192;
                        c3 = c3;
                        if (i11 != 8192) {
                            this.A = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 8192;
                        }
                        this.A.add(lsVar.g(t12.p, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 128:
                        int i12 = (c3 == true ? 1 : 0) & 16384;
                        c3 = c3;
                        if (i12 != 16384) {
                            this.B = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 16384;
                        }
                        this.B.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 130:
                        int d3 = lsVar.d(lsVar.k());
                        int i13 = (c3 == true ? 1 : 0) & 16384;
                        c3 = c3;
                        if (i13 != 16384) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.B = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 16384;
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.B.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d3);
                        z = z3;
                        c3 = c3;
                    case 136:
                        this.j |= 8;
                        this.D = lsVar.f();
                        z = z3;
                        c3 = c3;
                    case 146:
                        p22 e = (this.j & 16) == 16 ? this.E.e() : null;
                        q22 q22Var = (q22) lsVar.g(q22.B, pg0Var);
                        this.E = q22Var;
                        if (e != null) {
                            e.i(q22Var);
                            this.E = e.g();
                        }
                        this.j |= 16;
                        z = z3;
                        c3 = c3;
                    case 152:
                        this.j |= 32;
                        this.F = lsVar.f();
                        z = z3;
                        c3 = c3;
                    case 162:
                        int i14 = (c3 == true ? 1 : 0) & 128;
                        c3 = c3;
                        if (i14 != 128) {
                            this.t = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 128;
                        }
                        this.t.add(lsVar.g(q22.B, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 168:
                        int i15 = (c3 == true ? 1 : 0) & 256;
                        c3 = c3;
                        if (i15 != 256) {
                            this.u = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 256;
                        }
                        this.u.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 170:
                        int d4 = lsVar.d(lsVar.k());
                        int i16 = (c3 == true ? 1 : 0) & 256;
                        c3 = c3;
                        if (i16 != 256) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.u = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 256;
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.u.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d4);
                        z = z3;
                        c3 = c3;
                    case 176:
                        int i17 = (c3 == true ? 1 : 0) & 262144;
                        c3 = c3;
                        if (i17 != 262144) {
                            this.G = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 0;
                        }
                        this.G.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 178:
                        int d5 = lsVar.d(lsVar.k());
                        int i18 = (c3 == true ? 1 : 0) & 262144;
                        c3 = c3;
                        if (i18 != 262144) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.G = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 0;
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.G.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d5);
                        z = z3;
                        c3 = c3;
                    case 186:
                        int i19 = (c3 == true ? 1 : 0) & 524288;
                        c3 = c3;
                        if (i19 != 524288) {
                            this.I = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 0;
                        }
                        this.I.add(lsVar.g(q22.B, pg0Var));
                        z = z3;
                        c3 = c3;
                    case JfifUtil.MARKER_SOFn /* 192 */:
                        int i20 = (c3 == true ? 1 : 0) & 1048576;
                        c3 = c3;
                        if (i20 != 1048576) {
                            this.J = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 0;
                        }
                        this.J.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 194:
                        int d6 = lsVar.d(lsVar.k());
                        int i21 = (c3 == true ? 1 : 0) & 1048576;
                        c3 = c3;
                        if (i21 != 1048576) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.J = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 0;
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.J.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d6);
                        z = z3;
                        c3 = c3;
                    case 202:
                        int i22 = (c3 == true ? 1 : 0) & 2097152;
                        c3 = c3;
                        if (i22 != 2097152) {
                            this.L = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 0;
                        }
                        this.L.add(lsVar.g(f12.o, pg0Var));
                        z = z3;
                        c3 = c3;
                    case 242:
                        if ((this.j & 64) == 64) {
                            w22 w22Var = this.M;
                            w22Var.getClass();
                            e12Var = w22.i(w22Var);
                        }
                        e12 e12Var2 = e12Var;
                        w22 w22Var2 = (w22) lsVar.g(w22.o, pg0Var);
                        this.M = w22Var2;
                        if (e12Var2 != null) {
                            e12Var2.j(w22Var2);
                            this.M = e12Var2.g();
                        }
                        this.j |= 64;
                        z = z3;
                        c3 = c3;
                    case 248:
                        int i23 = (c3 == true ? 1 : 0) & 8388608;
                        c3 = c3;
                        if (i23 != 8388608) {
                            this.N = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 0;
                        }
                        this.N.add(Integer.valueOf(lsVar.f()));
                        z = z3;
                        c3 = c3;
                    case 250:
                        int d7 = lsVar.d(lsVar.k());
                        int i24 = (c3 == true ? 1 : 0) & 8388608;
                        c3 = c3;
                        if (i24 != 8388608) {
                            c3 = c3;
                            if (lsVar.b() > 0) {
                                this.N = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 0;
                            }
                        }
                        while (lsVar.b() > 0) {
                            this.N.add(Integer.valueOf(lsVar.f()));
                        }
                        lsVar.c(d7);
                        z = z3;
                        c3 = c3;
                    case 258:
                        m12 i25 = (this.j & 128) == 128 ? this.O.i() : null;
                        d32 d32Var = (d32) lsVar.g(d32.m, pg0Var);
                        this.O = d32Var;
                        if (i25 != null) {
                            i25.m(d32Var);
                            this.O = i25.i();
                        }
                        this.j |= 128;
                        z = z3;
                        c3 = c3;
                    case 266:
                        int i26 = (c3 == true ? 1 : 0) & 33554432;
                        c3 = c3;
                        if (i26 != 33554432) {
                            this.P = new ArrayList();
                            c3 = (c3 == true ? 1 : 0) | 0;
                        }
                        c = 0;
                        try {
                            try {
                                this.P.add(lsVar.g(j12.o, pg0Var));
                                z = z3;
                                c3 = c3;
                            } catch (Throwable th2) {
                                th = th2;
                                c2 = c3;
                                if ((c2 & ' ') == 32) {
                                    this.p = Collections.unmodifiableList(this.p);
                                }
                                if ((c2 & '\b') == 8) {
                                    this.n = Collections.unmodifiableList(this.n);
                                }
                                if ((c2 & 16) == 16) {
                                    this.o = Collections.unmodifiableList(this.o);
                                }
                                if ((c2 & '@') == 64) {
                                    this.r = Collections.unmodifiableList(this.r);
                                }
                                if ((c2 & 512) == 512) {
                                    this.w = Collections.unmodifiableList(this.w);
                                }
                                if ((c2 & 1024) == 1024) {
                                    this.x = Collections.unmodifiableList(this.x);
                                }
                                if ((c2 & 2048) == 2048) {
                                    this.y = Collections.unmodifiableList(this.y);
                                }
                                if ((c2 & 4096) == 4096) {
                                    this.z = Collections.unmodifiableList(this.z);
                                }
                                if ((c2 & 8192) == 8192) {
                                    this.A = Collections.unmodifiableList(this.A);
                                }
                                if ((c2 & 16384) == 16384) {
                                    this.B = Collections.unmodifiableList(this.B);
                                }
                                if ((c2 & 128) == 128) {
                                    this.t = Collections.unmodifiableList(this.t);
                                }
                                if ((c2 & 256) == 256) {
                                    this.u = Collections.unmodifiableList(this.u);
                                }
                                if ((c2 & 0) == 262144) {
                                    this.G = Collections.unmodifiableList(this.G);
                                }
                                if ((c2 & 0) == 524288) {
                                    this.I = Collections.unmodifiableList(this.I);
                                }
                                if ((c2 & 0) == 1048576) {
                                    this.J = Collections.unmodifiableList(this.J);
                                }
                                if ((c2 & 0) == 2097152) {
                                    this.L = Collections.unmodifiableList(this.L);
                                }
                                if ((c2 & 0) == 8388608) {
                                    this.N = Collections.unmodifiableList(this.N);
                                }
                                if ((c2 & c) == c) {
                                    this.P = Collections.unmodifiableList(this.P);
                                }
                                try {
                                    j.i();
                                } catch (IOException unused2) {
                                } catch (Throwable th3) {
                                    this.i = p.m();
                                    throw th3;
                                }
                                this.i = p.m();
                                m();
                                throw th;
                            }
                        } catch (j21 e2) {
                            e = e2;
                            e.a(this);
                            throw e;
                        } catch (IOException e3) {
                            e = e3;
                            j21 j21Var = new j21(e.getMessage());
                            j21Var.a(this);
                            throw j21Var;
                        }
                    default:
                        if (n(lsVar, j, pg0Var, n)) {
                            z = z3;
                            c3 = c3;
                        }
                        z2 = z3;
                        z = z3;
                        c3 = c3;
                }
            } catch (j21 e4) {
                e = e4;
            } catch (IOException e5) {
                e = e5;
            } catch (Throwable th4) {
                th = th4;
                c = 0;
                c2 = c3;
            }
        }
    }

    @Override // defpackage.en1
    public final j0 a() {
        return S;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.Q;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.j & 2) != 2) {
            this.Q = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!((v22) this.n.get(i)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            if (!((q22) this.o.get(i2)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.t.size(); i3++) {
            if (!((q22) this.t.get(i3)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.w.size(); i4++) {
            if (!((l12) this.w.get(i4)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.x.size(); i5++) {
            if (!((y12) this.x.get(i5)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.y.size(); i6++) {
            if (!((g22) this.y.get(i6)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.z.size(); i7++) {
            if (!((s22) this.z.get(i7)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.A.size(); i8++) {
            if (!((t12) this.A.get(i8)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        if ((this.j & 16) == 16 && !this.E.b()) {
            this.Q = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.I.size(); i9++) {
            if (!((q22) this.I.get(i9)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.L.size(); i10++) {
            if (!((f12) this.L.get(i10)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        if ((this.j & 64) == 64 && !this.M.b()) {
            this.Q = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.P.size(); i11++) {
            if (!((j12) this.P.get(i11)).b()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.Q = (byte) 1;
            return true;
        }
        this.Q = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        List list7;
        int i = this.R;
        if (i != -1) {
            return i;
        }
        int b = (this.j & 1) == 1 ? ms.b(1, this.k) : 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.p.size();
            list = this.p;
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
        this.q = i3;
        if ((this.j & 2) == 2) {
            i4 += ms.b(3, this.l);
        }
        if ((this.j & 4) == 4) {
            i4 += ms.b(4, this.m);
        }
        for (int i5 = 0; i5 < this.n.size(); i5++) {
            i4 += ms.d(5, (j0) this.n.get(i5));
        }
        for (int i6 = 0; i6 < this.o.size(); i6++) {
            i4 += ms.d(6, (j0) this.o.get(i6));
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int size2 = this.r.size();
            list2 = this.r;
            if (i7 >= size2) {
                break;
            }
            i8 += ms.c(((Integer) list2.get(i7)).intValue());
            i7++;
        }
        int i9 = i4 + i8;
        if (!list2.isEmpty()) {
            i9 = i9 + 1 + ms.c(i8);
        }
        this.s = i8;
        for (int i10 = 0; i10 < this.w.size(); i10++) {
            i9 += ms.d(8, (j0) this.w.get(i10));
        }
        for (int i11 = 0; i11 < this.x.size(); i11++) {
            i9 += ms.d(9, (j0) this.x.get(i11));
        }
        for (int i12 = 0; i12 < this.y.size(); i12++) {
            i9 += ms.d(10, (j0) this.y.get(i12));
        }
        for (int i13 = 0; i13 < this.z.size(); i13++) {
            i9 += ms.d(11, (j0) this.z.get(i13));
        }
        for (int i14 = 0; i14 < this.A.size(); i14++) {
            i9 += ms.d(13, (j0) this.A.get(i14));
        }
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int size3 = this.B.size();
            list3 = this.B;
            if (i15 >= size3) {
                break;
            }
            i16 += ms.c(((Integer) list3.get(i15)).intValue());
            i15++;
        }
        int i17 = i9 + i16;
        if (!list3.isEmpty()) {
            i17 = i17 + 2 + ms.c(i16);
        }
        this.C = i16;
        if ((this.j & 8) == 8) {
            i17 += ms.b(17, this.D);
        }
        if ((this.j & 16) == 16) {
            i17 += ms.d(18, this.E);
        }
        if ((this.j & 32) == 32) {
            i17 += ms.b(19, this.F);
        }
        for (int i18 = 0; i18 < this.t.size(); i18++) {
            i17 += ms.d(20, (j0) this.t.get(i18));
        }
        int i19 = 0;
        int i20 = 0;
        while (true) {
            int size4 = this.u.size();
            list4 = this.u;
            if (i19 >= size4) {
                break;
            }
            i20 += ms.c(((Integer) list4.get(i19)).intValue());
            i19++;
        }
        int i21 = i17 + i20;
        if (!list4.isEmpty()) {
            i21 = i21 + 2 + ms.c(i20);
        }
        this.v = i20;
        int i22 = 0;
        int i23 = 0;
        while (true) {
            int size5 = this.G.size();
            list5 = this.G;
            if (i22 >= size5) {
                break;
            }
            i23 += ms.c(((Integer) list5.get(i22)).intValue());
            i22++;
        }
        int i24 = i21 + i23;
        if (!list5.isEmpty()) {
            i24 = i24 + 2 + ms.c(i23);
        }
        this.H = i23;
        for (int i25 = 0; i25 < this.I.size(); i25++) {
            i24 += ms.d(23, (j0) this.I.get(i25));
        }
        int i26 = 0;
        int i27 = 0;
        while (true) {
            int size6 = this.J.size();
            list6 = this.J;
            if (i26 >= size6) {
                break;
            }
            i27 += ms.c(((Integer) list6.get(i26)).intValue());
            i26++;
        }
        int i28 = i24 + i27;
        if (!list6.isEmpty()) {
            i28 = i28 + 2 + ms.c(i27);
        }
        this.K = i27;
        for (int i29 = 0; i29 < this.L.size(); i29++) {
            i28 += ms.d(25, (j0) this.L.get(i29));
        }
        if ((this.j & 64) == 64) {
            i28 += ms.d(30, this.M);
        }
        int i30 = 0;
        int i31 = 0;
        while (true) {
            int size7 = this.N.size();
            list7 = this.N;
            if (i30 >= size7) {
                break;
            }
            i31 += ms.c(((Integer) list7.get(i30)).intValue());
            i30++;
        }
        int size8 = (list7.size() * 2) + i28 + i31;
        if ((this.j & 128) == 128) {
            size8 += ms.d(32, this.O);
        }
        for (int i32 = 0; i32 < this.P.size(); i32++) {
            size8 += ms.d(33, (j0) this.P.get(i32));
        }
        int size9 = this.i.size() + j() + size8;
        this.R = size9;
        return size9;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return g12.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        g12 h = g12.h();
        h.i(this);
        return h;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & 1) == 1) {
            msVar.m(1, this.k);
        }
        if (this.p.size() > 0) {
            msVar.v(18);
            msVar.v(this.q);
        }
        for (int i = 0; i < this.p.size(); i++) {
            msVar.n(((Integer) this.p.get(i)).intValue());
        }
        if ((this.j & 2) == 2) {
            msVar.m(3, this.l);
        }
        if ((this.j & 4) == 4) {
            msVar.m(4, this.m);
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            msVar.o(5, (j0) this.n.get(i2));
        }
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            msVar.o(6, (j0) this.o.get(i3));
        }
        if (this.r.size() > 0) {
            msVar.v(58);
            msVar.v(this.s);
        }
        for (int i4 = 0; i4 < this.r.size(); i4++) {
            msVar.n(((Integer) this.r.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.w.size(); i5++) {
            msVar.o(8, (j0) this.w.get(i5));
        }
        for (int i6 = 0; i6 < this.x.size(); i6++) {
            msVar.o(9, (j0) this.x.get(i6));
        }
        for (int i7 = 0; i7 < this.y.size(); i7++) {
            msVar.o(10, (j0) this.y.get(i7));
        }
        for (int i8 = 0; i8 < this.z.size(); i8++) {
            msVar.o(11, (j0) this.z.get(i8));
        }
        for (int i9 = 0; i9 < this.A.size(); i9++) {
            msVar.o(13, (j0) this.A.get(i9));
        }
        if (this.B.size() > 0) {
            msVar.v(130);
            msVar.v(this.C);
        }
        for (int i10 = 0; i10 < this.B.size(); i10++) {
            msVar.n(((Integer) this.B.get(i10)).intValue());
        }
        if ((this.j & 8) == 8) {
            msVar.m(17, this.D);
        }
        if ((this.j & 16) == 16) {
            msVar.o(18, this.E);
        }
        if ((this.j & 32) == 32) {
            msVar.m(19, this.F);
        }
        for (int i11 = 0; i11 < this.t.size(); i11++) {
            msVar.o(20, (j0) this.t.get(i11));
        }
        if (this.u.size() > 0) {
            msVar.v(170);
            msVar.v(this.v);
        }
        for (int i12 = 0; i12 < this.u.size(); i12++) {
            msVar.n(((Integer) this.u.get(i12)).intValue());
        }
        if (this.G.size() > 0) {
            msVar.v(178);
            msVar.v(this.H);
        }
        for (int i13 = 0; i13 < this.G.size(); i13++) {
            msVar.n(((Integer) this.G.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.I.size(); i14++) {
            msVar.o(23, (j0) this.I.get(i14));
        }
        if (this.J.size() > 0) {
            msVar.v(194);
            msVar.v(this.K);
        }
        for (int i15 = 0; i15 < this.J.size(); i15++) {
            msVar.n(((Integer) this.J.get(i15)).intValue());
        }
        for (int i16 = 0; i16 < this.L.size(); i16++) {
            msVar.o(25, (j0) this.L.get(i16));
        }
        if ((this.j & 64) == 64) {
            msVar.o(30, this.M);
        }
        for (int i17 = 0; i17 < this.N.size(); i17++) {
            msVar.m(31, ((Integer) this.N.get(i17)).intValue());
        }
        if ((this.j & 128) == 128) {
            msVar.o(32, this.O);
        }
        for (int i18 = 0; i18 < this.P.size(); i18++) {
            msVar.o(33, (j0) this.P.get(i18));
        }
        jp0Var.a1(19000, msVar);
        msVar.r(this.i);
    }

    public final void p() {
        this.k = 6;
        this.l = 0;
        this.m = 0;
        List list = Collections.EMPTY_LIST;
        this.n = list;
        this.o = list;
        this.p = list;
        this.r = list;
        this.t = list;
        this.u = list;
        this.w = list;
        this.x = list;
        this.y = list;
        this.z = list;
        this.A = list;
        this.B = list;
        this.D = 0;
        this.E = q22.A;
        this.F = 0;
        this.G = list;
        this.I = list;
        this.J = list;
        this.L = list;
        this.M = w22.n;
        this.N = list;
        this.O = d32.l;
        this.P = list;
    }
}
