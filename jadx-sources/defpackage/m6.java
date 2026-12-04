package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m6 implements l6 {
    public final ed1 a;
    public final Map b;
    public final xt2 c;

    public m6(ks2 ks2Var, Map map, xt2 xt2Var) {
        if (ks2Var == null) {
            a(0);
            throw null;
        }
        if (map == null) {
            a(1);
            throw null;
        }
        this.a = ks2Var;
        this.b = map;
        this.c = xt2Var;
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 3 && i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 3 && i != 4 && i != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.l6
    public final xt2 d() {
        return this.c;
    }

    @Override // defpackage.l6
    public final xo0 e() {
        rn1 d = t40.d(this);
        if (d != null) {
            if (he0.f(d)) {
                d = null;
            }
            if (d != null) {
                return t40.c(d);
            }
        }
        return null;
    }

    @Override // defpackage.l6
    public final Map f() {
        Map map = this.b;
        if (map != null) {
            return map;
        }
        a(4);
        throw null;
    }

    @Override // defpackage.l6
    public final ed1 getType() {
        ed1 ed1Var = this.a;
        if (ed1Var != null) {
            return ed1Var;
        }
        a(3);
        throw null;
    }

    public final String toString() {
        return m40.c.x(this, null);
    }
}
