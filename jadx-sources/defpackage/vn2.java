package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vn2 extends me0 {
    public final float e;
    public final boolean f;
    public final boolean g;
    public final short h;

    public vn2(int i, int i2, float f, boolean z, boolean z2, short s) {
        super(i, i2);
        this.e = f;
        this.f = z;
        this.g = z2;
        this.h = s;
    }

    @Override // defpackage.me0
    public final short e() {
        return this.h;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.e);
        createMap.putInt("closing", this.f ? 1 : 0);
        createMap.putInt("goingForward", this.g ? 1 : 0);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topTransitionProgress";
    }
}
