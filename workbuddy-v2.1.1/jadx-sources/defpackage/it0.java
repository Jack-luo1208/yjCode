package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class it0 {
    public final j0 a;
    public final Object b;
    public final j0 c;
    public final ht0 d;
    public final Method e;

    public it0(j0 j0Var, Object obj, j0 j0Var2, ht0 ht0Var, Class cls) {
        if (j0Var == null) {
            ya.i("Null containingTypeDefaultInstance");
            throw null;
        }
        if (ht0Var.i == li3.m && j0Var2 == null) {
            ya.i("Null messageDefaultInstance");
            throw null;
        }
        this.a = j0Var;
        this.b = obj;
        this.c = j0Var2;
        this.d = ht0Var;
        if (!j11.class.isAssignableFrom(cls)) {
            this.e = null;
            return;
        }
        try {
            this.e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            StringBuilder sb = new StringBuilder(name.length() + 52);
            sb.append("Generated message class \"");
            sb.append(name);
            sb.append("\" missing method \"valueOf\".");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final Object a(Object obj) {
        if (this.d.i.h != mi3.p) {
            return obj;
        }
        try {
            return this.e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e) {
            w82.l("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            w82.l("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public final Object b(Object obj) {
        return this.d.i.h == mi3.p ? Integer.valueOf(((j11) obj).a()) : obj;
    }
}
