package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum b32 implements j11 {
    LANGUAGE_VERSION(0),
    COMPILER_VERSION(1),
    API_VERSION(2);

    public final int h;

    b32(int i) {
        this.h = i;
    }

    @Override // defpackage.j11
    public final int a() {
        return this.h;
    }
}
