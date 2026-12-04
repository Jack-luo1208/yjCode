package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tl0 {
    public final int a;
    public final int b;

    public tl0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static rl0 a(tl0 tl0Var) {
        return new rl0(tl0Var.a + tl0Var.b, 1);
    }

    public static rl0 b() {
        return new rl0(0, 1);
    }

    public abstract Object c(int i);
}
