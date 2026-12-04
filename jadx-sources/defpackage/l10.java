package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l10 extends i10 {
    public Drawable k;
    public boolean l;

    @Override // defpackage.hs, defpackage.iy0
    public final int a() {
        Drawable drawable = this.k;
        if (drawable == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(drawable.getIntrinsicHeight());
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.hs, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k = null;
        this.l = true;
    }

    @Override // defpackage.hs, defpackage.iy0
    public final int d() {
        Drawable drawable = this.k;
        if (drawable == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.hs
    public final boolean isClosed() {
        return this.l;
    }

    @Override // defpackage.hs
    public final int z() {
        return a() * d() * 4;
    }
}
