package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f52 extends me0 {
    public static final my1 i = new my1(7);
    public WritableMap e;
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
        return this.e;
    }

    @Override // defpackage.me0
    public final String i() {
        int i2 = this.g;
        if (!(i2 == 5 || i2 == 6)) {
            return "onGestureHandlerEvent";
        }
        se0 se0Var = this.h;
        if (se0Var != null) {
            return se0Var == se0.i ? "onGestureHandlerReanimatedTouchEvent" : "onGestureHandlerTouchEvent";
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
