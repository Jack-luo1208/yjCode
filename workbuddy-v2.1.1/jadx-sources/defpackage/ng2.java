package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ng2 extends jg2 implements e31, n31 {
    @Override // defpackage.e31
    public final uf2 a(xo0 xo0Var) {
        xo0Var.getClass();
        Member b = b();
        b.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) b).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return jo0.q(declaredAnnotations, xo0Var);
        }
        return null;
    }

    public abstract Member b();

    public final gp1 c() {
        String name = b().getName();
        return name != null ? gp1.e(name) : lu2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList d(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng2.d(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.ArrayList");
    }

    public final ra3 e() {
        int modifiers = b().getModifiers();
        return Modifier.isPublic(modifiers) ? pf3.k : Modifier.isPrivate(modifiers) ? mf3.k : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? q41.k : p41.k : o41.k;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ng2) && a21.h(b(), ((ng2) obj).b());
    }

    @Override // defpackage.e31
    public final Collection getAnnotations() {
        Member b = b();
        b.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) b).getDeclaredAnnotations();
        return declaredAnnotations != null ? jo0.v(declaredAnnotations) : zc0.h;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
