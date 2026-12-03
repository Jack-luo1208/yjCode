package expo.modules.adapters.react;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import defpackage.ex1;
import defpackage.qe0;
import defpackage.u83;
import expo.modules.core.BasePackage;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ReactAdapterPackage extends BasePackage {
    @Override // expo.modules.core.BasePackage, defpackage.yv1
    public final List d(Context context) {
        ReactContext reactContext = (ReactContext) context;
        u83 u83Var = new u83();
        u83Var.b = new WeakHashMap();
        new WeakHashMap();
        u83Var.a = reactContext;
        qe0 qe0Var = new qe0();
        qe0Var.a = reactContext;
        return Arrays.asList(u83Var, qe0Var, new ex1(reactContext));
    }
}
