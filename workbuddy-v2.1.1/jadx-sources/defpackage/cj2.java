package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cj2 implements Serializable {
    public final Throwable h;

    public cj2(Throwable th) {
        th.getClass();
        this.h = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cj2) {
            return a21.h(this.h, ((cj2) obj).h);
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.h + ')';
    }
}
