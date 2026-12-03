package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vd3 extends xd3 {
    public final double e;

    public vd3(qa2 qa2Var, Method method, double d) {
        super(qa2Var, "number", method);
        this.e = d;
    }

    public vd3(ra2 ra2Var, Method method, int i, double d) {
        super(ra2Var, "number", method, i);
        this.e = d;
    }

    @Override // defpackage.xd3
    public final Object a(Object obj, Context context) {
        return Double.valueOf(obj == null ? this.e : ((Double) obj).doubleValue());
    }
}
