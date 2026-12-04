package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class xd3 {
    public final String a;
    public final String b;
    public final Method c;
    public final Integer d;

    public xd3(qa2 qa2Var, String str, Method method) {
        qa2Var.getClass();
        method.getClass();
        this.a = qa2Var.name();
        this.b = "__default_type__".equals(qa2Var.customType()) ? str : qa2Var.customType();
        this.c = method;
        this.d = null;
    }

    public xd3(ra2 ra2Var, String str, Method method, int i) {
        this.a = ra2Var.names()[i];
        this.b = "__default_type__".equals(ra2Var.customType()) ? str : ra2Var.customType();
        this.c = method;
        this.d = Integer.valueOf(i);
    }

    public abstract Object a(Object obj, Context context);
}
