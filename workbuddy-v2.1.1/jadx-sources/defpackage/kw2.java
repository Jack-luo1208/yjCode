package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kw2 extends mw2 {
    public final boolean f;

    public kw2(int i, int i2, boolean z) {
        super(i, i2, "topDismiss", "onDismiss");
        this.f = z;
    }

    @Override // defpackage.mw2, defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putBoolean("isNativeDismiss", this.f);
        return createMap;
    }
}
