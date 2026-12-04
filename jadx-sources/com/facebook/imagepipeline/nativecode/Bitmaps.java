package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.bq1;
import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0083 ¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/Bitmaps;", "", "Landroid/graphics/Bitmap;", "dest", "src", "", "copyBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "destStride", "srcStride", "rows", "nativeCopyBitmap", "(Landroid/graphics/Bitmap;ILandroid/graphics/Bitmap;II)V", "imagepipeline-native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Bitmaps {
    public static final /* synthetic */ int a = 0;

    static {
        bq1.H("imagepipeline");
    }

    public static final void copyBitmap(Bitmap dest, Bitmap src) {
        dest.getClass();
        src.getClass();
        if (src.getConfig() != dest.getConfig()) {
            ya.i("Failed requirement.");
            return;
        }
        if (!dest.isMutable()) {
            ya.i("Failed requirement.");
            return;
        }
        if (dest.getWidth() != src.getWidth()) {
            ya.i("Failed requirement.");
        } else if (dest.getHeight() == src.getHeight()) {
            nativeCopyBitmap(dest, dest.getRowBytes(), src, src.getRowBytes(), dest.getHeight());
        } else {
            ya.i("Failed requirement.");
        }
    }

    private static final native void nativeCopyBitmap(Bitmap dest, int destStride, Bitmap src, int srcStride, int rows);
}
