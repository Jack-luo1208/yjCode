package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j4 extends ox1 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = js1.j() && Build.VERSION.SDK_INT >= 29;
    }

    public j4() {
        ArrayList n0 = mc.n0(new nt2[]{(!js1.j() || Build.VERSION.SDK_INT < 29) ? null : new k4(), new k30(w4.f), new k30(yu.a), new k30(lj.a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = n0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((nt2) next).c()) {
                arrayList.add(next);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.ox1
    public final tx2 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        l4 l4Var = x509TrustManagerExtensions != null ? new l4(x509TrustManager, x509TrustManagerExtensions) : null;
        return l4Var != null ? l4Var : new gg(c(x509TrustManager));
    }

    @Override // defpackage.ox1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        list.getClass();
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((nt2) obj).b(sSLSocket)) {
                    break;
                }
            }
        }
        nt2 nt2Var = (nt2) obj;
        if (nt2Var != null) {
            nt2Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.ox1
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((nt2) obj).b(sSLSocket)) {
                break;
            }
        }
        nt2 nt2Var = (nt2) obj;
        if (nt2Var != null) {
            return nt2Var.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.ox1
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
