package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class em implements i11 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ em(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public em(ReactApplicationContext reactApplicationContext) {
        this.a = 3;
        this.b = new WeakReference(reactApplicationContext);
    }

    public em(vt1 vt1Var) {
        this.a = 4;
        vt1Var.getClass();
        this.b = vt1Var;
    }

    public em(ww wwVar) {
        this.a = 1;
        wwVar.getClass();
        this.b = wwVar;
    }

    public static xi2 b(c9 c9Var) {
        ArrayList arrayList = new ArrayList(20);
        Pattern pattern = fl1.d;
        fl1 z = aq1.z("text/plain");
        Charset charset = zo.a;
        Charset a = z.a(null);
        if (a == null) {
            try {
                z = aq1.z(z + "; charset=utf-8");
            } catch (IllegalArgumentException unused) {
                z = null;
            }
        } else {
            charset = a;
        }
        ik ikVar = new ik();
        charset.getClass();
        if (14 > "File not found".length()) {
            ya.j("endIndex > string.length: ", 14, " > ", "File not found".length());
        } else if (charset.equals(zo.a)) {
            ikVar.T(0, 14, "File not found");
        } else {
            byte[] bytes = "File not found".substring(0, 14).getBytes(charset);
            bytes.getClass();
            ikVar.m1write(bytes, 0, bytes.length);
        }
        ae2 ae2Var = new ae2(ikVar, z, ikVar.i);
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new xi2(c9Var, k32.HTTP_1_1, "File not found", 404, null, new xu0((String[]) array), ae2Var, null, null, null, 0L, 0L, null);
        }
        ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        return null;
    }

    public static int e(xi2 xi2Var, int i) {
        String c = xi2Var.n.c("Retry-After");
        if (c == null) {
            c = null;
        }
        if (c == null) {
            return i;
        }
        Pattern compile = Pattern.compile("\\d+");
        compile.getClass();
        if (!compile.matcher(c).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(c);
        valueOf.getClass();
        return valueOf.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d2, code lost:
    
        r3.g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0828 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x06de  */
    @Override // defpackage.i11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.xi2 a(defpackage.zd2 r48) {
        /*
            Method dump skipped, instructions count: 2746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em.a(zd2):xi2");
    }

    public c9 c(xi2 xi2Var, c5 c5Var) {
        rw0 rw0Var;
        zh2 zh2Var;
        xi2 xi2Var2;
        yd2 yd2Var;
        lk2 lk2Var = (c5Var == null || (yd2Var = (yd2) c5Var.b) == null) ? null : yd2Var.q;
        int i = xi2Var.l;
        c9 c9Var = xi2Var.i;
        String str = (String) c9Var.k;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((vt1) this.b).n.getClass();
                return null;
            }
            if (i == 421) {
                zh2 zh2Var2 = (zh2) c9Var.m;
                if ((zh2Var2 == null || !zh2Var2.isOneShot()) && c5Var != null && !a21.h(((hf0) c5Var.d).h.a.e, ((yd2) c5Var.b).q.a.a.e)) {
                    yd2 yd2Var2 = (yd2) c5Var.b;
                    synchronized (yd2Var2) {
                        yd2Var2.j = true;
                    }
                    return xi2Var.i;
                }
            } else if (i == 503) {
                xi2 xi2Var3 = xi2Var.r;
                if ((xi2Var3 == null || xi2Var3.l != 503) && e(xi2Var, Integer.MAX_VALUE) == 0) {
                    return xi2Var.i;
                }
            } else {
                if (i == 407) {
                    lk2Var.getClass();
                    if (lk2Var.b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    ((vt1) this.b).u.getClass();
                    return null;
                }
                if (i != 408) {
                    switch (i) {
                    }
                } else if (((vt1) this.b).m && (((zh2Var = (zh2) c9Var.m) == null || !zh2Var.isOneShot()) && (((xi2Var2 = xi2Var.r) == null || xi2Var2.l != 408) && e(xi2Var, 0) <= 0))) {
                    return xi2Var.i;
                }
            }
            return null;
        }
        vt1 vt1Var = (vt1) this.b;
        if (vt1Var.o) {
            String c = xi2Var.n.c("Location");
            if (c == null) {
                c = null;
            }
            c9 c9Var2 = xi2Var.i;
            if (c != null) {
                sw0 sw0Var = (sw0) c9Var2.j;
                sw0Var.getClass();
                try {
                    rw0Var = new rw0(0);
                    rw0Var.e(sw0Var, c);
                } catch (IllegalArgumentException unused) {
                    rw0Var = null;
                }
                sw0 b = rw0Var != null ? rw0Var.b() : null;
                if (b != null && (a21.h(b.b, ((sw0) c9Var2.j).b) || vt1Var.p)) {
                    i30 x = c9Var2.x();
                    if (aq1.b0(str)) {
                        int i2 = xi2Var.l;
                        boolean z = str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                        if (str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                            x.k(str, z ? (zh2) c9Var2.m : null);
                        } else {
                            x.k("GET", null);
                        }
                        if (!z) {
                            ((wu0) x.b).h("Transfer-Encoding");
                            ((wu0) x.b).h("Content-Length");
                            ((wu0) x.b).h("Content-Type");
                        }
                    }
                    if (!ka3.a((sw0) c9Var2.j, b)) {
                        ((wu0) x.b).h("Authorization");
                    }
                    x.d = b;
                    return x.b();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002b, code lost:
    
        if (r6 == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(java.io.IOException r3, defpackage.vd2 r4, defpackage.c9 r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Object r2 = r2.b
            vt1 r2 = (defpackage.vt1) r2
            boolean r2 = r2.m
            r0 = 0
            if (r2 != 0) goto Lb
            goto La7
        Lb:
            if (r6 == 0) goto L1e
            java.lang.Object r2 = r5.m
            zh2 r2 = (defpackage.zh2) r2
            if (r2 == 0) goto L19
            boolean r2 = r2.isOneShot()
            if (r2 != 0) goto La7
        L19:
            boolean r2 = r3 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L1e
            return r0
        L1e:
            boolean r2 = r3 instanceof java.net.ProtocolException
            if (r2 == 0) goto L23
            return r0
        L23:
            boolean r2 = r3 instanceof java.io.InterruptedIOException
            if (r2 == 0) goto L2e
            boolean r2 = r3 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto La7
            if (r6 != 0) goto La7
            goto L41
        L2e:
            boolean r2 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r2 == 0) goto L3c
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof java.security.cert.CertificateException
            if (r2 == 0) goto L3c
            goto La7
        L3c:
            boolean r2 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r2 == 0) goto L41
            return r0
        L41:
            hf0 r2 = r4.l
            r2.getClass()
            int r3 = r2.c
            r4 = 1
            if (r3 != 0) goto L55
            int r5 = r2.d
            if (r5 != 0) goto L55
            int r5 = r2.e
            if (r5 != 0) goto L55
            r2 = r0
            goto La5
        L55:
            lk2 r5 = r2.f
            if (r5 == 0) goto L5a
            goto L90
        L5a:
            r5 = 0
            if (r3 > r4) goto L8c
            int r3 = r2.d
            if (r3 > r4) goto L8c
            int r3 = r2.e
            if (r3 <= 0) goto L66
            goto L8c
        L66:
            vd2 r3 = r2.i
            yd2 r3 = r3.m
            if (r3 == 0) goto L8c
            monitor-enter(r3)
            int r6 = r3.k     // Catch: java.lang.Throwable -> L89
            if (r6 == 0) goto L73
            monitor-exit(r3)
            goto L8c
        L73:
            lk2 r6 = r3.q     // Catch: java.lang.Throwable -> L89
            y3 r6 = r6.a     // Catch: java.lang.Throwable -> L89
            sw0 r6 = r6.a     // Catch: java.lang.Throwable -> L89
            y3 r1 = r2.h     // Catch: java.lang.Throwable -> L89
            sw0 r1 = r1.a     // Catch: java.lang.Throwable -> L89
            boolean r6 = defpackage.ka3.a(r6, r1)     // Catch: java.lang.Throwable -> L89
            if (r6 != 0) goto L85
            monitor-exit(r3)
            goto L8c
        L85:
            lk2 r5 = r3.q     // Catch: java.lang.Throwable -> L89
            monitor-exit(r3)
            goto L8c
        L89:
            r2 = move-exception
            monitor-exit(r3)
            throw r2
        L8c:
            if (r5 == 0) goto L92
            r2.f = r5
        L90:
            r2 = r4
            goto La5
        L92:
            f4 r3 = r2.a
            if (r3 == 0) goto L9d
            boolean r3 = r3.k()
            if (r3 != r4) goto L9d
            goto L90
        L9d:
            b8 r2 = r2.b
            if (r2 == 0) goto L90
            boolean r2 = r2.d()
        La5:
            if (r2 != 0) goto La8
        La7:
            return r0
        La8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em.d(java.io.IOException, vd2, c9, boolean):boolean");
    }
}
