package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rd3 extends xd3 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd3(qa2 qa2Var, String str, Method method, int i) {
        super(qa2Var, str, method);
        this.e = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd3(ra2 ra2Var, String str, Method method, int i, int i2) {
        super(ra2Var, str, method, i);
        this.e = i2;
    }

    @Override // defpackage.xd3
    public final Object a(Object obj, Context context) {
        switch (this.e) {
            case 0:
                return (ReadableArray) obj;
            case 1:
                if (obj != null) {
                    return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
                }
                return null;
            case 2:
                if (obj != null) {
                    return ColorPropConverter.getColor(obj, context);
                }
                return null;
            case 3:
                if (obj != null) {
                    return Float.valueOf(obj instanceof Double ? (float) ((Number) obj).doubleValue() : ((Float) obj).floatValue());
                }
                return null;
            case 4:
                if (obj != null) {
                    return Integer.valueOf(obj instanceof Double ? (int) ((Number) obj).doubleValue() : ((Integer) obj).intValue());
                }
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                return obj instanceof Dynamic ? (Dynamic) obj : new DynamicFromObject(obj);
            case BinaryTag.LIST /* 6 */:
                return (ReadableMap) obj;
            default:
                return (String) obj;
        }
    }
}
