package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Insets;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class lb {
    public static RenderEffect a(ColorMatrix colorMatrix, RenderEffect renderEffect) {
        RenderEffect createColorFilterEffect;
        RenderEffect createColorFilterEffect2;
        if (renderEffect == null) {
            createColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            createColorFilterEffect2.getClass();
            return createColorFilterEffect2;
        }
        createColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), renderEffect);
        createColorFilterEffect.getClass();
        return createColorFilterEffect;
    }

    public static ColorMatrix b(float f) {
        float f2 = ((-(f / 2.0f)) + 0.5f) * 255.0f;
        return new ColorMatrix(new float[]{f, 0.0f, 0.0f, 0.0f, f2, 0.0f, f, 0.0f, 0.0f, f2, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix c(float f) {
        float f2 = 1.0f - f;
        float f3 = 0.7152f - (f2 * 0.7152f);
        float f4 = 0.0722f - (f2 * 0.0722f);
        float f5 = 0.2126f - (f2 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f2) + 0.2126f, f3, f4, 0.0f, 0.0f, f5, (0.2848f * f2) + 0.7152f, f4, 0.0f, 0.0f, f5, f3, (f2 * 0.9278f) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix d(float f) {
        double radians = Math.toRadians(f);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        float f2 = 0.715f - (cos * 0.715f);
        float f3 = sin * 0.715f;
        float f4 = 0.072f - (cos * 0.072f);
        float f5 = 0.213f - (cos * 0.213f);
        return new ColorMatrix(new float[]{((cos * 0.787f) + 0.213f) - (sin * 0.213f), f2 - f3, (sin * 0.928f) + f4, 0.0f, 0.0f, (0.143f * sin) + f5, (0.14f * sin) + (0.285f * cos) + 0.715f, f4 - (0.283f * sin), 0.0f, 0.0f, f5 - (0.787f * sin), f2 + f3, (sin * 0.072f) + (cos * 0.928f) + 0.072f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix e(float f) {
        float f2 = 1.0f - (2.0f * f);
        float f3 = f * 255.0f;
        return new ColorMatrix(new float[]{f2, 0.0f, 0.0f, 0.0f, f3, 0.0f, f2, 0.0f, 0.0f, f3, 0.0f, 0.0f, f2, 0.0f, f3, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix f(float f) {
        float f2 = 1.0f - f;
        return new ColorMatrix(new float[]{(0.607f * f2) + 0.393f, 0.769f - (f2 * 0.769f), 0.189f - (f2 * 0.189f), 0.0f, 0.0f, 0.349f - (f2 * 0.349f), (0.314f * f2) + 0.686f, 0.168f - (f2 * 0.168f), 0.0f, 0.0f, 0.272f - (f2 * 0.272f), 0.534f - (f2 * 0.534f), (f2 * 0.869f) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static String g(Context context) {
        return context.getOpPackageName();
    }

    public static Insets h(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static final RenderEffect i(ReadableArray readableArray) {
        RenderEffect createOffsetEffect;
        RenderEffect createOffsetEffect2;
        RenderEffect renderEffect;
        RenderEffect renderEffect2;
        RenderEffect createColorFilterEffect;
        RenderEffect createBlurEffect;
        Shader.TileMode unused;
        Shader.TileMode unused2;
        Shader.TileMode unused3;
        if (readableArray == null) {
            return null;
        }
        int size = readableArray.size();
        RenderEffect renderEffect3 = null;
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map == null) {
                w82.r("Required value was null.");
                return null;
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            switch (key.hashCode()) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value = next.getValue();
                        value.getClass();
                        float doubleValue = (float) ((Double) value).doubleValue();
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(doubleValue);
                        renderEffect3 = a(colorMatrix, renderEffect3);
                    }
                case -1267206133:
                    if (!key.equals("opacity")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value2 = next.getValue();
                        value2.getClass();
                        float doubleValue2 = (float) ((Double) value2).doubleValue();
                        ColorMatrix colorMatrix2 = new ColorMatrix();
                        colorMatrix2.setScale(1.0f, 1.0f, 1.0f, doubleValue2);
                        renderEffect3 = a(colorMatrix2, renderEffect3);
                    }
                case -1183703082:
                    if (!key.equals("invert")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value3 = next.getValue();
                        value3.getClass();
                        renderEffect3 = a(e((float) ((Double) value3).doubleValue()), renderEffect3);
                    }
                case -905411385:
                    if (!key.equals("grayscale")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value4 = next.getValue();
                        value4.getClass();
                        renderEffect3 = a(c((float) ((Double) value4).doubleValue()), renderEffect3);
                    }
                case -566947070:
                    if (!key.equals("contrast")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value5 = next.getValue();
                        value5.getClass();
                        renderEffect3 = a(b((float) ((Double) value5).doubleValue()), renderEffect3);
                    }
                case 3027047:
                    if (!key.equals("blur")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value6 = next.getValue();
                        value6.getClass();
                        float doubleValue3 = (float) ((Double) value6).doubleValue();
                        if (doubleValue3 <= 0.5d) {
                            renderEffect3 = null;
                        } else {
                            float c0 = jo0.c0(doubleValue3);
                            r10 = c0 > 0.5f ? (c0 - 0.5f) / 0.57735f : 0.0f;
                            if (renderEffect3 == null) {
                                unused2 = Shader.TileMode.DECAL;
                                renderEffect3 = RenderEffect.createBlurEffect(r10, r10, Shader.TileMode.DECAL);
                            } else {
                                unused3 = Shader.TileMode.DECAL;
                                renderEffect3 = RenderEffect.createBlurEffect(r10, r10, renderEffect3, Shader.TileMode.DECAL);
                            }
                        }
                    }
                case 109324790:
                    if (!key.equals("sepia")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value7 = next.getValue();
                        value7.getClass();
                        renderEffect3 = a(f((float) ((Double) value7).doubleValue()), renderEffect3);
                    }
                case 648162385:
                    if (!key.equals("brightness")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value8 = next.getValue();
                        value8.getClass();
                        float doubleValue4 = (float) ((Double) value8).doubleValue();
                        ColorMatrix colorMatrix3 = new ColorMatrix();
                        colorMatrix3.setScale(doubleValue4, doubleValue4, doubleValue4, 1.0f);
                        renderEffect3 = a(colorMatrix3, renderEffect3);
                    }
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value9 = next.getValue();
                        value9.getClass();
                        renderEffect3 = a(d((float) ((Double) value9).doubleValue()), renderEffect3);
                    }
                case 906978543:
                    if (!key.equals("dropShadow")) {
                        ya.i("Invalid filter name: ".concat(key));
                        break;
                    } else {
                        Object value10 = next.getValue();
                        value10.getClass();
                        ReadableMap readableMap = (ReadableMap) value10;
                        float c02 = jo0.c0((float) readableMap.getDouble("offsetX"));
                        float c03 = jo0.c0((float) readableMap.getDouble("offsetY"));
                        int i2 = readableMap.hasKey("color") ? readableMap.getInt("color") : -16777216;
                        if (readableMap.hasKey("standardDeviation")) {
                            float c04 = jo0.c0((float) readableMap.getDouble("standardDeviation"));
                            if (c04 > 0.5f) {
                                r10 = (c04 - 0.5f) / 0.57735f;
                            }
                        }
                        if (renderEffect3 == null) {
                            renderEffect2 = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                            renderEffect2.getClass();
                            renderEffect = RenderEffect.createOffsetEffect(c02, c03);
                            renderEffect.getClass();
                        } else {
                            createOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f, renderEffect3);
                            createOffsetEffect.getClass();
                            createOffsetEffect2 = RenderEffect.createOffsetEffect(c02, c03, renderEffect3);
                            createOffsetEffect2.getClass();
                            renderEffect = createOffsetEffect2;
                            renderEffect2 = createOffsetEffect;
                        }
                        createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i2, BlendMode.SRC_IN), renderEffect);
                        createColorFilterEffect.getClass();
                        unused = Shader.TileMode.DECAL;
                        createBlurEffect = RenderEffect.createBlurEffect(r10, r10, createColorFilterEffect, Shader.TileMode.DECAL);
                        createBlurEffect.getClass();
                        BlendMode blendMode = BlendMode.SRC_OVER;
                        renderEffect3 = RenderEffect.createBlendModeEffect(createBlurEffect, renderEffect2, BlendMode.SRC_OVER);
                        renderEffect3.getClass();
                    }
                default:
                    ya.i("Invalid filter name: ".concat(key));
                    break;
            }
            return null;
        }
        return renderEffect3;
    }

    public static void j(Resources.Theme theme) {
        theme.rebase();
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }
}
