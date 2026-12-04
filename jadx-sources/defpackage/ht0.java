package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ht0 implements Comparable {
    public final int h;
    public final li3 i;
    public final boolean j;

    public ht0(int i, li3 li3Var, boolean z) {
        this.h = i;
        this.i = li3Var;
        this.j = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.h - ((ht0) obj).h;
    }
}
