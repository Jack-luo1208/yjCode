package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v4 extends ox1 {
    public static final boolean e;
    public final ArrayList c;
    public final fs d;

    static {
        boolean z = false;
        if (js1.j() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public v4() {
        ww2 ww2Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            ww2Var = new ww2(cls);
        } catch (Exception e2) {
            ox1.a.getClass();
            ox1.i("unable to load android socket classes", 5, e2);
            ww2Var = null;
        }
        ArrayList n0 = mc.n0(new nt2[]{ww2Var, new k30(w4.f), new k30(yu.a), new k30(lj.a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = n0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((nt2) next).c()) {
                arrayList.add(next);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new fs(method3, method2, method);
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
    public final w53 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.getClass();
            declaredMethod.setAccessible(true);
            return new u4(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() {
        fs fsVar = this.d;
        fsVar.getClass();
        Method method = fsVar.a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                Method method2 = fsVar.b;
                method2.getClass();
                method2.invoke(invoke, "response.body().close()");
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.ox1
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.ox1
    public final void j(String str, Object obj) {
        fs fsVar = this.d;
        fsVar.getClass();
        if (obj != null) {
            try {
                Method method = fsVar.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        ox1.i(str, 5, null);
    }
}
