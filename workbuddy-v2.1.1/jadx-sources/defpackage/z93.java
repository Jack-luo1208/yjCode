package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z93 implements Lazy, Serializable {
    public jr0 h;
    public Object i;

    @Override // kotlin.Lazy
    public final Object getValue() {
        if (this.i == h10.t) {
            jr0 jr0Var = this.h;
            jr0Var.getClass();
            this.i = jr0Var.invoke();
            this.h = null;
        }
        return this.i;
    }

    public final String toString() {
        return this.i != h10.t ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
