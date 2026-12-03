package com.facebook.react.bridge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.TypedValue;
import defpackage.a21;
import defpackage.gy2;
import defpackage.ui2;
import defpackage.us;
import defpackage.w82;
import defpackage.wg0;
import defpackage.ws;
import defpackage.y01;
import defpackage.yx2;
import defpackage.z01;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J!\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J!\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0013J\"\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000fH\u0007J!\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/bridge/ColorPropConverter;", "", "<init>", "()V", "supportWideGamut", "", "JSON_KEY", "", "PREFIX_RESOURCE", "PREFIX_ATTR", "PACKAGE_DELIMITER", "PATH_DELIMITER", "ATTR", "ATTR_SEGMENT", "getColorInteger", "", "value", "context", "Landroid/content/Context;", "(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;", "getColorInstance", "Landroid/graphics/Color;", "getColor", "defaultInt", "resolveResourcePath", "resourcePath", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "resolveResource", "resolveThemeAttribute", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ColorPropConverter {
    private static final String ATTR = "attr";
    private static final String ATTR_SEGMENT = "attr/";
    public static final ColorPropConverter INSTANCE = new ColorPropConverter();
    private static final String JSON_KEY = "resource_paths";
    private static final String PACKAGE_DELIMITER = ":";
    private static final String PATH_DELIMITER = "/";
    private static final String PREFIX_ATTR = "?";
    private static final String PREFIX_RESOURCE = "@";

    private ColorPropConverter() {
    }

    public static final int getColor(Object value, Context context, int defaultInt) {
        context.getClass();
        try {
            Integer color = getColor(value, context);
            return color != null ? color.intValue() : defaultInt;
        } catch (JSApplicationCausedNativeException e) {
            wg0.p(e, "Error converting ColorValue", new Object[0]);
            return defaultInt;
        }
    }

    public static final Integer getColor(Object value, Context context) {
        Color colorInstance;
        int argb;
        context.getClass();
        try {
            if (INSTANCE.supportWideGamut() && (colorInstance = getColorInstance(value, context)) != null) {
                argb = colorInstance.toArgb();
                return Integer.valueOf(argb);
            }
        } catch (JSApplicationCausedNativeException e) {
            wg0.p(e, "Error extracting color from WideGamut", new Object[0]);
        }
        return INSTANCE.getColorInteger(value, context);
    }

    public static final Color getColorInstance(Object value, Context context) {
        Color valueOf;
        ColorSpace colorSpace;
        long pack;
        Color valueOf2;
        Color valueOf3;
        context.getClass();
        if (value == null) {
            return null;
        }
        ColorPropConverter colorPropConverter = INSTANCE;
        if (colorPropConverter.supportWideGamut() && (value instanceof Double)) {
            valueOf3 = Color.valueOf((int) ((Number) value).doubleValue());
            return valueOf3;
        }
        if (!(value instanceof ReadableMap)) {
            throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
        }
        if (colorPropConverter.supportWideGamut()) {
            ReadableMap readableMap = (ReadableMap) value;
            if (readableMap.hasKey("space")) {
                colorSpace = ColorSpace.get(a21.h(readableMap.getString("space"), "display-p3") ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                colorSpace.getClass();
                pack = Color.pack((float) readableMap.getDouble("r"), (float) readableMap.getDouble("g"), (float) readableMap.getDouble("b"), (float) readableMap.getDouble("a"), colorSpace);
                valueOf2 = Color.valueOf(pack);
                return valueOf2;
            }
        }
        ReadableArray array = ((ReadableMap) value).getArray(JSON_KEY);
        if (array == null) {
            throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
        }
        int size = array.size();
        for (int i = 0; i < size; i++) {
            Integer resolveResourcePath = resolveResourcePath(context, array.getString(i));
            if (INSTANCE.supportWideGamut() && resolveResourcePath != null) {
                valueOf = Color.valueOf(resolveResourcePath.intValue());
                return valueOf;
            }
        }
        z01 d0 = a21.d0(0, array.size());
        ArrayList arrayList = new ArrayList(ws.T(d0));
        Iterator it = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                wg0.t("ReactNative", "ColorValue: Failed to resolve resource paths: ".concat(us.o0(arrayList, ", ", null, null, null, 62)));
                throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
            }
            arrayList.add(array.getString(y01Var.nextInt()));
        }
    }

    private final Integer getColorInteger(Object value, Context context) {
        if (value == null) {
            return null;
        }
        if (value instanceof Double) {
            return Integer.valueOf((int) ((Number) value).doubleValue());
        }
        if (context == null) {
            w82.r("Required value was null.");
            return null;
        }
        if (!(value instanceof ReadableMap)) {
            throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
        }
        ReadableMap readableMap = (ReadableMap) value;
        if (readableMap.hasKey("space")) {
            return Integer.valueOf(Color.argb((int) (((float) readableMap.getDouble("a")) * 255.0f), (int) (((float) readableMap.getDouble("r")) * 255.0f), (int) (((float) readableMap.getDouble("g")) * 255.0f), (int) (((float) readableMap.getDouble("b")) * 255.0f)));
        }
        ReadableArray array = readableMap.getArray(JSON_KEY);
        if (array == null) {
            throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
        }
        int size = array.size();
        for (int i = 0; i < size; i++) {
            Integer resolveResourcePath = resolveResourcePath(context, array.getString(i));
            if (resolveResourcePath != null) {
                return resolveResourcePath;
            }
        }
        z01 d0 = a21.d0(0, array.size());
        ArrayList arrayList = new ArrayList(ws.T(d0));
        Iterator it = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                wg0.t("ReactNative", "ColorValue: Failed to resolve resource paths: ".concat(us.o0(arrayList, ", ", null, null, null, 62)));
                throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
            }
            arrayList.add(array.getString(y01Var.nextInt()));
        }
    }

    private final int resolveResource(Context context, String resourcePath) {
        List X0 = yx2.X0(resourcePath, new String[]{PACKAGE_DELIMITER});
        String packageName = context.getPackageName();
        if (X0.size() > 1) {
            packageName = (String) X0.get(0);
            resourcePath = (String) X0.get(1);
        }
        List X02 = yx2.X0(resourcePath, new String[]{PATH_DELIMITER});
        String str = (String) X02.get(0);
        int identifier = context.getResources().getIdentifier((String) X02.get(1), str, packageName);
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = ui2.a;
        return resources.getColor(identifier, theme);
    }

    public static final Integer resolveResourcePath(Context context, String resourcePath) {
        context.getClass();
        if (resourcePath == null || resourcePath.length() == 0) {
            return null;
        }
        boolean D0 = gy2.D0(resourcePath, PREFIX_RESOURCE, false);
        boolean D02 = gy2.D0(resourcePath, PREFIX_ATTR, false);
        String substring = resourcePath.substring(1);
        try {
            if (D0) {
                return Integer.valueOf(INSTANCE.resolveResource(context, substring));
            }
            if (D02) {
                return Integer.valueOf(INSTANCE.resolveThemeAttribute(context, substring));
            }
            return null;
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    private final int resolveThemeAttribute(Context context, String resourcePath) {
        String B0 = gy2.B0(resourcePath, ATTR_SEGMENT, "");
        List X0 = yx2.X0(B0, new String[]{PACKAGE_DELIMITER});
        String packageName = context.getPackageName();
        if (X0.size() > 1) {
            packageName = (String) X0.get(0);
            B0 = (String) X0.get(1);
        }
        int identifier = context.getResources().getIdentifier(B0, ATTR, packageName);
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(B0, ATTR, "android");
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(identifier, typedValue, true)) {
            return typedValue.data;
        }
        throw new Resources.NotFoundException();
    }

    private final boolean supportWideGamut() {
        return Build.VERSION.SDK_INT >= 26;
    }
}
