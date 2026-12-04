package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ro2 extends so2 {
    public ro2() {
        super("TEXT", 0);
    }

    @Override // defpackage.so2
    public final int a(no2 no2Var) {
        no2Var.getClass();
        int ordinal = no2Var.ordinal();
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal == 1) {
            return 8192;
        }
        if (ordinal == 2) {
            return 16384;
        }
        if (ordinal == 3) {
            return StringScratchKt.MAX_RETAINED_STRING_UNITS;
        }
        ka1.a();
        return 0;
    }
}
