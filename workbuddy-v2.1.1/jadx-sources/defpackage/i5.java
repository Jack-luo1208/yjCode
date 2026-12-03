package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i5 implements gm {
    public final w5 a;
    public final int b;

    public i5(w5 w5Var, int i) {
        this.a = w5Var;
        this.b = i;
    }

    @Override // defpackage.gm
    public final boolean a() {
        return false;
    }

    @Override // defpackage.gm
    public final boolean b(Uri uri) {
        return this.a.b(uri);
    }

    @Override // defpackage.gm
    public final String c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i5)) {
            return false;
        }
        i5 i5Var = (i5) obj;
        return this.b == i5Var.b && this.a.equals(i5Var.a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 1013) + this.b;
    }

    public final String toString() {
        rz Q = wu1.Q(this);
        Q.o("imageCacheKey", this.a);
        Q.m(this.b, "frameIndex");
        return Q.toString();
    }
}
