package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fu2 {
    public final String a;
    public final gp1 b;
    public final String c;
    public final String d;
    public final String e;

    public fu2(String str, gp1 gp1Var, String str2, String str3) {
        this.a = str;
        this.b = gp1Var;
        this.c = str2;
        this.d = str3;
        this.e = str + '.' + (gp1Var + '(' + str2 + ')' + str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu2)) {
            return false;
        }
        fu2 fu2Var = (fu2) obj;
        return this.a.equals(fu2Var.a) && this.b.equals(fu2Var.b) && this.c.equals(fu2Var.c) && this.d.equals(fu2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NameAndSignature(classInternalName=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", parameters=");
        sb.append(this.c);
        sb.append(", returnType=");
        return st2.n(sb, this.d, ')');
    }
}
