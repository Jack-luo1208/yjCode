package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class su1 {
    public float c;
    public float d;
    public int a = Integer.MIN_VALUE;
    public int b = Integer.MIN_VALUE;
    public long e = -11;

    public final boolean a(int i, int i2) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.e;
        boolean z = (uptimeMillis - j <= 10 && this.a == i && this.b == i2) ? false : true;
        if (uptimeMillis - j != 0) {
            this.c = (i - this.a) / (uptimeMillis - j);
            this.d = (i2 - this.b) / (uptimeMillis - j);
        }
        this.e = uptimeMillis;
        this.a = i;
        this.b = i2;
        return z;
    }
}
