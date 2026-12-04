package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum f6 {
    NO_ARGUMENTS(3),
    /* JADX INFO: Fake field, exist only in values array */
    UNLESS_EMPTY(2),
    /* JADX INFO: Fake field, exist only in values array */
    ALWAYS_PARENTHESIZED(true, true);

    public final boolean h;
    public final boolean i;

    /* synthetic */ f6(int i) {
        this((i & 1) == 0, false);
    }

    f6(boolean z, boolean z2) {
        this.h = z;
        this.i = z2;
    }
}
