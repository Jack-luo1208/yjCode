package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class me {
    public int a;
    public int b;
    public float c;
    public float d;
    public long e;
    public long f;
    public long g;
    public float h;
    public int i;

    public final float a(long j) {
        if (j < this.e) {
            return 0.0f;
        }
        long j2 = this.g;
        if (j2 < 0 || j < j2) {
            return sg1.b((j - r0) / this.a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.h;
        return (sg1.b((j - j2) / this.i, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
