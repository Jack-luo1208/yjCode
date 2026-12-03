package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ha0 extends me0 {
    public final float e;

    public ha0(int i, int i2, float f) {
        super(i, i2);
        this.e = f;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("offset", this.e);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topDrawerSlide";
    }
}
