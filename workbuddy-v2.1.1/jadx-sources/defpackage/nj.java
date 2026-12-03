package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nj {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    static {
        new nj(0, 0, 0, 0);
    }

    public nj(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        if (i > i3) {
            ya.f(st2.e(i, i3, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i2 <= i4) {
            return;
        }
        ya.f(st2.e(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nj(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        rect.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!nj.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        nj njVar = (nj) obj;
        return this.a == njVar.a && this.b == njVar.b && this.c == njVar.c && this.d == njVar.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nj.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.a);
        sb.append(',');
        sb.append(this.b);
        sb.append(',');
        sb.append(this.c);
        sb.append(',');
        return st2.m(sb, this.d, "] }");
    }
}
