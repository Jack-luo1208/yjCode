package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class go1 extends sa3 {
    public final yp1 h;
    public final int i;
    public final double j;

    public go1(ReadableMap readableMap, yp1 yp1Var) {
        super(null);
        this.h = yp1Var;
        this.i = readableMap.getInt("input");
        this.j = readableMap.getDouble("modulus");
    }

    @Override // defpackage.sa3, defpackage.l5
    public final String c() {
        int i = this.d;
        String c = super.c();
        StringBuilder p = st2.p("NativeAnimatedNodesManager[", i, "] inputNode: ", this.i, " modulus: ");
        p.append(this.j);
        p.append(" super: ");
        p.append(c);
        return p.toString();
    }

    @Override // defpackage.l5
    public final void d() {
        l5 i = this.h.i(this.i);
        if (!(i instanceof sa3)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double f = ((sa3) i).f();
        double d = this.j;
        this.e = ((f % d) + d) % d;
    }
}
