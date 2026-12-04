package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a03 implements AutoCloseable {
    public a03(String str) {
        Trace.beginSection(f00.p0(str));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Trace.endSection();
    }
}
