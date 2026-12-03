package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pz {
    public static final /* synthetic */ void a(Bitmap bitmap) {
        DalvikPurgeableDecoder.a.nativePinBitmap(bitmap);
    }

    private final void nativePinBitmap(Bitmap bitmap) {
        DalvikPurgeableDecoder.nativePinBitmap(bitmap);
    }
}
