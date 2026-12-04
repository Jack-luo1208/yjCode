package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sd3 extends xd3 {
    public final boolean e;

    public sd3(qa2 qa2Var, Method method, boolean z) {
        super(qa2Var, "boolean", method);
        this.e = z;
    }

    @Override // defpackage.xd3
    public final Object a(Object obj, Context context) {
        return obj == null ? this.e : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
    }
}
