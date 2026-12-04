package defpackage;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qu0 extends md1 implements jr0 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu0(int i, Object obj) {
        super(0);
        this.i = i;
        this.j = obj;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                try {
                    return (List) ((jr0) obj).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return zc0.h;
                }
            default:
                return bq1.z((ee3) obj);
        }
    }
}
