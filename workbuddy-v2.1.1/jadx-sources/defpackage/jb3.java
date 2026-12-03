package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jb3 {
    public static final jb3 d = new jb3(-1.0d, 0.0d);
    public static final jb3 e = new jb3(1.0d, 0.0d);
    public static final jb3 f = new jb3(0.0d, -1.0d);
    public static final jb3 g = new jb3(0.0d, 1.0d);
    public static final jb3 h = new jb3(1.0d, -1.0d);
    public static final jb3 i = new jb3(1.0d, 1.0d);
    public static final jb3 j = new jb3(-1.0d, -1.0d);
    public static final jb3 k = new jb3(-1.0d, 1.0d);
    public static final jb3 l = new jb3(0.0d, 0.0d);
    public final double a;
    public final double b;
    public final double c;

    public jb3(double d2, double d3) {
        double hypot = Math.hypot(d2, d3);
        this.c = hypot;
        boolean z = hypot > 0.1d;
        this.a = z ? d2 / hypot : 0.0d;
        this.b = z ? d3 / hypot : 0.0d;
    }
}
