package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bz0 {
    public final String a;
    public final cy0 b;
    public final Uri c;
    public final double d;
    public boolean e;

    public bz0(Context context, String str, double d, double d2, cy0 cy0Var) {
        Uri a;
        cy0Var.getClass();
        this.a = str;
        this.b = cy0Var;
        try {
            a = Uri.parse(str);
            if (a.getScheme() == null) {
                a = a(context);
            }
        } catch (NullPointerException unused) {
            a = a(context);
        }
        this.c = a;
        this.d = d * d2;
    }

    public /* synthetic */ bz0(Context context, String str, cy0 cy0Var, int i) {
        this(context, str, 0.0d, 0.0d, (i & 16) != 0 ? cy0.h : cy0Var);
    }

    public final Uri a(Context context) {
        this.e = true;
        int b = ni2.b(context, this.a);
        if (b > 0) {
            Uri build = new Uri.Builder().scheme("res").path(String.valueOf(b)).build();
            build.getClass();
            return build;
        }
        Uri uri = Uri.EMPTY;
        uri.getClass();
        return uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !bz0.class.equals(obj.getClass())) {
            return false;
        }
        bz0 bz0Var = (bz0) obj;
        return Double.compare(bz0Var.d, this.d) == 0 && this.e == bz0Var.e && a21.h(this.c, bz0Var.c) && a21.h(this.a, bz0Var.a) && this.b == bz0Var.b;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.a, Double.valueOf(this.d), Boolean.valueOf(this.e), this.b);
    }
}
