package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z01 extends x01 {
    public static final z01 k = new z01(1, 0, 1);

    @Override // defpackage.x01
    public final boolean equals(Object obj) {
        if (!(obj instanceof z01)) {
            return false;
        }
        if (isEmpty() && ((z01) obj).isEmpty()) {
            return true;
        }
        z01 z01Var = (z01) obj;
        return this.h == z01Var.h && this.i == z01Var.i;
    }

    @Override // defpackage.x01
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.h * 31) + this.i;
    }

    @Override // defpackage.x01
    public final boolean isEmpty() {
        return this.h > this.i;
    }

    @Override // defpackage.x01
    public final String toString() {
        return this.h + ".." + this.i;
    }
}
