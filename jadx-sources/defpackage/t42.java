package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t42 extends me0 {
    public static final my1 i = new my1(7);
    public vt0 e;
    public short f;
    public int g;
    public se0 h;

    @Override // defpackage.me0
    public final boolean a() {
        int i2 = this.g;
        return !(i2 == 5 || i2 == 6);
    }

    @Override // defpackage.me0
    public final short e() {
        return this.f;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        int i2 = this.g;
        boolean z = i2 == 5 || i2 == 6;
        vt0 vt0Var = this.e;
        if (!z) {
            vt0Var.getClass();
            return ij.h(vt0Var);
        }
        vt0Var.getClass();
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        vt0Var.a(createMap2);
        createMap.putMap("handlerData", createMap2);
        createMap.putInt("handlerTag", vt0Var.a);
        createMap.putInt("state", vt0Var.b);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        int i2 = this.g;
        boolean z = i2 == 5 || i2 == 6;
        se0 se0Var = this.h;
        se0 se0Var2 = se0.j;
        if (!z) {
            if (se0Var != null) {
                return se0Var == se0Var2 ? "topGestureHandlerEvent" : "onGestureHandlerEvent";
            }
            a21.Z("eventHandlerType");
            throw null;
        }
        if (se0Var == null) {
            a21.Z("eventHandlerType");
            throw null;
        }
        if (se0Var == se0Var2) {
            return "topGestureHandlerAnimatedEvent";
        }
        if (se0Var != null) {
            return se0Var == se0.i ? "onGestureHandlerReanimatedEvent" : "onGestureHandlerEvent";
        }
        a21.Z("eventHandlerType");
        throw null;
    }

    @Override // defpackage.me0
    public final void k() {
        this.e = null;
        i.a(this);
    }
}
