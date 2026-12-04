package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hy2 extends l5 {
    public final yp1 e;
    public final qj1 f;

    public hy2(ReadableMap readableMap, yp1 yp1Var) {
        this.e = yp1Var;
        ReadableMap map = readableMap.getMap("style");
        ReadableMapKeySetIterator keySetIterator = map != null ? map.keySetIterator() : null;
        qj1 qj1Var = new qj1();
        while (keySetIterator != null && keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            qj1Var.put(nextKey, Integer.valueOf(map.getInt(nextKey)));
        }
        this.f = qj1Var.d();
    }

    @Override // defpackage.l5
    public final String c() {
        return "StyleAnimatedNode[" + this.d + "] mPropMapping: " + this.f;
    }
}
