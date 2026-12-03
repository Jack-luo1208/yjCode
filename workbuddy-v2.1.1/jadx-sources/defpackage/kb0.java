package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kb0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public kb0(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static kb0 a(kb0 kb0Var, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = kb0Var.a;
        }
        if ((i & 2) != 0) {
            f2 = kb0Var.b;
        }
        if ((i & 4) != 0) {
            f3 = kb0Var.c;
        }
        if ((i & 8) != 0) {
            f4 = kb0Var.d;
        }
        return new kb0(f, f2, f3, f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb0)) {
            return false;
        }
        kb0 kb0Var = (kb0) obj;
        return Float.compare(this.a, kb0Var.a) == 0 && Float.compare(this.b, kb0Var.b) == 0 && Float.compare(this.c, kb0Var.c) == 0 && Float.compare(this.d, kb0Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ((Float.hashCode(this.c) + ((Float.hashCode(this.b) + (Float.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EdgeInsets(top=" + this.a + ", right=" + this.b + ", bottom=" + this.c + ", left=" + this.d + ")";
    }
}
