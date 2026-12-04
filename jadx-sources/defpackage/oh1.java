package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oh1 {
    public final Object a;
    public final jr0 b;

    public oh1(Object obj, jr0 jr0Var) {
        this.a = obj;
        this.b = jr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && oh1.class == obj.getClass() && this.a.equals(((oh1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
