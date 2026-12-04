package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ec2 extends me0 {
    public final String e;
    public final int f;
    public final int g;
    public final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec2(int i, int i2, String str, int i3, int i4, int i5) {
        super(i, i2);
        str.getClass();
        this.e = str;
        this.f = i3;
        this.g = i4;
        this.h = i5;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("text", this.e);
        createMap.putInt("eventCount", this.f);
        createMap.putInt("target", this.b);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putInt("start", this.g);
        createMap2.putInt("end", this.h);
        createMap.putMap("selection", createMap2);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topChange";
    }
}
