package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q11 extends me0 {
    public final /* synthetic */ int e = 1;
    public final String f;
    public final WritableMap g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q11(int i, int i2, String str, WritableMap writableMap) {
        super(i, i2);
        str.getClass();
        this.f = str;
        this.g = writableMap;
    }

    public q11(String str, WritableMap writableMap, int i, int i2) {
        super(i, i2);
        this.f = str;
        this.g = writableMap;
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
    public short e() {
        switch (this.e) {
            case 1:
                return (short) 0;
            default:
                return super.e();
        }
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        int i = this.e;
        WritableMap writableMap = this.g;
        switch (i) {
            case 0:
                return writableMap;
            default:
                return writableMap == null ? Arguments.createMap() : writableMap;
        }
    }

    @Override // defpackage.me0
    public final String i() {
        int i = this.e;
        String str = this.f;
        switch (i) {
            case 0:
                return str;
            default:
                return a21.R(str);
        }
    }
}
