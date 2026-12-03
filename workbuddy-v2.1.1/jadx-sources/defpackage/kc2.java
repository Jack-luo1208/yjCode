package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kc2 extends me0 {
    public final int e;
    public final int f;

    public kc2(int i, int i2, int i3, int i4) {
        super(i, i2);
        this.e = i3;
        this.f = i4;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("start", this.e);
        readableMapBuilder.put("end", this.f);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putMap("selection", createMap);
        return createMap2;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topSelectionChange";
    }
}
