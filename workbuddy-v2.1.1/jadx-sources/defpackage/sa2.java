package defpackage;

import android.graphics.BlendMode;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract /* synthetic */ class sa2 {
    public static /* synthetic */ void A() {
    }

    public static /* bridge */ /* synthetic */ BlendMode d(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ Typeface.CustomFallbackBuilder f(FontFamily fontFamily) {
        return new Typeface.CustomFallbackBuilder(fontFamily);
    }

    public static /* synthetic */ Font.Builder j(ByteBuffer byteBuffer) {
        return new Font.Builder(byteBuffer);
    }

    public static /* synthetic */ FontFamily.Builder l(Font font) {
        return new FontFamily.Builder(font);
    }

    public static /* synthetic */ void n() {
    }

    public static /* bridge */ /* synthetic */ boolean x(Object obj) {
        return obj instanceof BlendMode;
    }

    public static /* synthetic */ Typeface.CustomFallbackBuilder y(FontFamily fontFamily) {
        return new Typeface.CustomFallbackBuilder(fontFamily);
    }

    public static /* synthetic */ FontFamily.Builder z(Font font) {
        return new FontFamily.Builder(font);
    }
}
