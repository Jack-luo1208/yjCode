package expo.modules.fetch;

import defpackage.aj2;
import defpackage.bs;
import defpackage.di2;
import defpackage.vd2;
import defpackage.xa;
import defpackage.zk2;
import expo.modules.kotlin.sharedobjects.SharedObject;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/fetch/NativeRequest;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NativeRequest extends SharedObject {
    public final NativeResponse j;
    public final di2 k;
    public vd2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRequest(xa xaVar, NativeResponse nativeResponse) {
        super(xaVar.b);
        nativeResponse.getClass();
        this.j = nativeResponse;
        di2 di2Var = new di2();
        di2Var.a = null;
        this.k = di2Var;
    }

    public final void r() {
        vd2 vd2Var = this.l;
        if (vd2Var == null) {
            return;
        }
        vd2Var.d();
        NativeResponse nativeResponse = this.j;
        nativeResponse.getClass();
        bs bsVar = new bs(23);
        nativeResponse.o = bsVar;
        if (nativeResponse.u() == aj2.BODY_STREAMING_STARTED) {
            nativeResponse.j("didFailWithError", new Object[]{zk2.x(bsVar)});
        }
        nativeResponse.D(aj2.ERROR_RECEIVED);
    }
}
