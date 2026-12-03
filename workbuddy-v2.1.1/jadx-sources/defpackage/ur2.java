package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ur2 extends me0 {
    public final int e;
    public final boolean f;

    public ur2(int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.e = i3;
        this.f = z;
    }

    @Override // defpackage.me0
    public final short e() {
        return (short) 0;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("index", this.e);
        createMap.putBoolean("isStable", this.f);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topSheetDetentChanged";
    }
}
