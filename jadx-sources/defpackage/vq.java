package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vq extends ClassValue {
    public final /* synthetic */ Function1 a;

    public vq(Function1 function1) {
        this.a = function1;
    }

    @Override // java.lang.ClassValue
    public final Object computeValue(Class cls) {
        cls.getClass();
        return this.a.invoke(cls);
    }
}
