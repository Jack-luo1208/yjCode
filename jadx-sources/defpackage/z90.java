package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z90 extends me0 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z90(int i, int i2, int i3) {
        super(i, i2);
        this.e = i3;
    }

    @Override // defpackage.me0
    public boolean a() {
        switch (this.e) {
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case BinaryTag.DOUBLE /* 5 */:
                return false;
            case BinaryTag.LIST /* 6 */:
                return false;
            case BinaryTag.MAP /* 7 */:
                return false;
            case 28:
                return false;
            default:
                return super.a();
        }
    }

    @Override // defpackage.me0
    public short e() {
        switch (this.e) {
            case 8:
                return (short) 0;
            case 9:
                return (short) 0;
            case 10:
                return (short) 0;
            case 11:
            case 12:
            case 22:
            default:
                return super.e();
            case 13:
                return (short) 0;
            case 14:
                return (short) 0;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return (short) 0;
            case 16:
                return (short) 0;
            case 17:
                return (short) 0;
            case 18:
                return (short) 0;
            case 19:
                return (short) 0;
            case 20:
                return (short) 0;
            case 21:
                return (short) 0;
            case 23:
                return (short) 0;
            case 24:
                return (short) 0;
            case 25:
                return (short) 0;
            case 26:
                return (short) 0;
            case 27:
                return (short) 0;
        }
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        switch (this.e) {
            case 2:
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("target", this.b);
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putInt("dismissCount", 1);
                break;
        }
        return Arguments.createMap();
    }

    @Override // defpackage.me0
    public final String i() {
        switch (this.e) {
            case 0:
                return "topDrawerClose";
            case 1:
                return "topDrawerOpen";
            case 2:
                return "topFocus";
            case 3:
                return "topDidAppear";
            case 4:
                return "topDidDisappear";
            case BinaryTag.DOUBLE /* 5 */:
                return "topNativeDismiss";
            case BinaryTag.LIST /* 6 */:
                return "topWillAppear";
            case BinaryTag.MAP /* 7 */:
                return "topWillDisappear";
            case 8:
                return "topAttached";
            case 9:
                return "topHeaderBackButtonClicked";
            case 10:
                return "topDetached";
            case 11:
                return "topRefresh";
            case 12:
                return "topRequestClose";
            case 13:
                return "topAppear";
            case 14:
                return "topDisappear";
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return "topDismissed";
            case 16:
                return "topWillAppear";
            case 17:
                return "topWillDisappear";
            case 18:
                return "topSearchBlur";
            case 19:
                return "topClose";
            case 20:
                return "topSearchFocus";
            case 21:
                return "topOpen";
            case 22:
                return "topShow";
            case 23:
                return "topFinishTransitioning";
            case 24:
                return "topDidAppear";
            case 25:
                return "topDidDisappear";
            case 26:
                return "topWillAppear";
            case 27:
                return "topWillDisappear";
            default:
                return "topClick";
        }
    }
}
