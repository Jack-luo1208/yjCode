package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.adapters.react.ReactAdapterPackage;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dg0 implements ha2 {
    public static final qz2 b = new qz2(new s5(6));
    public final do1 a;

    public dg0() {
        List u = ij.u();
        do1 do1Var = new do1();
        do1Var.b = new ReactAdapterPackage();
        do1Var.d = null;
        jp0 jp0Var = new jp0(26, false);
        jp0Var.i = u;
        do1Var.a = jp0Var;
        this.a = do1Var;
    }

    @Override // defpackage.ha2
    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return this.a.createNativeModules(reactApplicationContext);
    }

    @Override // defpackage.ha2
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        return this.a.createViewManagers(reactApplicationContext);
    }
}
