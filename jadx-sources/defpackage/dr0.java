package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dr0 {
    public final Bitmap a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final long f;

    public dr0(Bitmap bitmap, int i, int i2, long j, long j2, long j3) {
        bitmap.getClass();
        this.a = bitmap;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr0)) {
            return false;
        }
        dr0 dr0Var = (dr0) obj;
        return a21.h(this.a, dr0Var.a) && this.b == dr0Var.b && this.c == dr0Var.c && this.d == dr0Var.d && this.e == dr0Var.e && this.f == dr0Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + ((Long.hashCode(this.e) + ((Long.hashCode(this.d) + st2.b(this.c, st2.b(this.b, this.a.hashCode() * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "FrameData(bitmap=" + this.a + ", frameId=" + this.b + ", threadId=" + this.c + ", beginTimestamp=" + this.d + ", endTimestamp=" + this.e + ", vsyncIntervalNanos=" + this.f + ")";
    }
}
