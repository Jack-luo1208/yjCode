package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cq {
    public final hp1 a;
    public final i12 b;
    public final tg c;
    public final xt2 d;

    public cq(hp1 hp1Var, i12 i12Var, tg tgVar, xt2 xt2Var) {
        hp1Var.getClass();
        i12Var.getClass();
        xt2Var.getClass();
        this.a = hp1Var;
        this.b = i12Var;
        this.c = tgVar;
        this.d = xt2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cq)) {
            return false;
        }
        cq cqVar = (cq) obj;
        return a21.h(this.a, cqVar.a) && a21.h(this.b, cqVar.b) && this.c.equals(cqVar.c) && a21.h(this.d, cqVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + ')';
    }
}
