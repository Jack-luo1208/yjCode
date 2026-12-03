package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dy0 {
    public static final dy0 c;
    public final Bitmap.Config a;
    public final Bitmap.Config b;

    static {
        jp0 jp0Var = new jp0(5, false);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        jp0Var.i = config;
        jp0Var.j = config;
        c = new dy0(jp0Var);
    }

    public dy0(jp0 jp0Var) {
        this.a = (Bitmap.Config) jp0Var.i;
        this.b = (Bitmap.Config) jp0Var.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dy0.class != obj.getClass()) {
            return false;
        }
        dy0 dy0Var = (dy0) obj;
        return this.a == dy0Var.a && this.b == dy0Var.b;
    }

    public final int hashCode() {
        int ordinal = (this.a.ordinal() - 552645669) * 31;
        Bitmap.Config config = this.b;
        return (ordinal + (config != null ? config.ordinal() : 0)) * 923521;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDecodeOptions{");
        rz Q = wu1.Q(this);
        Q.m(100, "minDecodeIntervalMs");
        Q.m(Integer.MAX_VALUE, "maxDimensionPx");
        Q.n("decodePreviewFrame", false);
        Q.n("useLastFrameForPreview", false);
        Q.n("useEncodedImageForPreview", false);
        Q.n("decodeAllFrames", false);
        Q.n("forceStaticImage", false);
        Q.o("bitmapConfigName", this.a.name());
        Q.o("animatedBitmapConfigName", this.b.name());
        Q.o("customImageDecoder", null);
        Q.o("bitmapTransformation", null);
        Q.o("intermediateImageBitmapTransformation", null);
        Q.o("colorSpace", null);
        return st2.o(sb, Q.toString(), "}");
    }
}
