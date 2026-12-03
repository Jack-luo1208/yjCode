package defpackage;

import java.util.Set;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum gz1 {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    public final gp1 h;
    public final gp1 i;
    public final Lazy j;
    public final Lazy k;
    public static final Set l = mc.E0(new gz1[]{CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE});

    gz1(String str) {
        this.h = gp1.e(str);
        this.i = gp1.e(str.concat("Array"));
        fz1 fz1Var = new fz1(this, 0);
        xe1 xe1Var = xe1.i;
        this.j = n20.N(xe1Var, fz1Var);
        this.k = n20.N(xe1Var, new fz1(this, 1));
    }
}
