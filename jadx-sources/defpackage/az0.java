package defpackage;

import android.os.Bundle;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class az0 {
    public final String a;
    public final int b;
    public final int c;

    public az0(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final Bundle a() {
        return m83.e(new Pair("data", this.a), new Pair("size", m83.e(new Pair("width", Integer.valueOf(this.b)), new Pair("height", Integer.valueOf(this.c)))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az0)) {
            return false;
        }
        az0 az0Var = (az0) obj;
        return this.a.equals(az0Var.a) && this.b == az0Var.b && this.c == az0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + st2.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageResult(base64Image=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return st2.m(sb, this.c, ")");
    }
}
