package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kk2 {
    public int a;
    public float[] b;
    public int c;
    public boolean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kk2.class != obj.getClass()) {
            return false;
        }
        kk2 kk2Var = (kk2) obj;
        if (this.c == kk2Var.c && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && this.a == kk2Var.a && this.d == kk2Var.d) {
            return Arrays.equals(this.b, kk2Var.b);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int x = (i != 0 ? st2.x(i) : 0) * 961;
        float[] fArr = this.b;
        return ((((x + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.c) * 28629151) + (this.d ? 1 : 0);
    }
}
