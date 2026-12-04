package defpackage;

import java.lang.ref.SoftReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zg2 implements jr0 {
    public static final jj1 j = new jj1(27);
    public final jr0 h;
    public volatile SoftReference i;

    public zg2(Object obj, jr0 jr0Var) {
        if (jr0Var == null) {
            ya.i("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            throw null;
        }
        this.i = null;
        this.h = jr0Var;
        if (obj != null) {
            this.i = new SoftReference(obj);
        }
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Object obj;
        Object obj2 = j;
        SoftReference softReference = this.i;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object invoke = this.h.invoke();
        if (invoke != null) {
            obj2 = invoke;
        }
        this.i = new SoftReference(obj2);
        return invoke;
    }
}
