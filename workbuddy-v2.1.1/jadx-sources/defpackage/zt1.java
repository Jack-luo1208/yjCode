package defpackage;

import android.content.Intent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zt1 {
    public final int a;
    public final int b;
    public final Intent c;

    public zt1(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt1)) {
            return false;
        }
        zt1 zt1Var = (zt1) obj;
        return this.a == zt1Var.a && this.b == zt1Var.b && a21.h(this.c, zt1Var.c);
    }

    public final int hashCode() {
        int b = st2.b(this.b, Integer.hashCode(this.a) * 31, 31);
        Intent intent = this.c;
        return b + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder p = st2.p("OnActivityResultPayload(requestCode=", this.a, ", resultCode=", this.b, ", data=");
        p.append(this.c);
        p.append(")");
        return p.toString();
    }
}
