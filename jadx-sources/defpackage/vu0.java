package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vu0 extends me0 {
    public final double e;

    public vu0(double d, int i, int i2) {
        super(i, i2);
        this.e = d;
    }

    @Override // defpackage.me0
    public final short e() {
        return (short) this.e;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("headerHeight", this.e);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topHeaderHeightChange";
    }
}
