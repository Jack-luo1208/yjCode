package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wd3 extends xd3 {
    public final float e;

    public wd3(qa2 qa2Var, Method method, float f) {
        super(qa2Var, "number", method);
        this.e = f;
    }

    public wd3(ra2 ra2Var, Method method, int i, float f) {
        super(ra2Var, "number", method, i);
        this.e = f;
    }

    @Override // defpackage.xd3
    public final Object a(Object obj, Context context) {
        return Float.valueOf(obj == null ? this.e : (float) ((Double) obj).doubleValue());
    }
}
