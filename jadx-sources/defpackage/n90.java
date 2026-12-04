package defpackage;

import android.content.res.AssetManager;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import java.io.File;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract /* synthetic */ class n90 {
    public static /* bridge */ /* synthetic */ ColorStateListDrawable f(Drawable drawable) {
        return (ColorStateListDrawable) drawable;
    }

    public static /* synthetic */ Font.Builder g(AssetManager assetManager, String str) {
        return new Font.Builder(assetManager, str);
    }

    public static /* synthetic */ Font.Builder j(File file) {
        return new Font.Builder(file);
    }

    public static /* synthetic */ Font.Builder k(ByteBuffer byteBuffer) {
        return new Font.Builder(byteBuffer);
    }

    public static /* bridge */ /* synthetic */ Font m(Object obj) {
        return (Font) obj;
    }

    public static /* bridge */ /* synthetic */ Font w(Object obj) {
        return (Font) obj;
    }
}
