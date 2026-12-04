package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class p11 implements um {
    public final Method a;
    public final List b;
    public final Class c;

    public p11(Method method, List list) {
        this.a = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        this.c = returnType;
    }

    @Override // defpackage.um
    public final List a() {
        return this.b;
    }

    @Override // defpackage.um
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // defpackage.um
    public final boolean c() {
        return false;
    }

    public final void d(Object[] objArr) {
        objArr.getClass();
        List list = this.b;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        ya.i(st2.m(sb, objArr.length, " were provided."));
    }

    @Override // defpackage.um
    public final Type getReturnType() {
        return this.c;
    }
}
