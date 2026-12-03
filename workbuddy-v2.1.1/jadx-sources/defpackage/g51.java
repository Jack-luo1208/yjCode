package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g51 {
    public final wh2 a;
    public final wh2 b;
    public final Map c = ad0.h;
    public final boolean d;

    public g51(wh2 wh2Var, wh2 wh2Var2) {
        this.a = wh2Var;
        this.b = wh2Var2;
        wh2 wh2Var3 = wh2.IGNORE;
        this.d = wh2Var == wh2Var3 && wh2Var2 == wh2Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g51)) {
            return false;
        }
        g51 g51Var = (g51) obj;
        return this.a == g51Var.a && this.b == g51Var.b && this.c.equals(g51Var.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        wh2 wh2Var = this.b;
        return this.c.hashCode() + ((hashCode + (wh2Var == null ? 0 : wh2Var.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.a + ", migrationLevel=" + this.b + ", userDefinedLevelForSpecificAnnotation=" + this.c + ')';
    }
}
