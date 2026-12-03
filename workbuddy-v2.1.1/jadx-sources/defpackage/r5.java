package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r5 implements Closeable {
    public final int h;
    public final j10 i;

    public r5(int i, j10 j10Var) {
        this.h = i;
        this.i = j10Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }
}
