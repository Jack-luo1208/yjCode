package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nu2 extends v5 {
    public long e;
    public boolean f;
    public double g;
    public double h;
    public double i;
    public double j;
    public boolean k;
    public final mu2 l;
    public double m;
    public double n;
    public double o;
    public double p;
    public double q;
    public int r;
    public int s;
    public double t;

    public nu2(ReadableMap readableMap) {
        readableMap.getClass();
        mu2 mu2Var = new mu2();
        mu2Var.a = 0.0d;
        mu2Var.b = 0.0d;
        this.l = mu2Var;
        mu2Var.b = readableMap.getDouble("initialVelocity");
        a(readableMap);
    }

    @Override // defpackage.v5
    public final void a(ReadableMap readableMap) {
        readableMap.getClass();
        this.g = readableMap.getDouble("stiffness");
        this.h = readableMap.getDouble("damping");
        this.i = readableMap.getDouble("mass");
        this.j = this.l.b;
        this.n = readableMap.getDouble("toValue");
        this.o = readableMap.getDouble("restSpeedThreshold");
        this.p = readableMap.getDouble("restDisplacementThreshold");
        this.k = readableMap.getBoolean("overshootClamping");
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.r = i;
        this.a = i == 0;
        this.s = 0;
        this.q = 0.0d;
        this.f = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0116, code lost:
    
        if (r7.a > r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0120, code lost:
    
        if (r7.a < r8) goto L35;
     */
    @Override // defpackage.v5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(long r28) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu2.b(long):void");
    }

    public final boolean c() {
        mu2 mu2Var = this.l;
        if (Math.abs(mu2Var.b) <= this.o) {
            return Math.abs(this.n - mu2Var.a) <= this.p || this.g == 0.0d;
        }
        return false;
    }
}
