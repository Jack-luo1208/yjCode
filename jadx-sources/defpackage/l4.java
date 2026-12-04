package defpackage;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l4 extends tx2 {
    public final X509TrustManager o;
    public final X509TrustManagerExtensions p;

    public l4(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.o = x509TrustManager;
        this.p = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l4) && ((l4) obj).o == this.o;
    }

    public final int hashCode() {
        return System.identityHashCode(this.o);
    }

    @Override // defpackage.tx2
    public final List q(List list, String str) {
        list.getClass();
        str.getClass();
        Object[] array = list.toArray(new X509Certificate[0]);
        if (array == null) {
            ya.v("null cannot be cast to non-null type kotlin.Array<T>");
            return null;
        }
        try {
            List<X509Certificate> checkServerTrusted = this.p.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            checkServerTrusted.getClass();
            return checkServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }
}
