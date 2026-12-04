package defpackage;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gf3 extends me0 {
    public final ef3 e;
    public final boolean f;
    public final WritableMap g;
    public final WritableMap h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf3(int i, int i2, ef3 ef3Var, Rect rect, Rect rect2, boolean z) {
        super(i, i2);
        rect.getClass();
        rect2.getClass();
        this.e = ef3Var;
        this.f = z;
        this.g = wu1.b(rect);
        this.h = wu1.b(rect2);
    }

    @Override // defpackage.me0
    public final boolean d() {
        return this.f;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("mode", this.e.h);
        createMap.putMap("targetRect", this.g);
        createMap.putMap("thresholdRect", this.h);
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "modeChange";
    }
}
