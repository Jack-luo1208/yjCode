package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.DynamicFromMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.swmansion.reanimated.pseudoSelectors.TouchHoverCoordinator;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class pt implements Function2 {
    public final /* synthetic */ int h;

    public /* synthetic */ pt(int i) {
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        qt qtVar;
        Path path;
        Path path2;
        StandardCopyOption standardCopyOption;
        ReadableMap asMap$lambda$6;
        int asInt$lambda$3;
        boolean asBoolean$lambda$1;
        String asString$lambda$4;
        ReadableType _get_type_$lambda$7;
        ReadableArray asArray$lambda$5;
        boolean _get_isNull_$lambda$0;
        double asDouble$lambda$2;
        Object obj3;
        Unit _init_$lambda$0;
        switch (this.h) {
            case 0:
                String str = (String) obj;
                tx txVar = (tx) obj2;
                str.getClass();
                txVar.getClass();
                if (str.length() == 0) {
                    return txVar.toString();
                }
                return str + ", " + txVar;
            case 1:
                vx vxVar = (vx) obj;
                tx txVar2 = (tx) obj2;
                vxVar.getClass();
                txVar2.getClass();
                vx minusKey = vxVar.minusKey(txVar2.getKey());
                xc0 xc0Var = xc0.h;
                if (minusKey == xc0Var) {
                    return txVar2;
                }
                is1 is1Var = is1.l;
                xx xxVar = (xx) minusKey.get(is1Var);
                if (xxVar == null) {
                    qtVar = new qt(minusKey, txVar2);
                } else {
                    vx minusKey2 = minusKey.minusKey(is1Var);
                    if (minusKey2 == xc0Var) {
                        return new qt(txVar2, xxVar);
                    }
                    qtVar = new qt(new qt(minusKey2, txVar2), xxVar);
                }
                return qtVar;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                obj3 = bool;
                break;
            case 3:
                return ((vx) obj).plus((tx) obj2);
            case 4:
                return ((vx) obj).plus((tx) obj2);
            case BinaryTag.DOUBLE /* 5 */:
                n93 n93Var = (n93) obj;
                n93 n93Var2 = (n93) obj2;
                n93Var.getClass();
                n93Var2.getClass();
                path = ((o31) n93Var).toPath();
                path.getClass();
                path2 = ((o31) n93Var2).toPath();
                path2.getClass();
                standardCopyOption = StandardCopyOption.REPLACE_EXISTING;
                Files.copy(path, path2, standardCopyOption);
                return Unit.INSTANCE;
            case BinaryTag.LIST /* 6 */:
                asMap$lambda$6 = DynamicFromMap.asMap$lambda$6((ReadableMap) obj, (String) obj2);
                return asMap$lambda$6;
            case BinaryTag.MAP /* 7 */:
                asInt$lambda$3 = DynamicFromMap.asInt$lambda$3((ReadableMap) obj, (String) obj2);
                return Integer.valueOf(asInt$lambda$3);
            case 8:
                asBoolean$lambda$1 = DynamicFromMap.asBoolean$lambda$1((ReadableMap) obj, (String) obj2);
                return Boolean.valueOf(asBoolean$lambda$1);
            case 9:
                asString$lambda$4 = DynamicFromMap.asString$lambda$4((ReadableMap) obj, (String) obj2);
                return asString$lambda$4;
            case 10:
                _get_type_$lambda$7 = DynamicFromMap._get_type_$lambda$7((ReadableMap) obj, (String) obj2);
                return _get_type_$lambda$7;
            case 11:
                asArray$lambda$5 = DynamicFromMap.asArray$lambda$5((ReadableMap) obj, (String) obj2);
                return asArray$lambda$5;
            case 12:
                _get_isNull_$lambda$0 = DynamicFromMap._get_isNull_$lambda$0((ReadableMap) obj, (String) obj2);
                return Boolean.valueOf(_get_isNull_$lambda$0);
            case 13:
                asDouble$lambda$2 = DynamicFromMap.asDouble$lambda$2((ReadableMap) obj, (String) obj2);
                return Double.valueOf(asDouble$lambda$2);
            case 14:
                return Integer.valueOf(Long.signum(((d41) obj).b - ((d41) obj2).b));
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                View view = (View) obj;
                wh3 wh3Var = (wh3) obj2;
                view.getClass();
                wh3Var.getClass();
                m01 h = wh3Var.a.h(647);
                h.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.getClass();
                ((FrameLayout.LayoutParams) layoutParams).setMargins(h.a, h.b, h.c, h.d);
                return wh3.b;
            case 16:
                return obj;
            case 17:
                if (obj == null) {
                    return null;
                }
                ya.a();
                return null;
            case 18:
                obj3 = (a33) obj;
                break;
            default:
                _init_$lambda$0 = TouchHoverCoordinator._init_$lambda$0((ViewGroup) obj, (MotionEvent) obj2);
                return _init_$lambda$0;
        }
        return obj3;
    }
}
