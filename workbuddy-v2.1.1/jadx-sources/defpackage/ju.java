package defpackage;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ju {
    public final String a;
    public final d7 b;
    public final Function2 c;

    public ju(String str, d7 d7Var, Function2 function2) {
        str.getClass();
        this.a = str;
        this.b = d7Var;
        this.c = function2;
        d7Var.a.a.getClass();
    }

    public final void a(Dynamic dynamic, View view, xa xaVar) {
        try {
            Function2 function2 = this.c;
            view.getClass();
            qz2 qz2Var = this.b.c;
            ((n63) qz2Var.getValue()).c();
            function2.invoke(view, ((n63) qz2Var.getValue()).a(dynamic, xaVar, false));
        } catch (Throwable th) {
            CodedException unexpectedException = !(th instanceof CodedException) ? new UnexpectedException(th) : th;
            p71 b = ah2.a.b(view.getClass());
            String str = this.a;
            str.getClass();
            throw new tb("Cannot set prop '" + str + "' on view '" + b + "'", unexpectedException);
        }
    }
}
