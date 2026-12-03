package defpackage;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yy0 {
    public static final HashSet o = new HashSet();
    public Uri a;
    public wy0 b;
    public int c;
    public ki2 d;
    public ak2 e;
    public dy0 f;
    public vy0 g;
    public boolean h;
    public boolean i;
    public hz1 j;
    public py1 k;
    public ql l;
    public h90 m;
    public Boolean n;

    public static yy0 b(xy0 xy0Var) {
        yy0 d = d(xy0Var.b);
        d.f = xy0Var.g;
        d.l = xy0Var.j;
        d.g = xy0Var.a;
        d.i = xy0Var.a();
        d.b = xy0Var.l;
        d.c = xy0Var.m;
        d.k = xy0Var.p;
        d.h = xy0Var.e;
        d.j = xy0Var.k;
        d.d = xy0Var.h;
        d.e = xy0Var.i;
        d.m = xy0Var.q;
        d.n = xy0Var.r;
        return d;
    }

    public static boolean c(Uri uri) {
        HashSet hashSet = o;
        if (hashSet == null || uri == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(uri.getScheme())) {
                return true;
            }
        }
        return false;
    }

    public static yy0 d(Uri uri) {
        yy0 yy0Var = new yy0();
        yy0Var.a = null;
        yy0Var.b = wy0.FULL_FETCH;
        yy0Var.c = 0;
        yy0Var.d = null;
        yy0Var.e = null;
        yy0Var.f = dy0.c;
        yy0Var.g = vy0.i;
        yy0Var.h = false;
        yy0Var.i = false;
        yy0Var.j = hz1.k;
        yy0Var.k = null;
        yy0Var.l = null;
        yy0Var.m = null;
        yy0Var.n = Boolean.FALSE;
        uri.getClass();
        yy0Var.a = uri;
        return yy0Var;
    }

    public final xy0 a() {
        Uri uri = this.a;
        if (uri == null) {
            throw new qf("Source must be set!");
        }
        if ("res".equals(ha3.b(uri))) {
            if (!this.a.isAbsolute()) {
                throw new qf("Resource URI path must be absolute.");
            }
            if (this.a.getPath().isEmpty()) {
                throw new qf("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new qf("Resource URI path must be a resource id.");
            }
        }
        if (!"asset".equals(ha3.b(this.a)) || this.a.isAbsolute()) {
            return new xy0(this);
        }
        throw new qf("Asset URI path must be absolute.");
    }
}
