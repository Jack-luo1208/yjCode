package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h42 extends me0 {
    public static final my1 g = new my1(7);
    public l42 e;
    public g42 f;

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
        g42 g42Var = this.f;
        if (g42Var == null) {
            a21.Z("eventData");
            throw null;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("x", g42Var.a);
        createMap.putDouble("y", g42Var.b);
        createMap.putDouble("absoluteX", g42Var.c);
        createMap.putDouble("absoluteY", g42Var.d);
        createMap.putInt("numberOfPointers", g42Var.e);
        createMap.putInt("pointerType", g42Var.f);
        createMap.putBoolean("pointerInside", g42Var.g);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        l42 l42Var = this.e;
        if (l42Var == null) {
            a21.Z("type");
            throw null;
        }
        switch (l42Var.ordinal()) {
            case 0:
                return "onButtonPress";
            case 1:
                return "onButtonPressIn";
            case 2:
                return "onButtonPressOut";
            case 3:
                return "onButtonLongPress";
            case 4:
                return "onButtonHoverIn";
            case BinaryTag.DOUBLE /* 5 */:
                return "onButtonHoverOut";
            case BinaryTag.LIST /* 6 */:
                return "onButtonInteractionFinished";
            default:
                ka1.a();
                return null;
        }
    }

    @Override // defpackage.me0
    public final void k() {
        g.a(this);
    }
}
