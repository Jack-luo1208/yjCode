package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xf2 extends vf2 {
    public final Object[] b;

    public xf2(gp1 gp1Var, Object[] objArr) {
        super(gp1Var);
        this.b = objArr;
    }

    public final ArrayList a() {
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            obj.getClass();
            Class<?> cls = obj.getClass();
            List list = tf2.a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new kg2(null, (Enum) obj) : obj instanceof Annotation ? new wf2(null, (Annotation) obj) : obj instanceof Object[] ? new xf2(null, (Object[]) obj) : obj instanceof Class ? new gg2(null, (Class) obj) : new mg2(null, obj));
        }
        return arrayList;
    }
}
