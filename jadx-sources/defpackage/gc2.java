package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gc2 extends me0 {
    public final /* synthetic */ int e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc2(int i, int i2, int i3, String str) {
        super(i, i2);
        this.e = i3;
        str.getClass();
        switch (i3) {
            case BinaryTag.DOUBLE /* 5 */:
                super(i, i2);
                this.f = str;
                break;
            default:
                this.f = str;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc2(int i, int i2, String str, int i3, boolean z) {
        super(i, i2);
        this.e = i3;
        this.f = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc2(WritableMap writableMap, int i, int i2) {
        super(i, i2);
        this.e = 6;
        this.f = writableMap;
    }

    @Override // defpackage.me0
    public boolean a() {
        switch (this.e) {
            case 0:
                return false;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
            case 4:
            default:
                return super.a();
            case BinaryTag.DOUBLE /* 5 */:
                return false;
        }
    }

    @Override // defpackage.me0
    public short e() {
        switch (this.e) {
            case 3:
                return (short) 0;
            case 4:
                return (short) 0;
            default:
                return super.e();
        }
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("target", this.b);
                createMap.putString("text", (String) obj);
                return createMap;
            case 1:
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putString("key", (String) obj);
                return createMap2;
            case 2:
                WritableMap createMap3 = Arguments.createMap();
                createMap3.putInt("target", this.b);
                createMap3.putString("text", (String) obj);
                return createMap3;
            case 3:
                WritableMap createMap4 = Arguments.createMap();
                createMap4.putString("text", (String) obj);
                return createMap4;
            case 4:
                WritableMap createMap5 = Arguments.createMap();
                createMap5.putString("text", (String) obj);
                return createMap5;
            case BinaryTag.DOUBLE /* 5 */:
                WritableMap createMap6 = Arguments.createMap();
                createMap6.putString("id", (String) obj);
                return createMap6;
            default:
                return (WritableMap) obj;
        }
    }

    @Override // defpackage.me0
    public final String i() {
        switch (this.e) {
            case 0:
                return "topEndEditing";
            case 1:
                return "topKeyPress";
            case 2:
                return "topSubmitEditing";
            case 3:
                return "topChangeText";
            case 4:
                return "topSearchButtonPress";
            case BinaryTag.DOUBLE /* 5 */:
                return "topToolbarMenuItemPress";
            default:
                return "topAccessibilityAction";
        }
    }
}
