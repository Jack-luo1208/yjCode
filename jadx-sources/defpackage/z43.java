package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z43 extends l5 {
    public final yp1 e;
    public final List f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, x43, y43] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, w43, y43] */
    public z43(ReadableMap readableMap, yp1 yp1Var) {
        List list;
        ?? x43Var;
        this.e = yp1Var;
        ReadableArray array = readableMap.getArray("transforms");
        if (array == null) {
            list = zc0.h;
        } else {
            int size = array.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                ReadableMap map = array.getMap(i);
                if (map == null) {
                    w82.r("Required value was null.");
                    throw null;
                }
                String string = map.getString("property");
                if (a21.h(map.getString("type"), "animated")) {
                    x43Var = new w43();
                    x43Var.a = string;
                    x43Var.b = map.getInt("nodeTag");
                } else {
                    x43Var = new x43();
                    x43Var.a = string;
                    x43Var.b = map.getDouble("value");
                }
                arrayList.add(x43Var);
            }
            list = arrayList;
        }
        this.f = list;
    }

    @Override // defpackage.l5
    public final String c() {
        return "TransformAnimatedNode[" + this.d + "]: transformConfigs: " + this.f;
    }
}
