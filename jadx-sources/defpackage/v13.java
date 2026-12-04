package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v13 {
    public float A;
    public float B;
    public int C;
    public float a;
    public boolean b;
    public boolean c;
    public float d;
    public boolean e;
    public float f;
    public int g;
    public float h;
    public float i;
    public float j;
    public p23 k;
    public boolean l;
    public boolean m;
    public int n;
    public x13 o;
    public x52 p;
    public y52 q;
    public List r;
    public int s;
    public int t;
    public String u;
    public String v;
    public String w;
    public Integer x;
    public Integer y;
    public float z;

    public final float a() {
        boolean z = this.c;
        float f = this.j;
        float d0 = z ? jo0.d0(f, Float.NaN) : jo0.c0(f);
        int i = this.g;
        if (i > 0) {
            return d0 / i;
        }
        ya.f(jv1.d(i, "FontSize should be a positive value. Current value: "));
        return 0.0f;
    }

    public final void b(float f) {
        this.h = f;
        if (f != -1.0f) {
            f = (float) (this.c ? Math.ceil(jo0.d0(f, this.d)) : Math.ceil(jo0.c0(f)));
        }
        this.g = (int) f;
    }

    public final void c(float f) {
        this.i = f;
        this.a = f != -1.0f ? this.c ? jo0.d0(f, Float.NaN) : jo0.c0(f) : Float.NaN;
    }
}
