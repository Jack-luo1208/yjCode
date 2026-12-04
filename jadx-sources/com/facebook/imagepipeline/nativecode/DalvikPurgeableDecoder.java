package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import defpackage.bq1;
import defpackage.ed0;
import defpackage.j10;
import defpackage.pz;
import defpackage.qx1;
import defpackage.zk2;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder;", "Lqx1;", "OreoUtils", "pz", "imagepipeline-native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class DalvikPurgeableDecoder implements qx1 {
    public static final pz a = new pz();

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder$OreoUtils;", "", "imagepipeline-native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OreoUtils {
    }

    static {
        bq1.H("imagepipeline");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativePinBitmap(Bitmap bitmap);

    public abstract Bitmap b();

    @Override // defpackage.qx1
    public final j10 c(ed0 ed0Var, Bitmap.Config config) {
        ColorSpace colorSpace;
        ColorSpace.Named unused;
        ed0Var.getClass();
        config.getClass();
        int i = ed0Var.n;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            unused = ColorSpace.Named.SRGB;
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            colorSpace.getClass();
            options.inPreferredColorSpace = colorSpace;
        }
        j10 m = j10.m(ed0Var.h);
        m.getClass();
        try {
            Bitmap b = b();
            b.getClass();
            try {
                pz.a(b);
                throw null;
            } catch (Exception e) {
                b.recycle();
                zk2.B(e);
                throw null;
            }
        } catch (Throwable th) {
            m.close();
            throw th;
        }
    }

    @Override // defpackage.qx1
    public final j10 d(ed0 ed0Var, Bitmap.Config config, int i, ColorSpace colorSpace) {
        ColorSpace.Named unused;
        ed0Var.getClass();
        config.getClass();
        int i2 = ed0Var.n;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i2;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            if (colorSpace == null) {
                unused = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                colorSpace.getClass();
            }
            options.inPreferredColorSpace = colorSpace;
        }
        j10 m = j10.m(ed0Var.h);
        m.getClass();
        try {
            Bitmap e = e();
            e.getClass();
            try {
                pz.a(e);
                throw null;
            } catch (Exception e2) {
                e.recycle();
                zk2.B(e2);
                throw null;
            }
        } catch (Throwable th) {
            m.close();
            throw th;
        }
    }

    public abstract Bitmap e();
}
