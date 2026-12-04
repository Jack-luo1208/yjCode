package defpackage;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class kr2 implements Function1 {
    public final /* synthetic */ int h;

    public /* synthetic */ kr2(int i) {
        this.h = i;
    }

    public /* synthetic */ kr2(n73 n73Var) {
        this.h = 3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit register$lambda$4;
        switch (this.h) {
            case 0:
                register$lambda$4 = SharedObjectRegistry.register$lambda$4((ModuleBuilder) obj);
                return register$lambda$4;
            case 1:
                return Float.valueOf(0.0f);
            case 2:
                r63 r63Var = (r63) obj;
                r63Var.getClass();
                return r63Var.toString();
            case 3:
                ja1 ja1Var = (ja1) obj;
                ja1Var.getClass();
                la1 la1Var = ja1Var.a;
                if (la1Var == null) {
                    return "*";
                }
                da1 da1Var = ja1Var.b;
                n73 n73Var = da1Var instanceof n73 ? (n73) da1Var : null;
                String a = n73Var != null ? n73Var.a(true) : String.valueOf(da1Var);
                int ordinal = la1Var.ordinal();
                if (ordinal == 0) {
                    return a;
                }
                if (ordinal == 1) {
                    return "in ".concat(a);
                }
                if (ordinal == 2) {
                    return "out ".concat(a);
                }
                ka1.a();
                return null;
            case 4:
                JavaScriptTypedArray javaScriptTypedArray = (JavaScriptTypedArray) obj;
                javaScriptTypedArray.getClass();
                return javaScriptTypedArray;
            default:
                di3 di3Var = (di3) obj;
                di3Var.getClass();
                return di3Var;
        }
    }
}
