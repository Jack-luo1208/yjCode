package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e61 extends f00 {
    public final String p;
    public final String q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e61(String str, String str2) {
        super(16);
        str.getClass();
        str2.getClass();
        this.p = str;
        this.q = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e61)) {
            return false;
        }
        e61 e61Var = (e61) obj;
        return a21.h(this.p, e61Var.p) && a21.h(this.q, e61Var.q);
    }

    @Override // defpackage.f00
    public final String g() {
        return this.p + ':' + this.q;
    }

    public final int hashCode() {
        return this.q.hashCode() + (this.p.hashCode() * 31);
    }
}
