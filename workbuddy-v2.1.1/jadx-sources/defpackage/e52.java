package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e52 extends me0 {
    public static final my1 j = new my1(7);
    public vt0 e;
    public int f;
    public int g;
    public int h;
    public se0 i;

    @Override // defpackage.me0
    public final boolean a() {
        return false;
    }

    @Override // defpackage.me0
    public final short e() {
        return (short) 0;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        int i = this.h;
        boolean z = i == 5 || i == 6;
        vt0 vt0Var = this.e;
        if (!z) {
            vt0Var.getClass();
            return n20.t(vt0Var, this.f, this.g);
        }
        vt0Var.getClass();
        int i2 = this.f;
        int i3 = this.g;
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        vt0Var.a(createMap2);
        createMap.putMap("handlerData", createMap2);
        createMap.putInt("handlerTag", vt0Var.a);
        createMap.putInt("state", i2);
        createMap.putInt("oldState", i3);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        int i = this.h;
        if (!(i == 5 || i == 6)) {
            return "onGestureHandlerStateChange";
        }
        se0 se0Var = this.i;
        if (se0Var != null) {
            return se0Var == se0.i ? "onGestureHandlerReanimatedStateChange" : "onGestureHandlerStateChange";
        }
        a21.Z("eventHandlerType");
        throw null;
    }

    @Override // defpackage.me0
    public final void k() {
        this.e = null;
        this.f = 0;
        this.g = 0;
        j.a(this);
    }
}
