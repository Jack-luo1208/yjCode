package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k03 extends me0 {
    public final String e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final b03 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k03(int i, int i2, String str, int i3, boolean z, boolean z2, b03 b03Var) {
        super(i, i2);
        str.getClass();
        this.e = str;
        this.f = i3;
        this.g = z;
        this.h = z2;
        this.i = b03Var;
    }

    @Override // defpackage.me0
    public final boolean a() {
        return false;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("selectedScreenKey", this.e);
        createMap.putInt("provenance", this.f);
        createMap.putBoolean("isRepeated", this.g);
        createMap.putBoolean("hasTriggeredSpecialEffect", this.h);
        createMap.putString("actionOrigin", this.i.toString());
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topTabSelected";
    }
}
