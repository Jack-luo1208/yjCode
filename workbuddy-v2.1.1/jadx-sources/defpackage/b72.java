package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b72 extends me0 {
    public final float e;
    public final float f;

    public b72(float f, int i, float f2, int i2) {
        super(i, i2);
        this.e = f;
        this.f = f2;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("width", this.e);
        readableMapBuilder.put("height", this.f);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putMap("contentSize", createMap);
        createMap2.putInt("target", this.b);
        return createMap2;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topContentSizeChange";
    }
}
