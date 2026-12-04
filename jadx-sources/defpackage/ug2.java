package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ug2 extends jg2 implements e31 {
    public final sg2 a;
    public final Annotation[] b;
    public final String c;
    public final boolean d;

    public ug2(sg2 sg2Var, Annotation[] annotationArr, String str, boolean z) {
        annotationArr.getClass();
        this.a = sg2Var;
        this.b = annotationArr;
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.e31
    public final uf2 a(xo0 xo0Var) {
        xo0Var.getClass();
        return jo0.q(this.b, xo0Var);
    }

    @Override // defpackage.e31
    public final Collection getAnnotations() {
        return jo0.v(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ug2.class.getName());
        sb.append(": ");
        sb.append(this.d ? "vararg " : "");
        String str = this.c;
        sb.append(str != null ? gp1.d(str) : null);
        sb.append(": ");
        sb.append(this.a);
        return sb.toString();
    }
}
