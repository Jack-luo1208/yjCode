package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jq {
    public final lq a;
    public final cq b;

    public jq(lq lqVar, cq cqVar) {
        lqVar.getClass();
        this.a = lqVar;
        this.b = cqVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jq) {
            return a21.h(this.a, ((jq) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
