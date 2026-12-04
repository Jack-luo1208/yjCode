package defpackage;

import android.view.KeyEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ta1 extends me0 {
    public static final Lazy k;
    public static final Lazy l;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    static {
        s5 s5Var = new s5(10);
        xe1 xe1Var = xe1.i;
        k = n20.N(xe1Var, s5Var);
        l = n20.N(xe1Var, new s5(11));
    }

    public ta1(int i, KeyEvent keyEvent, int i2) {
        super(i, i2);
        this.e = keyEvent.getKeyCode();
        this.f = keyEvent.getUnicodeChar();
        this.g = keyEvent.isAltPressed();
        this.h = keyEvent.isCtrlPressed();
        this.i = keyEvent.isMetaPressed();
        this.j = keyEvent.isShiftPressed();
    }

    @Override // defpackage.me0
    public final boolean a() {
        return false;
    }

    @Override // defpackage.me0
    public final int g() {
        return 3;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        String str;
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("target", this.b);
        int i = this.e;
        int i2 = this.f;
        if (i2 == 0 || Character.isISOControl(i2)) {
            str = (String) ((Map) l.getValue()).get(Integer.valueOf(i));
            if (str == null) {
                str = "Unidentified";
            }
        } else {
            str = String.valueOf((char) i2);
        }
        createMap.putString("key", str);
        String str2 = (String) ((Map) k.getValue()).get(Integer.valueOf(i));
        createMap.putString("code", str2 != null ? str2 : "Unidentified");
        createMap.putBoolean("altKey", this.g);
        createMap.putBoolean("ctrlKey", this.h);
        createMap.putBoolean("metaKey", this.i);
        createMap.putBoolean("shiftKey", this.j);
        createMap.putDouble("timestamp", this.c);
        return createMap;
    }
}
