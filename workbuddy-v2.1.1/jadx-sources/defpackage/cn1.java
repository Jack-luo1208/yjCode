package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cn1 implements Closeable {
    public final /* synthetic */ int h;
    public final ik i;
    public final boolean j;
    public final Object k;
    public final Closeable l;

    public cn1(int i, boolean z) {
        this.h = i;
        switch (i) {
            case 1:
                this.j = z;
                ik ikVar = new ik();
                this.i = ikVar;
                Inflater inflater = new Inflater(true);
                this.k = inflater;
                this.l = new yz0(new rd2(ikVar), inflater);
                break;
            default:
                this.j = z;
                ik ikVar2 = new ik();
                this.i = ikVar2;
                Deflater deflater = new Deflater(-1, true);
                this.k = deflater;
                this.l = new n30(ikVar2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.h) {
            case 0:
                ((n30) this.l).close();
                break;
            default:
                ((yz0) this.l).close();
                break;
        }
    }
}
