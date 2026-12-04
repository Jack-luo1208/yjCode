package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class og0 {
    public final Object a;
    public final int b;

    public og0(int i, Object obj) {
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof og0)) {
            return false;
        }
        og0 og0Var = (og0) obj;
        return this.a == og0Var.a && this.b == og0Var.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * WorkletsWebSocket.MAX_16_BIT_LENGTH) + this.b;
    }
}
