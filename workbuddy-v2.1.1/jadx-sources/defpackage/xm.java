package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xm extends an implements mj {
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(Field field, Object obj) {
        super(field, false);
        field.getClass();
        this.e = obj;
    }

    @Override // defpackage.an, defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return ((Field) this.a).get(this.e);
    }
}
