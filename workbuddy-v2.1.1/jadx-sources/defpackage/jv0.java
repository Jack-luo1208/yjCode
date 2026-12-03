package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jv0 {
    public static final jv0 d;
    public final boolean a;
    public final hv0 b;
    public final iv0 c;

    static {
        hv0 hv0Var = hv0.c;
        iv0 iv0Var = iv0.a;
        d = new jv0(false, hv0Var, iv0Var);
        new jv0(true, hv0Var, iv0Var);
    }

    public jv0(boolean z, hv0 hv0Var, iv0 iv0Var) {
        hv0Var.getClass();
        iv0Var.getClass();
        this.a = z;
        this.b = hv0Var;
        this.c = iv0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.c.a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
