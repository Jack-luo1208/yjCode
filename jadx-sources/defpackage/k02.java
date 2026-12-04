package defpackage;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k02 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final void a(Context context, String str, String str2, Function1 function1) {
        context.getClass();
        this.a = str;
        this.b = str2;
        if (a21.h(str, this.c) && a21.h(str2, this.d)) {
            function1.invoke(zx0.a);
            return;
        }
        this.c = str;
        this.d = str2;
        if (str != null) {
            function1.invoke(new yx0(jo0.A(context, str)));
        } else if (str2 != null) {
            m83.N(context, str2, new j02(str2, this, function1, 0));
        } else {
            function1.invoke(new yx0(null));
        }
    }
}
