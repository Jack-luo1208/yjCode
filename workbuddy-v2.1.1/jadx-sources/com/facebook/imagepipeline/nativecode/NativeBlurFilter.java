package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.bq1;
import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/NativeBlurFilter;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "iterations", "blurRadius", "", "nativeIterativeBoxBlur", "(Landroid/graphics/Bitmap;II)V", "native-filters_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NativeBlurFilter {
    static {
        bq1.H("native-filters");
    }

    public static final void a(int i, Bitmap bitmap) {
        if (i > 0) {
            nativeIterativeBoxBlur(bitmap, 2, i);
        } else {
            ya.i("Failed requirement.");
        }
    }

    private static final native void nativeIterativeBoxBlur(Bitmap bitmap, int iterations, int blurRadius);
}
