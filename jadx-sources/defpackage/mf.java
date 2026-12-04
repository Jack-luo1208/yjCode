package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class mf implements pw, gy, Serializable {
    private final pw completion;

    public mf(pw pwVar) {
        this.completion = pwVar;
    }

    public pw create(Object obj, pw pwVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public pw create(pw pwVar) {
        pwVar.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.gy
    public gy getCallerFrame() {
        pw pwVar = this.completion;
        if (pwVar instanceof gy) {
            return (gy) pwVar;
        }
        return null;
    }

    public final pw getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        e00 e00Var = (e00) getClass().getAnnotation(e00.class);
        String str2 = null;
        if (e00Var == null || e00Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? e00Var.l()[i] : -1;
        fs fsVar = tx2.c;
        fs fsVar2 = tx2.d;
        if (fsVar2 == null) {
            try {
                fs fsVar3 = new fs(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                tx2.d = fsVar3;
                fsVar2 = fsVar3;
            } catch (Exception unused2) {
                tx2.d = fsVar;
                fsVar2 = fsVar;
            }
        }
        if (fsVar2 != fsVar && (method = fsVar2.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = fsVar2.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = fsVar2.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = e00Var.c();
        } else {
            str = str2 + '/' + e00Var.c();
        }
        return new StackTraceElement(str, e00Var.m(), e00Var.f(), i2);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        while (true) {
            mf mfVar = this;
            pw pwVar = mfVar.completion;
            pwVar.getClass();
            try {
                obj = mfVar.invokeSuspend(obj);
                if (obj == fy.h) {
                    return;
                }
            } catch (Throwable th) {
                obj = new cj2(th);
            }
            mfVar.releaseIntercepted();
            if (!(pwVar instanceof mf)) {
                pwVar.resumeWith(obj);
                return;
            }
            this = pwVar;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
