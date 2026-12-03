package defpackage;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fe2 {
    public static final List w = zk2.w(k32.HTTP_1_1);
    public final String a;
    public vd2 b;
    public de2 c;
    public gg3 d;
    public hg3 e;
    public final l13 f;
    public String g;
    public xd2 h;
    public final ArrayDeque i;
    public final ArrayDeque j;
    public long k;
    public boolean l;
    public int m;
    public String n;
    public boolean o;
    public int p;
    public boolean q;
    public final wa2 r;
    public final Random s;
    public final long t;
    public cg3 u;
    public final long v;

    public fe2(n13 n13Var, c9 c9Var, wa2 wa2Var, Random random, long j, long j2) {
        n13Var.getClass();
        this.r = wa2Var;
        this.s = random;
        this.t = j;
        this.u = null;
        this.v = j2;
        this.f = n13Var.e();
        this.i = new ArrayDeque();
        this.j = new ArrayDeque();
        this.m = -1;
        String str = (String) c9Var.k;
        if (!"GET".equals(str)) {
            ya.f(st2.j("Request must be GET: ", str));
            throw null;
        }
        nl nlVar = nl.k;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.a = nb0.q(bArr).a();
    }

    public final void a(xi2 xi2Var, c5 c5Var) {
        xu0 xu0Var = xi2Var.n;
        int i = xi2Var.l;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(st2.n(sb, xi2Var.k, '\''));
        }
        String c = xu0Var.c("Connection");
        if (c == null) {
            c = null;
        }
        if (!"Upgrade".equalsIgnoreCase(c)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + c + '\'');
        }
        String c2 = xu0Var.c("Upgrade");
        if (c2 == null) {
            c2 = null;
        }
        if (!"websocket".equalsIgnoreCase(c2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + c2 + '\'');
        }
        String c3 = xu0Var.c("Sec-WebSocket-Accept");
        String str = c3 != null ? c3 : null;
        nl nlVar = nl.k;
        String a = nb0.m(this.a + WorkletsWebSocket.WEBSOCKET_GUID).b("SHA-1").a();
        if (a21.h(a, str)) {
            if (c5Var == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + a + "' but was '" + str + '\'');
    }

    public final void b(int i, String str) {
        String str2;
        synchronized (this) {
            nl nlVar = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || 1006 < i) && (1015 > i || 2999 < i)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    nl nlVar2 = nl.k;
                    nlVar = nb0.m(str);
                    if (nlVar.h.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.o && !this.l) {
                    this.l = true;
                    this.j.add(new be2(nlVar, i));
                    f();
                }
            } finally {
            }
        }
    }

    public final void c(Exception exc, xi2 xi2Var) {
        synchronized (this) {
            if (this.o) {
                return;
            }
            this.o = true;
            xd2 xd2Var = this.h;
            this.h = null;
            gg3 gg3Var = this.d;
            this.d = null;
            hg3 hg3Var = this.e;
            this.e = null;
            this.f.f();
            try {
                this.r.K(this, exc);
            } finally {
                if (xd2Var != null) {
                    ka3.c(xd2Var);
                }
                if (gg3Var != null) {
                    ka3.c(gg3Var);
                }
                if (hg3Var != null) {
                    ka3.c(hg3Var);
                }
            }
        }
    }

    public final void d(String str, xd2 xd2Var) {
        cg3 cg3Var = this.u;
        cg3Var.getClass();
        synchronized (this) {
            try {
                this.g = str;
                this.h = xd2Var;
                this.e = new hg3(xd2Var.i, this.s, cg3Var.a, cg3Var.c, this.v);
                this.c = new de2(this);
                long j = this.t;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.f.c(new ee2(str.concat(" ping"), nanos, this), nanos);
                }
                if (!this.j.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d = new gg3(xd2Var.h, this, cg3Var.a, cg3Var.e);
    }

    public final void e() {
        while (this.m == -1) {
            gg3 gg3Var = this.d;
            gg3Var.getClass();
            gg3Var.j();
            if (!gg3Var.l) {
                ik ikVar = gg3Var.o;
                int i = gg3Var.i;
                if (i != 1 && i != 2) {
                    byte[] bArr = ka3.a;
                    String hexString = Integer.toHexString(i);
                    hexString.getClass();
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (!gg3Var.h) {
                    long j = gg3Var.j;
                    if (j > 0) {
                        gg3Var.r.G(ikVar, j);
                    }
                    if (gg3Var.k) {
                        if (gg3Var.m) {
                            cn1 cn1Var = gg3Var.p;
                            if (cn1Var == null) {
                                cn1Var = new cn1(1, gg3Var.u);
                                gg3Var.p = cn1Var;
                            }
                            Inflater inflater = (Inflater) cn1Var.k;
                            ik ikVar2 = cn1Var.i;
                            if (ikVar2.i != 0) {
                                ya.i("Failed requirement.");
                                return;
                            }
                            if (cn1Var.j) {
                                inflater.reset();
                            }
                            ikVar2.s(ikVar);
                            ikVar2.R(WorkletsWebSocket.MAX_16_BIT_LENGTH);
                            long bytesRead = inflater.getBytesRead() + ikVar2.i;
                            do {
                                ((yz0) cn1Var.l).b(ikVar, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        fe2 fe2Var = gg3Var.s;
                        if (i == 1) {
                            String K = ikVar.K();
                            fe2Var.getClass();
                            fe2Var.r.M(fe2Var, K);
                        } else {
                            nl i2 = ikVar.i(ikVar.i);
                            fe2Var.getClass();
                            i2.getClass();
                            fe2Var.r.L(fe2Var, i2);
                        }
                    } else {
                        while (!gg3Var.h) {
                            gg3Var.j();
                            if (!gg3Var.l) {
                                break;
                            } else {
                                gg3Var.b();
                            }
                        }
                        if (gg3Var.i != 0) {
                            int i3 = gg3Var.i;
                            byte[] bArr2 = ka3.a;
                            String hexString2 = Integer.toHexString(i3);
                            hexString2.getClass();
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    }
                }
                ya.t("closed");
                return;
            }
            gg3Var.b();
        }
    }

    public final void f() {
        byte[] bArr = ka3.a;
        de2 de2Var = this.c;
        if (de2Var != null) {
            this.f.c(de2Var, 0L);
        }
    }

    public final synchronized boolean g(nl nlVar, int i) {
        if (!this.o && !this.l) {
            if (this.k + nlVar.c() > CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
                b(1001, null);
                return false;
            }
            this.k += nlVar.c();
            this.j.add(new ce2(nlVar, i));
            f();
            return true;
        }
        return false;
    }

    public final boolean h(String str) {
        str.getClass();
        nl nlVar = nl.k;
        return g(nb0.m(str), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #2 {all -> 0x008c, blocks: (B:20:0x0082, B:28:0x008f, B:30:0x0093, B:31:0x009f, B:34:0x00ac, B:38:0x00b0, B:39:0x00b1, B:40:0x00b2, B:42:0x00b6, B:48:0x0128, B:50:0x012c, B:53:0x0145, B:54:0x0147, B:65:0x00e1, B:68:0x0106, B:69:0x010f, B:75:0x00f5, B:76:0x0110, B:78:0x011a, B:79:0x011d, B:80:0x0148, B:81:0x014d, B:47:0x0125, B:33:0x00a0), top: B:18:0x0080, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0136 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013b A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0140 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[Catch: all -> 0x008c, TryCatch #2 {all -> 0x008c, blocks: (B:20:0x0082, B:28:0x008f, B:30:0x0093, B:31:0x009f, B:34:0x00ac, B:38:0x00b0, B:39:0x00b1, B:40:0x00b2, B:42:0x00b6, B:48:0x0128, B:50:0x012c, B:53:0x0145, B:54:0x0147, B:65:0x00e1, B:68:0x0106, B:69:0x010f, B:75:0x00f5, B:76:0x0110, B:78:0x011a, B:79:0x011d, B:80:0x0148, B:81:0x014d, B:47:0x0125, B:33:0x00a0), top: B:18:0x0080, inners: #0, #3 }] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [hg3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.i():boolean");
    }
}
