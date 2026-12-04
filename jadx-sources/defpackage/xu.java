package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xu implements j30 {
    @Override // defpackage.j30
    public final boolean b(SSLSocket sSLSocket) {
        return wu.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.j30
    public final nt2 m(SSLSocket sSLSocket) {
        return new yu();
    }
}
