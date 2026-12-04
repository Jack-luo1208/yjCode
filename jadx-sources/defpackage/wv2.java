package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wv2 extends me0 {
    public final /* synthetic */ int e = 0;
    public final String f;
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv2(int i, int i2, String str, ArrayList arrayList) {
        super(i, i2);
        str.getClass();
        this.f = str;
        this.g = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv2(int i, int i2, n03 n03Var, String str) {
        super(i, i2);
        n03Var.getClass();
        this.g = n03Var;
        this.f = str;
    }

    @Override // defpackage.me0
    public final boolean a() {
        switch (this.e) {
        }
        return false;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        int i = this.e;
        String str = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                createMap.putString("groupId", str);
                WritableArray createArray = Arguments.createArray();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    createArray.pushString((String) it.next());
                }
                createMap.putArray("selectedIds", createArray);
                return createMap;
            default:
                WritableMap createMap2 = Arguments.createMap();
                n03 n03Var = (n03) obj;
                createMap2.putString("selectedScreenKey", n03Var.a);
                createMap2.putInt("provenance", n03Var.b);
                createMap2.putString("preventedScreenKey", str);
                return createMap2;
        }
    }

    @Override // defpackage.me0
    public final String i() {
        switch (this.e) {
            case 0:
                return "topToolbarMenuGroupSelectionChange";
            default:
                return "topTabSelectionPrevented";
        }
    }
}
