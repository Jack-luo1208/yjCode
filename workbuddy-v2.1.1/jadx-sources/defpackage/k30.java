package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k30 implements nt2 {
    public nt2 a;
    public final j30 b;

    public k30(j30 j30Var) {
        this.b = j30Var;
    }

    @Override // defpackage.nt2
    public final String a(SSLSocket sSLSocket) {
        nt2 e = e(sSLSocket);
        if (e != null) {
            return e.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.nt2
    public final boolean b(SSLSocket sSLSocket) {
        return this.b.b(sSLSocket);
    }

    @Override // defpackage.nt2
    public final boolean c() {
        return true;
    }

    @Override // defpackage.nt2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        nt2 e = e(sSLSocket);
        if (e != null) {
            e.d(sSLSocket, str, list);
        }
    }

    public final synchronized nt2 e(SSLSocket sSLSocket) {
        try {
            if (this.a == null && this.b.b(sSLSocket)) {
                this.a = this.b.m(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
