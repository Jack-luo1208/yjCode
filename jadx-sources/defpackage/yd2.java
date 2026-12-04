package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yd2 extends aw0 {
    public Socket b;
    public Socket c;
    public ru0 d;
    public k32 e;
    public hw0 f;
    public rd2 g;
    public qd2 h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final ArrayList o;
    public long p;
    public final lk2 q;

    public yd2(zi0 zi0Var, lk2 lk2Var) {
        zi0Var.getClass();
        lk2Var.getClass();
        this.q = lk2Var;
        this.n = 1;
        this.o = new ArrayList();
        this.p = Long.MAX_VALUE;
    }

    public static void d(vt1 vt1Var, lk2 lk2Var, IOException iOException) {
        vt1Var.getClass();
        lk2Var.getClass();
        iOException.getClass();
        if (lk2Var.b.type() != Proxy.Type.DIRECT) {
            y3 y3Var = lk2Var.a;
            y3Var.j.connectFailed(y3Var.a.g(), lk2Var.b.address(), iOException);
        }
        uz1 uz1Var = vt1Var.I;
        synchronized (uz1Var) {
            ((LinkedHashSet) uz1Var.i).add(lk2Var);
        }
    }

    @Override // defpackage.aw0
    public final synchronized void a(hw0 hw0Var, oq2 oq2Var) {
        oq2Var.getClass();
        this.n = (oq2Var.a & 16) != 0 ? oq2Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.aw0
    public final void b(ow0 ow0Var) {
        ow0Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, boolean z, km kmVar) {
        lk2 lk2Var;
        if (this.e != null) {
            w82.r("already connected");
            return;
        }
        List list = this.q.a.c;
        tu tuVar = new tu(list);
        y3 y3Var = this.q.a;
        if (y3Var.f == null) {
            if (!list.contains(su.f)) {
                throw new mk2(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.q.a.a.e;
            ox1 ox1Var = ox1.a;
            if (!ox1.a.h(str)) {
                throw new mk2(new UnknownServiceException(jv1.g("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (y3Var.b.contains(k32.H2_PRIOR_KNOWLEDGE)) {
            throw new mk2(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        mk2 mk2Var = null;
        do {
            try {
                lk2 lk2Var2 = this.q;
                if (lk2Var2.a.f != null && lk2Var2.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, kmVar);
                    if (this.b == null) {
                        lk2Var = this.q;
                        if (lk2Var.a.f == null && lk2Var.b.type() == Proxy.Type.HTTP && this.b == null) {
                            throw new mk2(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.p = System.nanoTime();
                        return;
                    }
                } else {
                    e(i, i2, kmVar);
                }
                g(tuVar, kmVar);
                this.q.c.getClass();
                lk2Var = this.q;
                if (lk2Var.a.f == null) {
                }
                this.p = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.c;
                if (socket != null) {
                    ka3.d(socket);
                }
                Socket socket2 = this.b;
                if (socket2 != null) {
                    ka3.d(socket2);
                }
                this.c = null;
                this.b = null;
                this.g = null;
                this.h = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.n = 1;
                this.q.c.getClass();
                if (mk2Var == null) {
                    mk2Var = new mk2(e);
                } else {
                    f73.b(mk2Var.i, e);
                    mk2Var.h = e;
                }
                if (!z) {
                    throw mk2Var;
                }
                tuVar.c = true;
                if (!tuVar.b) {
                    throw mk2Var;
                }
                if (e instanceof ProtocolException) {
                    throw mk2Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw mk2Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw mk2Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw mk2Var;
                }
            }
        } while (e instanceof SSLException);
        throw mk2Var;
    }

    public final void e(int i, int i2, km kmVar) {
        Socket socket;
        int i3;
        lk2 lk2Var = this.q;
        Proxy proxy = lk2Var.b;
        y3 y3Var = lk2Var.a;
        Proxy.Type type = proxy.type();
        int i4 = 1;
        if (type != null && ((i3 = wd2.a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = y3Var.e.createSocket();
            socket.getClass();
        } else {
            socket = new Socket(proxy);
        }
        this.b = socket;
        this.q.c.getClass();
        socket.setSoTimeout(i2);
        try {
            ox1 ox1Var = ox1.a;
            ox1.a.e(socket, this.q.c, i);
            try {
                ot2 ot2Var = new ot2(socket);
                InputStream inputStream = socket.getInputStream();
                inputStream.getClass();
                this.g = new rd2(new jd(ot2Var, new jd(inputStream, ot2Var)));
                ot2 ot2Var2 = new ot2(socket);
                OutputStream outputStream = socket.getOutputStream();
                outputStream.getClass();
                this.h = new qd2(new id(ot2Var2, 0, new id(outputStream, i4, ot2Var2)));
            } catch (NullPointerException e) {
                if (a21.h(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.q.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, km kmVar) {
        i30 i30Var = new i30(3);
        lk2 lk2Var = this.q;
        sw0 sw0Var = lk2Var.a.a;
        sw0Var.getClass();
        i30Var.d = sw0Var;
        i30Var.k("CONNECT", null);
        y3 y3Var = lk2Var.a;
        i30Var.j("Host", ka3.v(y3Var.a, true));
        i30Var.j("Proxy-Connection", "Keep-Alive");
        i30Var.j("User-Agent", "okhttp/4.9.2");
        c9 b = i30Var.b();
        wu0 wu0Var = new wu0();
        f00.l("Proxy-Authenticate");
        f00.n("OkHttp-Preemptive", "Proxy-Authenticate");
        wu0Var.h("Proxy-Authenticate");
        wu0Var.d("Proxy-Authenticate", "OkHttp-Preemptive");
        wu0Var.f();
        y3Var.i.getClass();
        sw0 sw0Var2 = (sw0) b.j;
        e(i, i2, kmVar);
        String str = "CONNECT " + ka3.v(sw0Var2, true) + " HTTP/1.1";
        rd2 rd2Var = this.g;
        rd2Var.getClass();
        qd2 qd2Var = this.h;
        qd2Var.getClass();
        xv0 xv0Var = new xv0(null, this, rd2Var, qd2Var);
        k33 timeout = rd2Var.h.timeout();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.g(j, timeUnit);
        qd2Var.h.timeout().g(i3, timeUnit);
        xv0Var.j((xu0) b.l, str);
        xv0Var.c();
        wi2 g = xv0Var.g(false);
        g.getClass();
        g.a = b;
        xi2 a = g.a();
        int i4 = a.l;
        long j2 = ka3.j(a);
        if (j2 != -1) {
            vv0 i5 = xv0Var.i(j2);
            ka3.t(i5, Integer.MAX_VALUE);
            i5.close();
        }
        if (i4 == 200) {
            if (rd2Var.i.q() && qd2Var.i.q()) {
                return;
            }
            ya.t("TLS tunnel buffered too many bytes!");
            return;
        }
        if (i4 != 407) {
            ya.t(jv1.d(i4, "Unexpected response code for CONNECT: "));
        } else {
            y3Var.i.getClass();
            ya.t("Failed to authenticate with proxy");
        }
    }

    public final void g(tu tuVar, km kmVar) {
        k32 k32Var = k32.HTTP_1_1;
        y3 y3Var = this.q.a;
        SSLSocketFactory sSLSocketFactory = y3Var.f;
        if (sSLSocketFactory == null) {
            List list = y3Var.b;
            k32 k32Var2 = k32.H2_PRIOR_KNOWLEDGE;
            boolean contains = list.contains(k32Var2);
            Socket socket = this.b;
            if (!contains) {
                this.c = socket;
                this.e = k32Var;
                return;
            } else {
                this.c = socket;
                this.e = k32Var2;
                l();
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.b;
            sw0 sw0Var = y3Var.a;
            int i = 1;
            Socket createSocket = sSLSocketFactory.createSocket(socket2, sw0Var.e, sw0Var.f, true);
            if (createSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                su a = tuVar.a(sSLSocket2);
                if (a.b) {
                    ox1 ox1Var = ox1.a;
                    ox1.a.d(sSLSocket2, y3Var.a.e, y3Var.b);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                ru0 z = pa3.z(session);
                HostnameVerifier hostnameVerifier = y3Var.g;
                hostnameVerifier.getClass();
                boolean verify = hostnameVerifier.verify(y3Var.a.e, session);
                int i2 = 2;
                int i3 = 0;
                if (verify) {
                    oo ooVar = y3Var.h;
                    ooVar.getClass();
                    this.d = new ru0(z.b, z.c, z.d, new x20(ooVar, z, y3Var, i2));
                    y3Var.a.e.getClass();
                    Iterator it = ooVar.a.iterator();
                    if (it.hasNext()) {
                        st2.v(it.next());
                        throw null;
                    }
                    if (a.b) {
                        ox1 ox1Var2 = ox1.a;
                        str = ox1.a.f(sSLSocket2);
                    }
                    this.c = sSLSocket2;
                    ot2 ot2Var = new ot2(sSLSocket2);
                    InputStream inputStream = sSLSocket2.getInputStream();
                    inputStream.getClass();
                    this.g = new rd2(new jd(ot2Var, new jd(inputStream, ot2Var)));
                    ot2 ot2Var2 = new ot2(sSLSocket2);
                    OutputStream outputStream = sSLSocket2.getOutputStream();
                    outputStream.getClass();
                    this.h = new qd2(new id(ot2Var2, i3, new id(outputStream, i, ot2Var2)));
                    if (str != null) {
                        k32Var = m83.s(str);
                    }
                    this.e = k32Var;
                    ox1 ox1Var3 = ox1.a;
                    ox1.a.a(sSLSocket2);
                    if (this.e == k32.HTTP_2) {
                        l();
                        return;
                    }
                    return;
                }
                List a2 = z.a();
                if (a2.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + y3Var.a.e + " not verified (no certificates)");
                }
                Object obj = a2.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(y3Var.a.e);
                sb.append(" not verified:\n              |    certificate: ");
                oo ooVar2 = oo.c;
                StringBuilder sb2 = new StringBuilder("sha256/");
                nl nlVar = nl.k;
                PublicKey publicKey = x509Certificate.getPublicKey();
                publicKey.getClass();
                byte[] encoded = publicKey.getEncoded();
                encoded.getClass();
                sb2.append(nb0.q(encoded).b("SHA-256").a());
                sb.append(sb2.toString());
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                subjectDN.getClass();
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(us.u0(tt1.a(x509Certificate, 7), tt1.a(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(zx2.t0(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    ox1 ox1Var4 = ox1.a;
                    ox1.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    ka3.d(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
    
        if (defpackage.tt1.c(r5, (java.security.cert.X509Certificate) r10) != false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(defpackage.y3 r9, java.util.List r10) {
        /*
            r8 = this;
            sw0 r0 = r9.a
            byte[] r1 = defpackage.ka3.a
            java.util.ArrayList r1 = r8.o
            int r1 = r1.size()
            int r2 = r8.n
            r3 = 0
            if (r1 >= r2) goto Lda
            boolean r1 = r8.i
            if (r1 == 0) goto L15
            goto Lda
        L15:
            lk2 r1 = r8.q
            y3 r2 = r1.a
            y3 r4 = r1.a
            boolean r2 = r2.a(r9)
            if (r2 != 0) goto L23
            goto Lda
        L23:
            java.lang.String r2 = r0.e
            java.lang.String r5 = r0.e
            sw0 r6 = r4.a
            java.lang.String r6 = r6.e
            boolean r2 = defpackage.a21.h(r2, r6)
            if (r2 == 0) goto L33
            goto Lca
        L33:
            hw0 r2 = r8.f
            if (r2 != 0) goto L39
            goto Lda
        L39:
            if (r10 == 0) goto Lda
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L43
            goto Lda
        L43:
            java.util.Iterator r10 = r10.iterator()
        L47:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto Lda
            java.lang.Object r2 = r10.next()
            lk2 r2 = (defpackage.lk2) r2
            java.net.Proxy r6 = r2.b
            java.net.Proxy$Type r6 = r6.type()
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT
            if (r6 != r7) goto L47
            java.net.Proxy r6 = r1.b
            java.net.Proxy$Type r6 = r6.type()
            if (r6 != r7) goto L47
            java.net.InetSocketAddress r6 = r1.c
            java.net.InetSocketAddress r2 = r2.c
            boolean r2 = defpackage.a21.h(r6, r2)
            if (r2 == 0) goto L47
            javax.net.ssl.HostnameVerifier r10 = r9.g
            tt1 r1 = defpackage.tt1.a
            if (r10 == r1) goto L76
            goto Lda
        L76:
            byte[] r10 = defpackage.ka3.a
            sw0 r10 = r4.a
            int r0 = r0.f
            int r1 = r10.f
            if (r0 == r1) goto L81
            goto Lda
        L81:
            java.lang.String r10 = r10.e
            boolean r10 = defpackage.a21.h(r5, r10)
            if (r10 == 0) goto L8a
            goto Laa
        L8a:
            boolean r10 = r8.j
            if (r10 != 0) goto Lda
            ru0 r10 = r8.d
            if (r10 == 0) goto Lda
            java.util.List r10 = r10.a()
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lda
            java.lang.Object r10 = r10.get(r3)
            if (r10 == 0) goto Ld5
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10
            boolean r10 = defpackage.tt1.c(r5, r10)
            if (r10 == 0) goto Lda
        Laa:
            oo r9 = r9.h     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r9.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            ru0 r8 = r8.d     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.util.List r8 = r8.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r5.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.util.Set r8 = r9.a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.util.Iterator r8 = r8.iterator()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            boolean r9 = r8.hasNext()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            if (r9 != 0) goto Lcc
        Lca:
            r8 = 1
            return r8
        Lcc:
            java.lang.Object r8 = r8.next()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            defpackage.st2.v(r8)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8 = 0
            throw r8     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
        Ld5:
            java.lang.String r8 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            defpackage.ya.v(r8)
        Lda:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.h(y3, java.util.List):boolean");
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = ka3.a;
        long nanoTime = System.nanoTime();
        Socket socket = this.b;
        socket.getClass();
        Socket socket2 = this.c;
        socket2.getClass();
        this.g.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        hw0 hw0Var = this.f;
        if (hw0Var != null) {
            synchronized (hw0Var) {
                if (hw0Var.m) {
                    return false;
                }
                if (hw0Var.u < hw0Var.t) {
                    if (nanoTime >= hw0Var.v) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = nanoTime - this.p;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.q();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final gf0 j(vt1 vt1Var, zd2 zd2Var) {
        vt1Var.getClass();
        int i = zd2Var.h;
        Socket socket = this.c;
        socket.getClass();
        rd2 rd2Var = this.g;
        rd2Var.getClass();
        qd2 qd2Var = this.h;
        qd2Var.getClass();
        hw0 hw0Var = this.f;
        if (hw0Var != null) {
            return new iw0(vt1Var, this, zd2Var, hw0Var);
        }
        socket.setSoTimeout(i);
        k33 timeout = rd2Var.h.timeout();
        long j = i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.g(j, timeUnit);
        qd2Var.h.timeout().g(zd2Var.i, timeUnit);
        return new xv0(vt1Var, this, rd2Var, qd2Var);
    }

    public final synchronized void k() {
        this.i = true;
    }

    public final void l() {
        int i;
        Socket socket = this.c;
        socket.getClass();
        rd2 rd2Var = this.g;
        rd2Var.getClass();
        qd2 qd2Var = this.h;
        qd2Var.getClass();
        socket.setSoTimeout(0);
        n13 n13Var = n13.h;
        c9 c9Var = new c9(n13Var);
        String str = this.q.a.a.e;
        str.getClass();
        c9Var.i = socket;
        c9Var.j = ka3.g + ' ' + str;
        c9Var.k = rd2Var;
        c9Var.l = qd2Var;
        c9Var.m = this;
        hw0 hw0Var = new hw0(c9Var);
        this.f = hw0Var;
        oq2 oq2Var = hw0.G;
        this.n = (oq2Var.a & 16) != 0 ? oq2Var.b[4] : Integer.MAX_VALUE;
        pw0 pw0Var = hw0Var.D;
        synchronized (pw0Var) {
            try {
                if (pw0Var.j) {
                    throw new IOException("closed");
                }
                Logger logger = pw0.m;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ka3.h(">> CONNECTION " + yv0.a.d(), new Object[0]));
                }
                pw0Var.l.g(yv0.a);
                pw0Var.l.flush();
            } finally {
            }
        }
        pw0 pw0Var2 = hw0Var.D;
        oq2 oq2Var2 = hw0Var.w;
        synchronized (pw0Var2) {
            try {
                oq2Var2.getClass();
                if (pw0Var2.j) {
                    throw new IOException("closed");
                }
                pw0Var2.m(0, Integer.bitCount(oq2Var2.a) * 6, 4, 0);
                int i2 = 0;
                while (true) {
                    if (i2 >= 10) {
                        break;
                    }
                    boolean z = true;
                    if (((1 << i2) & oq2Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        pw0Var2.l.writeShort(i2 != 4 ? i2 != 7 ? i2 : 4 : 3);
                        pw0Var2.l.writeInt(oq2Var2.b[i2]);
                    }
                    i2++;
                }
                pw0Var2.l.flush();
            } finally {
            }
        }
        if (hw0Var.w.a() != 65535) {
            hw0Var.D.D(0, r10 - WorkletsWebSocket.MAX_16_BIT_LENGTH);
        }
        n13Var.e().c(new z70(i, hw0Var.E, hw0Var.j), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        lk2 lk2Var = this.q;
        sb.append(lk2Var.a.a.e);
        sb.append(':');
        sb.append(lk2Var.a.a.f);
        sb.append(", proxy=");
        sb.append(lk2Var.b);
        sb.append(" hostAddress=");
        sb.append(lk2Var.c);
        sb.append(" cipherSuite=");
        ru0 ru0Var = this.d;
        sb.append(ru0Var != null ? ru0Var.c : "none");
        sb.append(" protocol=");
        sb.append(this.e);
        sb.append('}');
        return sb.toString();
    }
}
