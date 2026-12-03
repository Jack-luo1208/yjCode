package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y70 implements Closeable {
    public final String h;
    public final long i;
    public final ArrayList j;
    public final /* synthetic */ a80 k;

    public y70(a80 a80Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.k = a80Var;
        this.h = str;
        this.i = j;
        this.j = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ka3.c((vt2) it.next());
        }
    }
}
