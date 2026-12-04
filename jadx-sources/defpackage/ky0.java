package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ky0 extends me0 {
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public /* synthetic */ ky0(int i, int i2, int i3) {
        this(i, i2, i3, null, null, 0, 0, 0, 0);
    }

    public ky0(int i, int i2, int i3, String str, String str2, int i4, int i5, int i6, int i7) {
        super(i, i2);
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i5;
        this.j = i6;
        this.k = i7;
    }

    @Override // defpackage.me0
    public final short e() {
        return (short) this.e;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        int i = this.e;
        if (i == 1) {
            createMap.putString("error", this.f);
            return createMap;
        }
        if (i == 2) {
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("uri", this.g);
            createMap2.putDouble("width", this.h);
            createMap2.putDouble("height", this.i);
            createMap.putMap("source", createMap2);
            return createMap;
        }
        if (i != 5) {
            return createMap;
        }
        int i2 = this.j;
        createMap.putInt("loaded", i2);
        int i3 = this.k;
        createMap.putInt("total", i3);
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i2 / i3);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return f73.w(this.e);
    }
}
