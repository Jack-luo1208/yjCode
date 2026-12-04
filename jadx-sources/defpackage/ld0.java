package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ld0 implements l6 {
    public static final ld0 a = new ld0();

    @Override // defpackage.l6
    public final xt2 d() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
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
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // defpackage.l6
    public final ed1 getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
