package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qz2 implements Lazy, Serializable {
    public jr0 h;
    public volatile Object i = h10.t;
    public final Object j = this;

    public qz2(jr0 jr0Var) {
        this.h = jr0Var;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj;
        Object obj2 = this.i;
        h10 h10Var = h10.t;
        if (obj2 != h10Var) {
            return obj2;
        }
        synchronized (this.j) {
            obj = this.i;
            if (obj == h10Var) {
                jr0 jr0Var = this.h;
                jr0Var.getClass();
                obj = jr0Var.invoke();
                this.i = obj;
                this.h = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.i != h10.t ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
