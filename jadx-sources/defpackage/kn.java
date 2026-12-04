package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class kn implements um {
    public final Member a;
    public final Type b;
    public final Class c;
    public final List d;

    public kn(Member member, Type type, Class cls, Type[] typeArr) {
        List C0;
        this.a = member;
        this.b = type;
        this.c = cls;
        if (cls != null) {
            wu0 wu0Var = new wu0(2);
            wu0Var.a(cls);
            wu0Var.e(typeArr);
            ArrayList arrayList = wu0Var.a;
            C0 = vs.P(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            C0 = mc.C0(typeArr);
        }
        this.d = C0;
    }

    @Override // defpackage.um
    public final List a() {
        return this.d;
    }

    @Override // defpackage.um
    public final Member b() {
        return this.a;
    }

    @Override // defpackage.um
    public final boolean c() {
        return false;
    }

    public void d(Object[] objArr) {
        objArr.getClass();
        List list = this.d;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        ya.i(st2.m(sb, objArr.length, " were provided."));
    }

    public final void e(Object obj) {
        if (obj == null || !this.a.getDeclaringClass().isInstance(obj)) {
            ya.i("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // defpackage.um
    public final Type getReturnType() {
        return this.b;
    }
}
