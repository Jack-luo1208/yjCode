package defpackage;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fn extends en implements mj {
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(Method method, Object obj) {
        super(method, false, 4);
        method.getClass();
        this.g = obj;
    }

    @Override // defpackage.en, defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return f(this.g, objArr);
    }
}
