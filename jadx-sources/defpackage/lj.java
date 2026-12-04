package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lj implements nt2 {
    public static final kj a = new kj();

    @Override // defpackage.nt2
    public final String a(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.nt2
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.nt2
    public final boolean c() {
        boolean z = jj.d;
        return jj.d;
    }

    @Override // defpackage.nt2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.getClass();
            ox1 ox1Var = ox1.a;
            Object[] array = js1.f(list).toArray(new String[0]);
            if (array == null) {
                ya.v("null cannot be cast to non-null type kotlin.Array<T>");
            } else {
                parameters.setApplicationProtocols((String[]) array);
                bCSSLSocket.setParameters(parameters);
            }
        }
    }
}
