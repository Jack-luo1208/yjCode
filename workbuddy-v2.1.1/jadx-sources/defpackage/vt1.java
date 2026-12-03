package defpackage;

import java.net.ProtocolException;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vt1 implements Cloneable {
    public static final List J = ka3.k(k32.HTTP_2, k32.HTTP_1_1);
    public static final List K = ka3.k(su.e, su.f);
    public final tt1 A;
    public final oo B;
    public final tx2 C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final long H;
    public final uz1 I;
    public final j80 h;
    public final tw2 i;
    public final List j;
    public final List k;
    public final f53 l;
    public final boolean m;
    public final ks1 n;
    public final boolean o;
    public final boolean p;
    public final ww q;
    public final yl r;
    public final nb0 s;
    public final ProxySelector t;
    public final ks1 u;
    public final SocketFactory v;
    public final SSLSocketFactory w;
    public final X509TrustManager x;
    public final List y;
    public final List z;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public vt1(defpackage.ut1 r8) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.<init>(ut1):void");
    }

    public final ut1 a() {
        ut1 ut1Var = new ut1();
        ut1Var.a = this.h;
        ut1Var.b = this.i;
        at.W(ut1Var.c, this.j);
        at.W(ut1Var.d, this.k);
        ut1Var.e = this.l;
        ut1Var.f = this.m;
        ut1Var.g = this.n;
        ut1Var.h = this.o;
        ut1Var.i = this.p;
        ut1Var.j = this.q;
        ut1Var.k = this.r;
        ut1Var.l = this.s;
        ut1Var.m = this.t;
        ut1Var.n = this.u;
        ut1Var.o = this.v;
        ut1Var.p = this.w;
        ut1Var.q = this.x;
        ut1Var.r = this.y;
        ut1Var.s = this.z;
        ut1Var.t = this.A;
        ut1Var.u = this.B;
        ut1Var.v = this.C;
        ut1Var.w = this.D;
        ut1Var.x = this.E;
        ut1Var.y = this.F;
        ut1Var.z = this.G;
        ut1Var.A = this.H;
        ut1Var.B = this.I;
        return ut1Var;
    }

    public final fe2 b(c9 c9Var, wa2 wa2Var) {
        fe2 fe2Var = new fe2(n13.h, c9Var, wa2Var, new Random(), 0L, this.H);
        if (((xu0) c9Var.l).c("Sec-WebSocket-Extensions") != null) {
            fe2Var.c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return fe2Var;
        }
        ut1 a = a();
        byte[] bArr = ka3.a;
        a.e = new f53();
        List list = fe2.w;
        list.getClass();
        ArrayList arrayList = new ArrayList(list);
        k32 k32Var = k32.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(k32Var) && !arrayList.contains(k32.HTTP_1_1)) {
            ka1.j("protocols must contain h2_prior_knowledge or http/1.1: ", arrayList);
            return null;
        }
        if (arrayList.contains(k32Var) && arrayList.size() > 1) {
            ka1.j("protocols containing h2_prior_knowledge cannot use other protocols: ", arrayList);
            return null;
        }
        if (arrayList.contains(k32.HTTP_1_0)) {
            ka1.j("protocols must not contain http/1.0: ", arrayList);
            return null;
        }
        if (arrayList.contains(null)) {
            ya.i("protocols must not contain null");
            return null;
        }
        arrayList.remove(k32.SPDY_3);
        if (!arrayList.equals(a.s)) {
            a.B = null;
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        unmodifiableList.getClass();
        a.s = unmodifiableList;
        vt1 vt1Var = new vt1(a);
        i30 x = c9Var.x();
        x.j("Upgrade", "websocket");
        x.j("Connection", "Upgrade");
        x.j("Sec-WebSocket-Key", fe2Var.a);
        x.j("Sec-WebSocket-Version", "13");
        x.j("Sec-WebSocket-Extensions", "permessage-deflate");
        c9 b = x.b();
        vd2 vd2Var = new vd2(vt1Var, b, true);
        fe2Var.b = vd2Var;
        vd2Var.e(new jp0(fe2Var, 27, b));
        return fe2Var;
    }

    public final Object clone() {
        return super.clone();
    }
}
