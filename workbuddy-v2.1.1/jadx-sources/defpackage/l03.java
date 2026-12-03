package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l03 extends me0 {
    public final n03 e;
    public final q03 f;
    public final p03 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l03(int i, int i2, n03 n03Var, q03 q03Var, p03 p03Var) {
        super(i, i2);
        n03Var.getClass();
        this.e = n03Var;
        this.f = q03Var;
        this.g = p03Var;
    }

    @Override // defpackage.me0
    public final boolean a() {
        return false;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        n03 n03Var = this.e;
        createMap.putString("selectedScreenKey", n03Var.a);
        createMap.putInt("provenance", n03Var.b);
        q03 q03Var = this.f;
        createMap.putString("rejectedScreenKey", q03Var.a);
        createMap.putInt("rejectedBaseProvenance", q03Var.b);
        createMap.putString("rejectionReason", this.g.toString());
        return createMap;
    }

    @Override // defpackage.me0
    public final String i() {
        return "topTabSelectionRejected";
    }
}
