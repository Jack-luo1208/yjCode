package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dw1 implements wp {
    public final Class h;

    public dw1(Class cls) {
        cls.getClass();
        this.h = cls;
    }

    @Override // defpackage.wp
    public final Class a() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dw1) {
            return a21.h(this.h, ((dw1) obj).h);
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return this.h.toString() + " (Kotlin reflection is not available)";
    }
}
