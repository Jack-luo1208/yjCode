package defpackage;

import java.lang.reflect.Field;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bn extends en implements mj {
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(Field field, boolean z, Object obj) {
        super(field, z, false);
        field.getClass();
        this.g = obj;
    }

    @Override // defpackage.en, defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        ((Field) this.a).set(this.g, mc.o0(objArr));
        return Unit.INSTANCE;
    }
}
