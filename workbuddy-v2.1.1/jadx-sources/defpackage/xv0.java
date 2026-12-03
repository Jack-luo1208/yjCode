package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xv0 implements gf0 {
    public final /* synthetic */ int a = 0;
    public int b;
    public final Object c;
    public Object d;
    public final Cloneable e;
    public final Object f;
    public final Object g;
    public final Object h;

    public xv0(vt1 vt1Var, yd2 yd2Var, rd2 rd2Var, qd2 qd2Var) {
        rd2Var.getClass();
        qd2Var.getClass();
        this.e = vt1Var;
        this.f = yd2Var;
        this.g = rd2Var;
        this.h = qd2Var;
        this.c = new ip(rd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xv0(wc1 wc1Var, kn1 kn1Var, String[] strArr, String[] strArr2, String[] strArr3, String str, int i) {
        wc1Var.getClass();
        this.c = wc1Var;
        this.d = kn1Var;
        this.e = strArr;
        this.f = strArr2;
        this.g = strArr3;
        this.h = str;
        this.b = i;
    }

    @Override // defpackage.gf0
    public void a(c9 c9Var) {
        Proxy.Type type = ((yd2) this.f).q.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((String) c9Var.k);
        sb.append(' ');
        sw0 sw0Var = (sw0) c9Var.j;
        if (sw0Var.a || type != Proxy.Type.HTTP) {
            String b = sw0Var.b();
            String d = sw0Var.d();
            if (d != null) {
                b = b + '?' + d;
            }
            sb.append(b);
        } else {
            sb.append(sw0Var);
        }
        sb.append(" HTTP/1.1");
        j((xu0) c9Var.l, sb.toString());
    }

    @Override // defpackage.gf0
    public vt2 b(xi2 xi2Var) {
        if (!qw0.a(xi2Var)) {
            return i(0L);
        }
        String c = xi2Var.n.c("Transfer-Encoding");
        if (c == null) {
            c = null;
        }
        if ("chunked".equalsIgnoreCase(c)) {
            sw0 sw0Var = (sw0) xi2Var.i.j;
            if (this.b == 4) {
                this.b = 5;
                return new uv0(this, sw0Var);
            }
            w82.c(this.b, "state: ");
            return null;
        }
        long j = ka3.j(xi2Var);
        if (j != -1) {
            return i(j);
        }
        if (this.b != 4) {
            w82.c(this.b, "state: ");
            return null;
        }
        this.b = 5;
        ((yd2) this.f).k();
        return new wv0(this);
    }

    @Override // defpackage.gf0
    public void c() {
        ((tk) this.h).flush();
    }

    @Override // defpackage.gf0
    public void cancel() {
        Socket socket = ((yd2) this.f).b;
        if (socket != null) {
            ka3.d(socket);
        }
    }

    @Override // defpackage.gf0
    public void d() {
        ((tk) this.h).flush();
    }

    @Override // defpackage.gf0
    public long e(xi2 xi2Var) {
        if (!qw0.a(xi2Var)) {
            return 0L;
        }
        String c = xi2Var.n.c("Transfer-Encoding");
        if (c == null) {
            c = null;
        }
        if ("chunked".equalsIgnoreCase(c)) {
            return -1L;
        }
        return ka3.j(xi2Var);
    }

    @Override // defpackage.gf0
    public rs2 f(c9 c9Var, long j) {
        zh2 zh2Var = (zh2) c9Var.m;
        if (zh2Var != null && zh2Var.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(((xu0) c9Var.l).c("Transfer-Encoding"))) {
            if (this.b == 1) {
                this.b = 2;
                return new tv0(this);
            }
            w82.c(this.b, "state: ");
            return null;
        }
        if (j == -1) {
            w82.r("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.b == 1) {
            this.b = 2;
            return new n30(this);
        }
        w82.c(this.b, "state: ");
        return null;
    }

    @Override // defpackage.gf0
    public wi2 g(boolean z) {
        ip ipVar = (ip) this.c;
        int i = this.b;
        if (i != 1 && i != 3) {
            w82.c(this.b, "state: ");
            return null;
        }
        try {
            String v = ((uk) ipVar.c).v(ipVar.b);
            ipVar.b -= v.length();
            i9 P = m83.P(v);
            int i2 = P.b;
            wi2 wi2Var = new wi2();
            wi2Var.b = (k32) P.c;
            wi2Var.c = i2;
            wi2Var.d = (String) P.d;
            wu0 wu0Var = new wu0();
            while (true) {
                String v2 = ((uk) ipVar.c).v(ipVar.b);
                ipVar.b -= v2.length();
                if (v2.length() == 0) {
                    break;
                }
                wu0Var.c(v2);
            }
            wi2Var.f = wu0Var.f().k();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.b = 3;
                return wi2Var;
            }
            this.b = 4;
            return wi2Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(((yd2) this.f).q.a.a.f()), e);
        }
    }

    @Override // defpackage.gf0
    public yd2 h() {
        return (yd2) this.f;
    }

    public vv0 i(long j) {
        if (this.b == 4) {
            this.b = 5;
            return new vv0(this, j);
        }
        w82.c(this.b, "state: ");
        return null;
    }

    public void j(xu0 xu0Var, String str) {
        tk tkVar = (tk) this.h;
        if (this.b != 0) {
            w82.c(this.b, "state: ");
            return;
        }
        tkVar.B(str).B("\r\n");
        int size = xu0Var.size();
        for (int i = 0; i < size; i++) {
            tkVar.B(xu0Var.h(i)).B(": ").B(xu0Var.m(i)).B("\r\n");
        }
        tkVar.B("\r\n");
        this.b = 1;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return ((wc1) this.c) + " version=" + ((kn1) this.d);
            default:
                return super.toString();
        }
    }
}
