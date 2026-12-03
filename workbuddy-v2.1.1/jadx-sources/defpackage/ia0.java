package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ia0 extends me0 {
    public final /* synthetic */ int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia0(int i, int i2, int i3, int i4) {
        super(i, i2);
        this.e = i4;
        this.f = i3;
    }

    @Override // defpackage.me0
    public boolean a() {
        switch (this.e) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        int i = this.e;
        int i2 = this.f;
        switch (i) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("drawerState", i2);
                return createMap;
            default:
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putInt("index", i2);
                return createMap2;
        }
    }

    @Override // defpackage.me0
    public final String i() {
        switch (this.e) {
            case 0:
                return "topDrawerStateChanged";
            default:
                return "topDetentChanged";
        }
    }
}
