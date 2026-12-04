package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u72 {
    public final boolean a;
    public final int b;

    public u72(int i, int i2) {
        i = i == -1 ? 0 : i;
        this.a = (i & 2) != 0;
        this.b = i2 == -1 ? (i & 1) != 0 ? 700 : 400 : i2;
    }

    public u72(int i, boolean z) {
        this.a = z;
        this.b = i == -1 ? 400 : i;
    }
}
