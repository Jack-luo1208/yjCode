package defpackage;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k10 extends kf implements hs {
    public static final /* synthetic */ int p = 0;
    public j10 k;
    public volatile Bitmap l;
    public final hz0 m;
    public final int n;
    public final int o;

    public k10(Bitmap bitmap, ri2 ri2Var, hz0 hz0Var) {
        this.l = bitmap;
        Bitmap bitmap2 = this.l;
        ri2Var.getClass();
        this.k = j10.K(bitmap2, ri2Var, j10.m);
        this.m = hz0Var;
        this.n = 0;
        this.o = 0;
    }

    public k10(j10 j10Var, hz0 hz0Var, int i, int i2) {
        j10 j = j10Var.j();
        j.getClass();
        this.k = j;
        this.l = (Bitmap) j.u();
        this.m = hz0Var;
        this.n = i;
        this.o = i2;
    }

    @Override // defpackage.hs, defpackage.iy0
    public final int a() {
        int i;
        if (this.n % 180 != 0 || (i = this.o) == 5 || i == 7) {
            Bitmap bitmap = this.l;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getWidth();
        }
        Bitmap bitmap2 = this.l;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getHeight();
    }

    @Override // defpackage.hs, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        j10 j10Var;
        synchronized (this) {
            j10Var = this.k;
            this.k = null;
            this.l = null;
        }
        if (j10Var != null) {
            j10Var.close();
        }
    }

    @Override // defpackage.hs, defpackage.iy0
    public final int d() {
        int i;
        if (this.n % 180 != 0 || (i = this.o) == 5 || i == 7) {
            Bitmap bitmap = this.l;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getHeight();
        }
        Bitmap bitmap2 = this.l;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getWidth();
    }

    @Override // defpackage.kf, defpackage.hs
    public final hz0 f() {
        return this.m;
    }

    public final void finalize() {
        if (isClosed()) {
            return;
        }
        wg0.v("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", k10.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.hs
    public final synchronized boolean isClosed() {
        return this.k == null;
    }

    @Override // defpackage.hs
    public final int z() {
        return BitmapUtil.getSizeInBytes(this.l);
    }
}
