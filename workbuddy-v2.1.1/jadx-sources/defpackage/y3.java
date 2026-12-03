package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y3 {
    public final sw0 a;
    public final List b;
    public final List c;
    public final nb0 d;
    public final SocketFactory e;
    public final SSLSocketFactory f;
    public final HostnameVerifier g;
    public final oo h;
    public final ks1 i;
    public final ProxySelector j;

    public y3(String str, int i, nb0 nb0Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, oo ooVar, ks1 ks1Var, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        nb0Var.getClass();
        socketFactory.getClass();
        ks1Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.d = nb0Var;
        this.e = socketFactory;
        this.f = sSLSocketFactory;
        this.g = hostnameVerifier;
        this.h = ooVar;
        this.i = ks1Var;
        this.j = proxySelector;
        rw0 rw0Var = new rw0(0);
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            rw0Var.c = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                ya.i("unexpected scheme: ".concat(str2));
                throw null;
            }
            rw0Var.c = "https";
        }
        String B0 = ir0.B0(nb0.r(0, 0, 7, str));
        if (B0 == null) {
            ya.i("unexpected host: ".concat(str));
            throw null;
        }
        rw0Var.f = B0;
        if (1 > i || 65535 < i) {
            ya.f(jv1.d(i, "unexpected port: "));
            throw null;
        }
        rw0Var.b = i;
        this.a = rw0Var.b();
        this.b = ka3.w(list);
        this.c = ka3.w(list2);
    }

    public final boolean a(y3 y3Var) {
        y3Var.getClass();
        return a21.h(this.d, y3Var.d) && a21.h(this.i, y3Var.i) && a21.h(this.b, y3Var.b) && a21.h(this.c, y3Var.c) && a21.h(this.j, y3Var.j) && a21.h(this.f, y3Var.f) && a21.h(this.g, y3Var.g) && a21.h(this.h, y3Var.h) && this.a.f == y3Var.a.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) obj;
        return a21.h(this.a, y3Var.a) && a(y3Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.h) + ((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + ((this.j.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((this.i.hashCode() + ((this.d.hashCode() + ((this.a.i.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sw0 sw0Var = this.a;
        sb.append(sw0Var.e);
        sb.append(':');
        sb.append(sw0Var.f);
        sb.append(", ");
        sb.append("proxySelector=" + this.j);
        sb.append("}");
        return sb.toString();
    }
}
