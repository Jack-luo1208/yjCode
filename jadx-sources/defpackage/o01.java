package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o01 extends me0 {
    public final kb0 e;
    public final kb0 f;
    public final kb0 g;
    public final ke2 h;

    public o01(int i, int i2, kb0 kb0Var, kb0 kb0Var2, kb0 kb0Var3, ke2 ke2Var) {
        super(i, i2);
        this.e = kb0Var;
        this.f = kb0Var2;
        this.g = kb0Var3;
        this.h = ke2Var;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putMap("insets", tx2.y(this.e));
        createMap.putMap("verticalCornerAdaptedInsets", tx2.y(this.f));
        createMap.putMap("horizontalCornerAdaptedInsets", tx2.y(this.g));
        this.h.getClass();
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putDouble("x", jo0.b0(r5.a));
        createMap2.putDouble("y", jo0.b0(r5.b));
        createMap2.putDouble("width", jo0.b0(r5.c));
        createMap2.putDouble("height", jo0.b0(r5.d));
        createMap.putMap("frame", createMap2);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topInsetsChange";
    }
}
