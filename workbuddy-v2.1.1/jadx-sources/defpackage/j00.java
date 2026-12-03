package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j00 extends v5 {
    public double e;
    public double f;
    public long g;
    public double h;
    public double i;
    public int j;
    public int k;

    @Override // defpackage.v5
    public final void a(ReadableMap readableMap) {
        readableMap.getClass();
        this.e = readableMap.getDouble("velocity");
        this.f = readableMap.getDouble("deceleration");
        this.g = -1L;
        this.h = 0.0d;
        this.i = 0.0d;
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.j = i;
        this.k = 1;
        this.a = i == 0;
    }

    @Override // defpackage.v5
    public final void b(long j) {
        sa3 sa3Var = this.b;
        if (sa3Var == null) {
            ya.i("Animated value should not be null");
            return;
        }
        long j2 = j / 1000000;
        if (this.g == -1) {
            this.g = j2 - 16;
            double d = this.h;
            if (d == this.i) {
                this.h = sa3Var.e;
            } else {
                sa3Var.e = d;
            }
            this.i = sa3Var.e;
        }
        double d2 = this.h;
        double d3 = this.e;
        double d4 = this.f;
        double exp = ((1.0d - Math.exp((-(1.0d - d4)) * (j2 - this.g))) * (d3 / (1.0d - d4))) + d2;
        if (Math.abs(this.i - exp) < 0.1d) {
            int i = this.j;
            if (i != -1 && this.k >= i) {
                this.a = true;
                return;
            } else {
                this.g = -1L;
                this.k++;
            }
        }
        this.i = exp;
        sa3Var.e = exp;
    }
}
