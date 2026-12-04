package defpackage;

import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pg2 extends jg2 implements e31 {
    public final xo0 a;

    public pg2(xo0 xo0Var) {
        xo0Var.getClass();
        this.a = xo0Var;
    }

    @Override // defpackage.e31
    public final uf2 a(xo0 xo0Var) {
        xo0Var.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pg2) {
            return a21.h(this.a, ((pg2) obj).a);
        }
        return false;
    }

    @Override // defpackage.e31
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return zc0.h;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return pg2.class.getName() + ": " + this.a;
    }
}
