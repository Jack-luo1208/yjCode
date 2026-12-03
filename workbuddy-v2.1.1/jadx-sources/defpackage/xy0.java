package defpackage;

import android.net.Uri;
import android.os.Build;
import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class xy0 {
    public final vy0 a;
    public final Uri b;
    public final int c;
    public File d;
    public final boolean e;
    public final boolean f;
    public final dy0 g;
    public final ki2 h;
    public final ak2 i;
    public final ql j;
    public final hz1 k;
    public final wy0 l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final py1 p;
    public final h90 q;
    public final Boolean r;

    public xy0(yy0 yy0Var) {
        this.a = yy0Var.g;
        Uri uri = yy0Var.a;
        this.b = uri;
        int i = -1;
        if (uri != null) {
            if (ha3.c(uri)) {
                i = 0;
            } else if (uri.getPath() != null && "file".equals(ha3.b(uri))) {
                String a = gl1.a(uri.getPath());
                i = a != null ? gy2.D0(a, "video/", false) : false ? 2 : 3;
            } else if ("content".equals(ha3.b(uri))) {
                i = 4;
            } else if ("asset".equals(ha3.b(uri))) {
                i = 5;
            } else if ("res".equals(ha3.b(uri))) {
                i = 6;
            } else if ("data".equals(ha3.b(uri))) {
                i = 7;
            } else if ("android.resource".equals(ha3.b(uri))) {
                i = 8;
            }
        }
        this.c = i;
        this.e = yy0Var.h;
        this.f = yy0Var.i;
        this.g = yy0Var.f;
        this.h = yy0Var.d;
        ak2 ak2Var = yy0Var.e;
        this.i = ak2Var == null ? ak2.b : ak2Var;
        this.j = yy0Var.l;
        this.k = yy0Var.j;
        this.l = yy0Var.b;
        boolean z = (yy0Var.c & 48) == 0 && (ha3.c(yy0Var.a) || yy0.c(yy0Var.a));
        this.n = z;
        int i2 = yy0Var.c;
        this.m = !z ? i2 | 48 : i2;
        this.o = (i2 & 15) == 0;
        this.p = yy0Var.k;
        this.q = yy0Var.m;
        this.r = yy0Var.n;
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 29 && this.f;
    }

    public final synchronized File b() {
        try {
            if (this.d == null) {
                this.b.getPath().getClass();
                this.d = new File(this.b.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public final boolean c(int i) {
        return (this.m & i) == 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xy0)) {
            return false;
        }
        xy0 xy0Var = (xy0) obj;
        if (this.n != xy0Var.n || this.o != xy0Var.o || !wu1.s(this.b, xy0Var.b) || !wu1.s(this.a, xy0Var.a)) {
            return false;
        }
        if (!wu1.s(null, null) || !wu1.s(null, null) || !wu1.s(this.d, xy0Var.d) || !wu1.s(this.j, xy0Var.j) || !wu1.s(this.g, xy0Var.g) || !wu1.s(this.h, xy0Var.h) || !wu1.s(this.k, xy0Var.k) || !wu1.s(this.l, xy0Var.l) || !wu1.s(Integer.valueOf(this.m), Integer.valueOf(xy0Var.m)) || !wu1.s(null, null) || !wu1.s(null, null) || !wu1.s(this.q, xy0Var.q) || !wu1.s(this.i, xy0Var.i) || this.f != xy0Var.f || this.r != xy0Var.r) {
            return false;
        }
        py1 py1Var = this.p;
        gm b = py1Var != null ? py1Var.b() : null;
        py1 py1Var2 = xy0Var.p;
        return wu1.s(b, py1Var2 != null ? py1Var2.b() : null);
    }

    public final int hashCode() {
        py1 py1Var = this.p;
        return ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(ij.l(0, this.a), this.b), Boolean.FALSE), this.j), this.k), this.l), Integer.valueOf(this.m)), Boolean.valueOf(this.n)), Boolean.valueOf(this.o)), this.g), null), this.h), this.i), py1Var != null ? py1Var.b() : null), null), this.q), null), 0), Boolean.valueOf(this.f)), this.r);
    }

    public final String toString() {
        rz Q = wu1.Q(this);
        Q.o("uri", this.b);
        Q.o("cacheChoice", this.a);
        Q.o("decodeOptions", this.g);
        Q.o("postprocessor", this.p);
        Q.o("priority", this.k);
        Q.o("resizeOptions", this.h);
        Q.o("rotationOptions", this.i);
        Q.o("bytesRange", this.j);
        Q.o("resizingAllowedOverride", null);
        Q.o("downsampleOverride", this.q);
        Q.n("progressiveRenderingEnabled", this.e);
        Q.n("localThumbnailPreviewsEnabled", false);
        Q.n("loadThumbnailOnly", this.f);
        Q.o("lowestPermittedRequestLevel", this.l);
        Q.m(this.m, "cachesDisabled");
        Q.n("isDiskCacheEnabled", this.n);
        Q.n("isMemoryCacheEnabled", this.o);
        Q.o("decodePrefetches", null);
        Q.o("customCacheKey", null);
        Q.m(0, "delayMs");
        Q.o("isFirstFrameThumbnailEnabled", this.r);
        return Q.toString();
    }
}
