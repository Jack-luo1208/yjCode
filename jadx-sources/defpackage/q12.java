package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum q12 implements j11 {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);

    public final int h;

    q12(int i) {
        this.h = i;
    }

    @Override // defpackage.j11
    public final int a() {
        return this.h;
    }
}
