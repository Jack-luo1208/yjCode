package defpackage;

import android.graphics.Point;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lb2 {
    public final Point a;
    public final int b;
    public final int c;
    public final Point d;
    public boolean e;
    public boolean f;
    public float g;
    public boolean h;

    public /* synthetic */ lb2() {
        this(new Point(), 0, 0, new Point(-1, -1), false, true, 0.985f, false);
    }

    public lb2(Point point, int i, int i2, Point point2, boolean z, boolean z2, float f, boolean z3) {
        point.getClass();
        point2.getClass();
        this.a = point;
        this.b = i;
        this.c = i2;
        this.d = point2;
        this.e = z;
        this.f = z2;
        this.g = f;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb2)) {
            return false;
        }
        lb2 lb2Var = (lb2) obj;
        return a21.h(this.a, lb2Var.a) && this.b == lb2Var.b && this.c == lb2Var.c && a21.h(this.d, lb2Var.d) && this.e == lb2Var.e && this.f == lb2Var.f && Float.compare(this.g, lb2Var.g) == 0 && this.h == lb2Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + ((Float.hashCode(this.g) + jv1.b(jv1.b((this.d.hashCode() + st2.b(this.c, st2.b(this.b, this.a.hashCode() * 31, 31), 31)) * 31, 31, this.e), 31, this.f)) * 31);
    }

    public final String toString() {
        return "ReactScrollViewScrollState(finalAnimatedPositionScroll=" + this.a + ", scrollAwayPaddingTop=" + this.b + ", scrollAwayPaddingBottom=" + this.c + ", lastStateUpdateScroll=" + this.d + ", isCanceled=" + this.e + ", isFinished=" + this.f + ", decelerationRate=" + this.g + ", isUpdatedByScroll=" + this.h + ")";
    }
}
