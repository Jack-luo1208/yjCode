package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ks2 extends ea3 implements ms2, e63 {
    @Override // defpackage.ea3
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public abstract ks2 n0(boolean z);

    @Override // defpackage.ea3
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public abstract ks2 p0(f63 f63Var);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", m40.e.x((l6) it.next(), null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(h0());
        if (!d0().isEmpty()) {
            us.n0(d0(), sb, ", ", "<", ">", null, WorkletsWebSocket.RSV_BITS);
        }
        if (k0()) {
            sb.append("?");
        }
        return sb.toString();
    }
}
