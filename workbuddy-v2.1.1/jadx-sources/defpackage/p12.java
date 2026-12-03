package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum p12 implements j11 {
    RETURNS_CONSTANT(0),
    CALLS(1),
    RETURNS_NOT_NULL(2);

    public final int h;

    p12(int i) {
        this.h = i;
    }

    @Override // defpackage.j11
    public final int a() {
        return this.h;
    }
}
