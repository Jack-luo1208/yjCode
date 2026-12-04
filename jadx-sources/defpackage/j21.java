package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j21 extends IOException {
    public j0 h;

    public j21(String str) {
        super(str);
        this.h = null;
    }

    public static j21 b() {
        return new j21("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    public final void a(gt0 gt0Var) {
        this.h = gt0Var;
    }
}
