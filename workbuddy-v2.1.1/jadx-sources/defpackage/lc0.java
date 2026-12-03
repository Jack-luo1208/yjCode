package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lc0 {
    public int a = 1;
    public final jn1 b;
    public jn1 c;
    public jn1 d;
    public int e;
    public int f;

    public lc0(jn1 jn1Var) {
        this.b = jn1Var;
        this.c = jn1Var;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        hn1 b = this.c.b.b();
        int c = b.c(6);
        return !(c == 0 || ((ByteBuffer) b.k).get(c + b.h) == 0) || this.e == 65039;
    }
}
