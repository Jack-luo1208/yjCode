package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xd2 implements Closeable {
    public final uk h;
    public final tk i;
    public final /* synthetic */ c5 j;

    public xd2(c5 c5Var, uk ukVar, tk tkVar) {
        this.j = c5Var;
        ukVar.getClass();
        tkVar.getClass();
        this.h = ukVar;
        this.i = tkVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.j.j(true, true, null);
    }
}
